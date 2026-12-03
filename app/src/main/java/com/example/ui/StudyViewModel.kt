package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.audio.StudySoundPlayer
import com.example.data.local.QuizAttemptEntity
import com.example.data.model.FlashcardRating
import com.example.data.model.FlashcardWithProgress
import com.example.data.model.QuizQuestionItem
import com.example.data.model.StudyStatus
import com.example.data.model.TheoryCluster
import com.example.data.model.TheoryWithProgress
import com.example.data.repository.StudyRepository
import com.example.data.seed.AccountingTheoriesCatalog
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random

enum class FlashcardFilterMode(val label: String) {
    ALL("Todos (57)"),
    NEEDS_REVIEW("Para revisar"),
    BOOKMARKED_THEORIES("Favoritas")
}

enum class CardAnswerOutcome(val badgeText: String) {
    UNANSWERED(""),
    CORRECT("✓ Acertou"),
    WRONG("✕ Errou"),
    SKIPPED("Modo Livre / Pulou")
}

data class HomeFilterState(
    val searchQuery: String = "",
    val selectedCluster: TheoryCluster? = null,
    val onlyBookmarked: Boolean = false
)

data class FlashcardSessionState(
    val filterMode: FlashcardFilterMode = FlashcardFilterMode.ALL,
    val selectedCluster: TheoryCluster? = null,
    val focusedTheoryId: Int? = null,
    val searchQuery: String = "",
    val isQuickListMode: Boolean = false,
    val isFreeRecallMode: Boolean = false,
    val isSoundEnabled: Boolean = true,
    val queueOrder: List<Int> = AccountingTheoriesCatalog.flashcards.map { it.id },
    val currentIndex: Int = 0,
    val isFlipped: Boolean = false,
    val selectedOptionIndex: Int? = null,
    val answerOutcome: CardAnswerOutcome = CardAnswerOutcome.UNANSWERED,
    val currentStreak: Int = 0,
    val bestStreak: Int = 0,
    val reviewedInSession: Int = 0,
    val masteredInSession: Int = 0,
    val presentationNonce: Long = 1L,
    val celebrationTrigger: Int = 0,
    val lastDirection: Int = 1 // 1 forward, -1 backward
)

data class QuizSessionState(
    val isActive: Boolean = false,
    val modeTitle: String = "",
    val cluster: TheoryCluster? = null,
    val limit: Int? = null,
    val questions: List<QuizQuestionItem> = emptyList(),
    val currentIndex: Int = 0,
    val selectedOptionIndex: Int? = null,
    val isAnswerSubmitted: Boolean = false,
    val correctCount: Int = 0,
    val missedTheoryIds: List<Int> = emptyList(),
    val isFinished: Boolean = false
)

data class HomeUiState(
    val theories: List<TheoryWithProgress> = emptyList(),
    val allTheoriesCount: Int = 19,
    val masteredTheoriesCount: Int = 0,
    val masteredCardsCount: Int = 0,
    val totalCardsCount: Int = 57,
    val filter: HomeFilterState = HomeFilterState()
)

class StudyViewModel(
    private val repository: StudyRepository,
    private val soundPlayer: StudySoundPlayer = StudySoundPlayer()
) : ViewModel() {

    private val _darkThemeOverride = MutableStateFlow<Boolean?>(null)
    val darkThemeOverride: StateFlow<Boolean?> = _darkThemeOverride.asStateFlow()

    private val _homeFilter = MutableStateFlow(HomeFilterState())
    private val _flashcardSession = MutableStateFlow(FlashcardSessionState())
    val flashcardSession: StateFlow<FlashcardSessionState> = _flashcardSession.asStateFlow()

    private val _quizSession = MutableStateFlow(QuizSessionState())
    val quizSession: StateFlow<QuizSessionState> = _quizSession.asStateFlow()

    private var autoFlipJob: Job? = null

    val allTheories: StateFlow<List<TheoryWithProgress>> = repository.theoriesWithProgress
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allFlashcards: StateFlow<List<FlashcardWithProgress>> = repository.flashcardsWithProgress
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val quizAttempts: StateFlow<List<QuizAttemptEntity>> = repository.quizAttempts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val homeUiState: StateFlow<HomeUiState> = combine(
        allTheories,
        allFlashcards,
        _homeFilter
    ) { theories, flashcards, filter ->
        val query = filter.searchQuery.trim().lowercase()
        val filtered = theories.filter { item ->
            val matchesCluster = filter.selectedCluster == null || item.theory.cluster == filter.selectedCluster
            val matchesBookmark = !filter.onlyBookmarked || item.isBookmarked
            val matchesQuery = query.isEmpty() ||
                item.theory.title.lowercase().contains(query) ||
                item.theory.authorsAndYear.lowercase().contains(query) ||
                item.theory.executiveSummary.lowercase().contains(query) ||
                item.theory.keyConcepts.any { it.lowercase().contains(query) }
            matchesCluster && matchesBookmark && matchesQuery
        }
        HomeUiState(
            theories = filtered,
            allTheoriesCount = theories.size.coerceAtLeast(19),
            masteredTheoriesCount = theories.count { it.status == StudyStatus.MASTERED },
            masteredCardsCount = flashcards.count { it.masteryScore >= 3 },
            totalCardsCount = flashcards.size.coerceAtLeast(57),
            filter = filter
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), HomeUiState())

    val activeFlashcardsDeck: StateFlow<List<FlashcardWithProgress>> = combine(
        allFlashcards,
        allTheories,
        _flashcardSession
    ) { cards, theories, session ->
        val bookmarkedTheoryIds = theories.filter { it.isBookmarked }.map { it.theory.id }.toSet()
        val cardById = cards.associateBy { it.card.id }
        val orderedCards = session.queueOrder.mapNotNull { cardById[it] }
        val q = session.searchQuery.trim().lowercase()

        orderedCards.filter { item ->
            val matchesTheory = session.focusedTheoryId == null || item.card.theoryId == session.focusedTheoryId
            val matchesCluster = session.selectedCluster == null || item.card.cluster == session.selectedCluster
            val matchesMode = when (session.filterMode) {
                FlashcardFilterMode.ALL -> true
                FlashcardFilterMode.NEEDS_REVIEW -> item.masteryScore < 3
                FlashcardFilterMode.BOOKMARKED_THEORIES -> item.card.theoryId in bookmarkedTheoryIds
            }
            val matchesQuery = q.isEmpty() ||
                item.card.prompt.lowercase().contains(q) ||
                item.card.correctOption.lowercase().contains(q) ||
                item.card.directAnswer.lowercase().contains(q) ||
                item.card.whyOthersAreWrong.lowercase().contains(q) ||
                item.card.practicalExample.lowercase().contains(q) ||
                item.card.theoryTitle.lowercase().contains(q)

            matchesTheory && matchesCluster && matchesMode && matchesQuery
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun toggleDarkTheme(currentlyDark: Boolean) {
        soundPlayer.playClick(_flashcardSession.value.isSoundEnabled)
        _darkThemeOverride.value = !currentlyDark
    }

    fun toggleSound() {
        val next = !_flashcardSession.value.isSoundEnabled
        _flashcardSession.update { it.copy(isSoundEnabled = next) }
        if (next) soundPlayer.playClick(true)
    }

    fun toggleFreeRecallMode() {
        autoFlipJob?.cancel()
        soundPlayer.playClick(_flashcardSession.value.isSoundEnabled)
        _flashcardSession.update { it.copy(isFreeRecallMode = !it.isFreeRecallMode) }
    }

    fun updateSearchQuery(query: String) {
        _homeFilter.update { it.copy(searchQuery = query) }
    }

    fun selectHomeCluster(cluster: TheoryCluster?) {
        _homeFilter.update { it.copy(selectedCluster = cluster) }
    }

    fun toggleBookmarkedOnly() {
        _homeFilter.update { it.copy(onlyBookmarked = !it.onlyBookmarked) }
    }

    fun toggleTheoryBookmark(theoryId: Int) {
        viewModelScope.launch { repository.toggleBookmark(theoryId) }
    }

    fun updateTheoryStatus(theoryId: Int, status: StudyStatus) {
        viewModelScope.launch { repository.updateTheoryStatus(theoryId, status) }
    }

    fun focusFlashcardsForTheory(theoryId: Int) {
        autoFlipJob?.cancel()
        _flashcardSession.update {
            it.copy(
                filterMode = FlashcardFilterMode.ALL,
                selectedCluster = null,
                focusedTheoryId = theoryId,
                currentIndex = 0,
                isFlipped = false,
                selectedOptionIndex = null,
                answerOutcome = CardAnswerOutcome.UNANSWERED,
                presentationNonce = nextNonce()
            )
        }
    }

    fun selectFlashcardTheory(theoryId: Int?) {
        autoFlipJob?.cancel()
        soundPlayer.playClick(_flashcardSession.value.isSoundEnabled)
        _flashcardSession.update {
            it.copy(
                focusedTheoryId = theoryId,
                currentIndex = 0,
                isFlipped = false,
                selectedOptionIndex = null,
                answerOutcome = CardAnswerOutcome.UNANSWERED,
                presentationNonce = nextNonce()
            )
        }
    }

    fun updateFlashcardSearchQuery(query: String) {
        autoFlipJob?.cancel()
        _flashcardSession.update {
            it.copy(
                searchQuery = query,
                currentIndex = 0,
                isFlipped = false,
                selectedOptionIndex = null,
                answerOutcome = CardAnswerOutcome.UNANSWERED,
                presentationNonce = nextNonce()
            )
        }
    }

    fun toggleQuickListMode() {
        autoFlipJob?.cancel()
        soundPlayer.playClick(_flashcardSession.value.isSoundEnabled)
        _flashcardSession.update { it.copy(isQuickListMode = !it.isQuickListMode) }
    }

    fun setFlashcardFilterMode(mode: FlashcardFilterMode) {
        autoFlipJob?.cancel()
        soundPlayer.playClick(_flashcardSession.value.isSoundEnabled)
        _flashcardSession.update {
            it.copy(
                filterMode = mode,
                focusedTheoryId = null,
                currentIndex = 0,
                isFlipped = false,
                selectedOptionIndex = null,
                answerOutcome = CardAnswerOutcome.UNANSWERED,
                presentationNonce = nextNonce()
            )
        }
    }

    fun setFlashcardCluster(cluster: TheoryCluster?) {
        autoFlipJob?.cancel()
        soundPlayer.playClick(_flashcardSession.value.isSoundEnabled)
        _flashcardSession.update {
            it.copy(
                selectedCluster = cluster,
                focusedTheoryId = null,
                currentIndex = 0,
                isFlipped = false,
                selectedOptionIndex = null,
                answerOutcome = CardAnswerOutcome.UNANSWERED,
                presentationNonce = nextNonce()
            )
        }
    }

    fun resetFlashcardFilters() {
        autoFlipJob?.cancel()
        soundPlayer.playClick(_flashcardSession.value.isSoundEnabled)
        _flashcardSession.update {
            it.copy(
                filterMode = FlashcardFilterMode.ALL,
                selectedCluster = null,
                focusedTheoryId = null,
                searchQuery = "",
                currentIndex = 0,
                isFlipped = false,
                selectedOptionIndex = null,
                answerOutcome = CardAnswerOutcome.UNANSWERED,
                presentationNonce = nextNonce()
            )
        }
    }

    fun selectFlashcardOption(
        optionIndex: Int,
        card: FlashcardWithProgress,
        correctIndex: Int
    ) {
        val currentState = _flashcardSession.value
        if (currentState.selectedOptionIndex != null || currentState.isFlipped) return

        val isCorrect = optionIndex == correctIndex
        val soundOn = currentState.isSoundEnabled

        if (isCorrect) {
            soundPlayer.playCorrect(soundOn)
            _flashcardSession.update { state ->
                val newStreak = state.currentStreak + 1
                state.copy(
                    selectedOptionIndex = optionIndex,
                    answerOutcome = CardAnswerOutcome.CORRECT,
                    currentStreak = newStreak,
                    bestStreak = maxOf(state.bestStreak, newStreak)
                )
            }
            autoFlipJob?.cancel()
            autoFlipJob = viewModelScope.launch {
                delay(800L)
                var didFlip = false
                _flashcardSession.update {
                    if (!it.isFlipped) {
                        didFlip = true
                        it.copy(isFlipped = true)
                    } else it
                }
                if (didFlip) soundPlayer.playFlip(_flashcardSession.value.isSoundEnabled)
            }
        } else {
            soundPlayer.playWrong(soundOn)
            _flashcardSession.update { state ->
                state.copy(
                    selectedOptionIndex = optionIndex,
                    answerOutcome = CardAnswerOutcome.WRONG,
                    currentStreak = 0
                )
            }
            viewModelScope.launch {
                repository.recordFlashcardReview(card.card.id, card.card.theoryId, FlashcardRating.AGAIN)
            }
            autoFlipJob?.cancel()
            autoFlipJob = viewModelScope.launch {
                delay(1200L)
                var didFlip = false
                _flashcardSession.update {
                    if (!it.isFlipped) {
                        didFlip = true
                        it.copy(isFlipped = true)
                    } else it
                }
                if (didFlip) soundPlayer.playFlip(_flashcardSession.value.isSoundEnabled)
            }
        }
    }

    fun flipCurrentCard() {
        autoFlipJob?.cancel()
        val soundOn = _flashcardSession.value.isSoundEnabled
        soundPlayer.playFlip(soundOn)
        _flashcardSession.update { state ->
            val outcome = if (!state.isFlipped && state.answerOutcome == CardAnswerOutcome.UNANSWERED) {
                CardAnswerOutcome.SKIPPED
            } else {
                state.answerOutcome
            }
            state.copy(isFlipped = !state.isFlipped, answerOutcome = outcome)
        }
    }

    fun goToPreviousFlashcard() {
        autoFlipJob?.cancel()
        soundPlayer.playClick(_flashcardSession.value.isSoundEnabled)
        _flashcardSession.update { state ->
            if (state.currentIndex > 0) {
                state.copy(
                    currentIndex = state.currentIndex - 1,
                    isFlipped = false,
                    selectedOptionIndex = null,
                    answerOutcome = CardAnswerOutcome.UNANSWERED,
                    presentationNonce = nextNonce(),
                    lastDirection = -1
                )
            } else state
        }
    }

    fun goToNextFlashcard(deckSize: Int) {
        autoFlipJob?.cancel()
        soundPlayer.playClick(_flashcardSession.value.isSoundEnabled)
        _flashcardSession.update { state ->
            if (state.currentIndex < deckSize - 1) {
                state.copy(
                    currentIndex = state.currentIndex + 1,
                    isFlipped = false,
                    selectedOptionIndex = null,
                    answerOutcome = CardAnswerOutcome.UNANSWERED,
                    presentationNonce = nextNonce(),
                    lastDirection = 1
                )
            } else state
        }
    }

    fun sendFlashcardToQueueEnd(card: FlashcardWithProgress, deckSize: Int) {
        autoFlipJob?.cancel()
        soundPlayer.playClick(_flashcardSession.value.isSoundEnabled)
        viewModelScope.launch {
            repository.recordFlashcardReview(card.card.id, card.card.theoryId, FlashcardRating.AGAIN)
        }
        _flashcardSession.update { state ->
            val updatedQueue = state.queueOrder.filter { it != card.card.id } + card.card.id
            val maxIdx = (deckSize - 1).coerceAtLeast(0)
            state.copy(
                queueOrder = updatedQueue,
                currentIndex = state.currentIndex.coerceIn(0, maxIdx),
                isFlipped = false,
                selectedOptionIndex = null,
                answerOutcome = CardAnswerOutcome.UNANSWERED,
                reviewedInSession = state.reviewedInSession + 1,
                presentationNonce = nextNonce(),
                lastDirection = 1
            )
        }
    }

    fun markFlashcardMastered(
        card: FlashcardWithProgress,
        currentDeck: List<FlashcardWithProgress>
    ) {
        autoFlipJob?.cancel()
        soundPlayer.playCorrect(_flashcardSession.value.isSoundEnabled)
        viewModelScope.launch {
            repository.recordFlashcardReview(card.card.id, card.card.theoryId, FlashcardRating.MASTERED)
        }
        val willCompleteTopic = currentDeck.isNotEmpty() &&
            currentDeck.all { it.card.id == card.card.id || it.masteryScore >= 3 }

        _flashcardSession.update { state ->
            val deckSize = currentDeck.size
            val nextIdx = when {
                deckSize <= 1 -> 0
                state.filterMode == FlashcardFilterMode.NEEDS_REVIEW ->
                    state.currentIndex.coerceIn(0, (deckSize - 2).coerceAtLeast(0))
                else ->
                    (state.currentIndex + 1) % deckSize
            }
            state.copy(
                currentIndex = nextIdx,
                isFlipped = false,
                selectedOptionIndex = null,
                answerOutcome = CardAnswerOutcome.UNANSWERED,
                reviewedInSession = state.reviewedInSession + 1,
                masteredInSession = state.masteredInSession + 1,
                presentationNonce = nextNonce(),
                celebrationTrigger = if (willCompleteTopic) state.celebrationTrigger + 1 else state.celebrationTrigger,
                lastDirection = 1
            )
        }
    }

    fun toggleFlashcardMasteredInList(card: FlashcardWithProgress) {
        val nextRating = if (card.masteryScore >= 3) FlashcardRating.AGAIN else FlashcardRating.MASTERED
        if (nextRating == FlashcardRating.MASTERED) {
            soundPlayer.playCorrect(_flashcardSession.value.isSoundEnabled)
        } else {
            soundPlayer.playClick(_flashcardSession.value.isSoundEnabled)
        }
        viewModelScope.launch {
            repository.recordFlashcardReview(card.card.id, card.card.theoryId, nextRating)
        }
    }

    fun startQuiz(modeTitle: String, cluster: TheoryCluster? = null, limit: Int? = null) {
        val questions = repository.getQuizQuestions(cluster = cluster, limit = limit)
        _quizSession.value = QuizSessionState(
            isActive = true,
            modeTitle = modeTitle,
            cluster = cluster,
            limit = limit,
            questions = questions,
            currentIndex = 0,
            selectedOptionIndex = null,
            isAnswerSubmitted = false,
            correctCount = 0,
            missedTheoryIds = emptyList(),
            isFinished = false
        )
    }

    fun selectQuizOption(index: Int) {
        _quizSession.update { state ->
            if (state.isAnswerSubmitted) state else state.copy(selectedOptionIndex = index)
        }
    }

    fun submitQuizAnswer() {
        var submittedCorrect: Boolean? = null
        _quizSession.update { state ->
            if (state.isAnswerSubmitted) return@update state
            val selected = state.selectedOptionIndex ?: return@update state
            val currentQ = state.questions.getOrNull(state.currentIndex) ?: return@update state
            val isCorrect = selected == currentQ.correctIndex
            submittedCorrect = isCorrect
            state.copy(
                isAnswerSubmitted = true,
                correctCount = state.correctCount + if (isCorrect) 1 else 0,
                missedTheoryIds = if (isCorrect) state.missedTheoryIds else (state.missedTheoryIds + currentQ.theoryId).distinct()
            )
        }
        submittedCorrect?.let { isCorrect ->
            val soundOn = _flashcardSession.value.isSoundEnabled
            if (isCorrect) soundPlayer.playCorrect(soundOn) else soundPlayer.playWrong(soundOn)
        }
    }

    fun nextQuizQuestion() {
        val currentState = _quizSession.value
        val nextIndex = currentState.currentIndex + 1
        if (nextIndex >= currentState.questions.size) {
            _quizSession.update { it.copy(isFinished = true) }
            viewModelScope.launch {
                repository.saveQuizAttempt(
                    modeTitle = currentState.modeTitle,
                    correctCount = currentState.correctCount,
                    totalCount = currentState.questions.size
                )
            }
        } else {
            _quizSession.update {
                it.copy(
                    currentIndex = nextIndex,
                    selectedOptionIndex = null,
                    isAnswerSubmitted = false
                )
            }
        }
    }

    fun exitQuiz() {
        _quizSession.value = QuizSessionState()
    }

    fun resetAllProgress() {
        autoFlipJob?.cancel()
        viewModelScope.launch {
            repository.resetAllProgress()
            _flashcardSession.update {
                it.copy(
                    queueOrder = AccountingTheoriesCatalog.flashcards.map { c -> c.id },
                    currentIndex = 0,
                    isFlipped = false,
                    selectedOptionIndex = null,
                    answerOutcome = CardAnswerOutcome.UNANSWERED,
                    currentStreak = 0,
                    reviewedInSession = 0,
                    masteredInSession = 0,
                    presentationNonce = nextNonce()
                )
            }
        }
    }

    private fun nextNonce(): Long = System.nanoTime() + Random.nextLong(1, 1000)

    class Factory(private val repository: StudyRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return StudyViewModel(repository) as T
        }
    }
}
