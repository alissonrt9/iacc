package com.example.data.repository

import com.example.data.local.FlashcardProgressEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.StudyDao
import com.example.data.local.TheoryProgressEntity
import com.example.data.model.FlashcardRating
import com.example.data.model.FlashcardWithProgress
import com.example.data.model.QuizQuestionItem
import com.example.data.model.StudyStatus
import com.example.data.model.TheoryCluster
import com.example.data.model.TheoryWithProgress
import com.example.data.seed.AccountingTheoriesCatalog
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

class StudyRepository(private val studyDao: StudyDao) {

    val theoriesWithProgress: Flow<List<TheoryWithProgress>> = combine(
        studyDao.observeTheoryProgress(),
        studyDao.observeFlashcardProgress()
    ) { theoryProgressList, flashcardProgressList ->
        val theoryMap = theoryProgressList.associateBy { it.theoryId }
        val flashcardsByTheory = AccountingTheoriesCatalog.flashcards.groupBy { it.theoryId }
        val flashProgressMap = flashcardProgressList.associateBy { it.flashcardId }

        AccountingTheoriesCatalog.theories.map { theory ->
            val saved = theoryMap[theory.id]
            val cards = flashcardsByTheory[theory.id].orEmpty()
            val masteredCount = cards.count { (flashProgressMap[it.id]?.masteryScore ?: 0) >= 3 }
            TheoryWithProgress(
                theory = theory,
                status = StudyStatus.fromKey(saved?.status),
                isBookmarked = saved?.isBookmarked ?: false,
                masteredCardsCount = masteredCount,
                totalCardsCount = cards.size
            )
        }
    }

    val flashcardsWithProgress: Flow<List<FlashcardWithProgress>> =
        studyDao.observeFlashcardProgress().map { progressList ->
            val progressMap = progressList.associateBy { it.flashcardId }
            AccountingTheoriesCatalog.flashcards.map { card ->
                val saved = progressMap[card.id]
                FlashcardWithProgress(
                    card = card,
                    masteryScore = saved?.masteryScore ?: 0,
                    reviewCount = saved?.reviewCount ?: 0
                )
            }
        }

    val quizAttempts: Flow<List<QuizAttemptEntity>> = studyDao.observeQuizAttempts()

    fun getQuizQuestions(cluster: TheoryCluster? = null, limit: Int? = null): List<QuizQuestionItem> {
        val filtered = if (cluster == null) {
            AccountingTheoriesCatalog.quizQuestions
        } else {
            AccountingTheoriesCatalog.quizQuestions.filter { it.cluster == cluster }
        }
        val shuffled = filtered.shuffled()
        return if (limit != null) shuffled.take(limit) else shuffled
    }

    suspend fun toggleBookmark(theoryId: Int) {
        val current = studyDao.getTheoryProgress(theoryId)
        studyDao.upsertTheoryProgress(
            TheoryProgressEntity(
                theoryId = theoryId,
                status = current?.status ?: StudyStatus.NOT_STARTED.storageKey,
                isBookmarked = !(current?.isBookmarked ?: false),
                lastStudiedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun updateTheoryStatus(theoryId: Int, newStatus: StudyStatus) {
        val current = studyDao.getTheoryProgress(theoryId)
        studyDao.upsertTheoryProgress(
            TheoryProgressEntity(
                theoryId = theoryId,
                status = newStatus.storageKey,
                isBookmarked = current?.isBookmarked ?: false,
                lastStudiedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun recordFlashcardReview(flashcardId: Int, theoryId: Int, rating: FlashcardRating) {
        val current = studyDao.getFlashcardProgress(flashcardId)
        studyDao.upsertFlashcardProgress(
            FlashcardProgressEntity(
                flashcardId = flashcardId,
                theoryId = theoryId,
                masteryScore = rating.score,
                reviewCount = (current?.reviewCount ?: 0) + 1,
                lastReviewedAt = System.currentTimeMillis()
            )
        )
        // Automatically promote theory from NOT_STARTED to REVIEWING when studied via flashcards
        val theoryProgress = studyDao.getTheoryProgress(theoryId)
        if (theoryProgress == null || theoryProgress.status == StudyStatus.NOT_STARTED.storageKey) {
            studyDao.upsertTheoryProgress(
                TheoryProgressEntity(
                    theoryId = theoryId,
                    status = StudyStatus.REVIEWING.storageKey,
                    isBookmarked = theoryProgress?.isBookmarked ?: false,
                    lastStudiedAt = System.currentTimeMillis()
                )
            )
        }
    }

    suspend fun saveQuizAttempt(modeTitle: String, correctCount: Int, totalCount: Int) {
        studyDao.insertQuizAttempt(
            QuizAttemptEntity(
                modeTitle = modeTitle,
                correctCount = correctCount,
                totalCount = totalCount,
                completedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun resetAllProgress() {
        studyDao.clearTheoryProgress()
        studyDao.clearFlashcardProgress()
        studyDao.clearQuizAttempts()
    }
}
