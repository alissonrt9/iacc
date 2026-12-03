package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.FormatListBulleted
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.FlashcardWithProgress
import com.example.data.model.TheoryCluster
import com.example.data.model.TheoryWithProgress
import com.example.ui.CardAnswerOutcome
import com.example.ui.FlashcardFilterMode
import com.example.ui.FlashcardSessionState
import com.example.ui.components.CelebrationParticlesOverlay
import com.example.ui.components.FlippableChallengeCard
import com.example.ui.components.QuickSummaryListView
import com.example.ui.theme.ContabTheme
import kotlin.random.Random

private class FlashcardStageKey(
    val item: FlashcardWithProgress,
    val options: List<String>,
    val correctIdx: Int,
    val nonce: Long
) {
    override fun equals(other: Any?): Boolean =
        other is FlashcardStageKey && other.item.card.id == item.card.id && other.nonce == nonce

    override fun hashCode(): Int = 31 * item.card.id + nonce.hashCode()
}

@Composable
fun FlashcardsScreen(
    deck: List<FlashcardWithProgress>,
    allFlashcardsCount: Int,
    masteredFlashcardsCount: Int,
    allTheories: List<TheoryWithProgress>,
    session: FlashcardSessionState,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onToggleSound: () -> Unit,
    onToggleFreeRecallMode: () -> Unit,
    onToggleQuickListMode: () -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onSelectTheoryFilter: (Int?) -> Unit,
    onSelectFilterMode: (FlashcardFilterMode) -> Unit,
    onSelectCluster: (TheoryCluster?) -> Unit,
    onResetFilters: () -> Unit,
    onSelectOption: (Int, FlashcardWithProgress, Int) -> Unit,
    onFlipCard: () -> Unit,
    onPrevCard: () -> Unit,
    onNextCard: (Int) -> Unit,
    onSendToQueueEnd: (FlashcardWithProgress, Int) -> Unit,
    onMarkMastered: (FlashcardWithProgress, List<FlashcardWithProgress>) -> Unit,
    onToggleMasteredInList: (FlashcardWithProgress) -> Unit,
    modifier: Modifier = Modifier
) {
    var showTheoryDropdown by remember { mutableStateOf(false) }
    var showSearchBar by remember { mutableStateOf(false) }
    var isSearchFocused by remember { mutableStateOf(false) }
    val semantic = ContabTheme.semantic

    val safeIndex = if (deck.isNotEmpty()) session.currentIndex.coerceIn(0, deck.lastIndex) else 0
    val currentItem = deck.getOrNull(safeIndex)

    // Fresh randomized option order on every card appearance
    val shuffledPresentation = remember(currentItem?.card?.id, session.presentationNonce) {
        if (currentItem == null) {
            emptyList<String>() to 0
        } else {
            val allOpts = (listOf(currentItem.card.correctOption) + currentItem.card.distractors)
                .shuffled(Random(session.presentationNonce))
            val correctIdx = allOpts.indexOf(currentItem.card.correctOption).coerceAtLeast(0)
            allOpts to correctIdx
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .onPreviewKeyEvent { keyEvent ->
                if (!isSearchFocused && !session.isQuickListMode && currentItem != null && keyEvent.type == KeyEventType.KeyDown) {
                    val (_, correctIdx) = shuffledPresentation
                    when (keyEvent.key) {
                        Key.Spacebar -> {
                            onFlipCard()
                            true
                        }
                        Key.DirectionLeft -> {
                            onPrevCard()
                            true
                        }
                        Key.DirectionRight -> {
                            onNextCard(deck.size)
                            true
                        }
                        Key.One, Key.NumPad1, Key.A -> {
                            if (!session.isFreeRecallMode) {
                                onSelectOption(0, currentItem, correctIdx)
                                true
                            } else false
                        }
                        Key.Two, Key.NumPad2, Key.B -> {
                            if (!session.isFreeRecallMode) {
                                onSelectOption(1, currentItem, correctIdx)
                                true
                            } else false
                        }
                        Key.Three, Key.NumPad3, Key.C -> {
                            if (!session.isFreeRecallMode) {
                                onSelectOption(2, currentItem, correctIdx)
                                true
                            } else false
                        }
                        Key.Four, Key.NumPad4, Key.D -> {
                            if (!session.isFreeRecallMode) {
                                onSelectOption(3, currentItem, correctIdx)
                                true
                            } else false
                        }
                        else -> false
                    }
                } else false
            },
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Fixed Top Header: Title + Streak + Quick List + Sound + Theme
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = if (session.isQuickListMode) "Resumo Rápido" else "Flashcards",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1
                    )
                    StreakBadge(streak = session.currentStreak)
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(0.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { showSearchBar = !showSearchBar },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("toggle_search_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Buscar",
                            tint = if (showSearchBar || session.searchQuery.isNotEmpty()) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.onSurface
                            }
                        )
                    }

                    IconButton(
                        onClick = onToggleQuickListMode,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("toggle_quick_list_button")
                    ) {
                        Icon(
                            imageVector = if (session.isQuickListMode) Icons.Default.Style else Icons.AutoMirrored.Filled.FormatListBulleted,
                            contentDescription = if (session.isQuickListMode) "Modo Flashcard" else "Modo Resumo Rápido",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }

                    IconButton(
                        onClick = onToggleSound,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("toggle_sound_button")
                    ) {
                        Icon(
                            imageVector = if (session.isSoundEnabled) Icons.AutoMirrored.Filled.VolumeUp else Icons.AutoMirrored.Filled.VolumeOff,
                            contentDescription = if (session.isSoundEnabled) "Silenciar som" else "Ativar som",
                            tint = if (session.isSoundEnabled) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    IconButton(
                        onClick = onToggleTheme,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("toggle_theme_button")
                    ) {
                        Icon(
                            imageVector = if (isDarkTheme) Icons.Default.LightMode else Icons.Default.DarkMode,
                            contentDescription = if (isDarkTheme) "Modo claro" else "Modo escuro",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // Sleek Gamified Progress Strip
            val totalSafe = allFlashcardsCount.coerceAtLeast(1)
            val animatedProgress by animateFloatAsState(
                targetValue = masteredFlashcardsCount.toFloat() / totalSafe.toFloat(),
                animationSpec = tween(durationMillis = 450),
                label = "gamified_progress"
            )
            val pct = (masteredFlashcardsCount * 100) / totalSafe

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "$masteredFlashcardsCount/$allFlashcardsCount dominados ($pct%)",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Melhor seq.: ${session.bestStreak}",
                        style = MaterialTheme.typography.labelMedium,
                        color = semantic.reviewText,
                        fontWeight = FontWeight.Bold
                    )
                }
                LinearProgressIndicator(
                    progress = { animatedProgress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = semantic.masteryBorder,
                    trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
                )
            }

            // Expandable Search Bar
            AnimatedVisibility(visible = showSearchBar || session.searchQuery.isNotEmpty()) {
                OutlinedTextField(
                    value = session.searchQuery,
                    onValueChange = onSearchQueryChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .onFocusChanged { isSearchFocused = it.isFocused }
                        .testTag("flashcards_search_input"),
                    placeholder = {
                        Text("Buscar termo ou teoria…", maxLines = 1, overflow = TextOverflow.Ellipsis)
                    },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    trailingIcon = {
                        IconButton(
                            onClick = {
                                onSearchQueryChange("")
                                showSearchBar = false
                            },
                            modifier = Modifier.testTag("clear_flashcards_search_button")
                        ) {
                            Icon(Icons.Default.Close, contentDescription = "Fechar busca")
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface
                    )
                )
            }

            // Topic Pills + Theory Selector + Free Recall Toggle Chip
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box {
                    val selectedLabel = allTheories
                        .firstOrNull { it.theory.id == session.focusedTheoryId }
                        ?.let { "T${it.theory.id.toString().padStart(2, '0')}" }
                        ?: "Teoria"
                    FilterChip(
                        selected = session.focusedTheoryId != null,
                        onClick = { showTheoryDropdown = true },
                        label = { Text(selectedLabel, maxLines = 1) },
                        trailingIcon = {
                            Icon(Icons.Default.ArrowDropDown, contentDescription = "Filtrar teoria", modifier = Modifier.size(18.dp))
                        },
                        modifier = Modifier.testTag("theory_dropdown_button")
                    )
                    DropdownMenu(
                        expanded = showTheoryDropdown,
                        onDismissRequest = { showTheoryDropdown = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Todas as 19 teorias") },
                            onClick = {
                                onSelectTheoryFilter(null)
                                showTheoryDropdown = false
                            }
                        )
                        allTheories.forEach { item ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = "${item.theory.id.toString().padStart(2, '0')}. ${item.theory.title}",
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                onClick = {
                                    onSelectTheoryFilter(item.theory.id)
                                    showTheoryDropdown = false
                                }
                            )
                        }
                    }
                }
                if (!session.isQuickListMode) {
                    FilterChip(
                        selected = session.isFreeRecallMode,
                        onClick = onToggleFreeRecallMode,
                        leadingIcon = {
                            Icon(Icons.Default.VisibilityOff, contentDescription = null, modifier = Modifier.size(16.dp))
                        },
                        label = { Text("Modo Livre") },
                        modifier = Modifier.testTag("toggle_free_recall_chip")
                    )
                }
                FlashcardFilterMode.entries.forEach { mode ->
                    FilterChip(
                        selected = session.filterMode == mode && session.focusedTheoryId == null,
                        onClick = { onSelectFilterMode(mode) },
                        label = { Text(mode.label) },
                        modifier = Modifier.testTag("flashcard_mode_${mode.name.lowercase()}")
                    )
                }
                TheoryCluster.entries.forEach { cluster ->
                    FilterChip(
                        selected = session.selectedCluster == cluster,
                        onClick = {
                            onSelectCluster(if (session.selectedCluster == cluster) null else cluster)
                        },
                        label = { Text(cluster.shortTitle) },
                        modifier = Modifier.testTag("flashcard_cluster_${cluster.id}")
                    )
                }
            }

            if (deck.isEmpty() || currentItem == null) {
                val allReviewedDone = session.filterMode == FlashcardFilterMode.NEEDS_REVIEW &&
                    session.searchQuery.isBlank()
                EmptyDeckState(
                    isCompletedReview = allReviewedDone,
                    onResetFilters = onResetFilters
                )
            } else if (session.isQuickListMode) {
                QuickSummaryListView(
                    deck = deck,
                    onToggleMastered = onToggleMasteredInList,
                    modifier = Modifier.weight(1f)
                )
            } else {
                // Focused Central Stage + Ergonomic Bottom Action Dock
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Card ${safeIndex + 1} de ${deck.size}",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "Pendentes: ${deck.count { it.masteryScore < 3 }}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    val stageKey = FlashcardStageKey(
                        item = currentItem,
                        options = shuffledPresentation.first,
                        correctIdx = shuffledPresentation.second,
                        nonce = session.presentationNonce
                    )
                    AnimatedContent(
                        targetState = stageKey,
                        transitionSpec = {
                            val dir = session.lastDirection
                            (slideInHorizontally(animationSpec = tween(260)) { it * dir / 3 } +
                                fadeIn(animationSpec = tween(220)) +
                                scaleIn(initialScale = 0.96f, animationSpec = tween(240)))
                                .togetherWith(
                                    slideOutHorizontally(animationSpec = tween(200)) { -it * dir / 3 } +
                                        fadeOut(animationSpec = tween(180))
                                )
                        },
                        label = "card_swipe_transition"
                    ) { key ->
                        val isActiveKey = key.item.card.id == currentItem.card.id &&
                            key.nonce == session.presentationNonce
                        var frozenSelected by remember { mutableStateOf(session.selectedOptionIndex) }
                        var frozenOutcome by remember { mutableStateOf(session.answerOutcome) }
                        var frozenFlipped by remember { mutableStateOf(session.isFlipped) }
                        if (isActiveKey) {
                            frozenSelected = session.selectedOptionIndex
                            frozenOutcome = session.answerOutcome
                            frozenFlipped = session.isFlipped
                        }

                        FlippableChallengeCard(
                            item = key.item,
                            shuffledOptions = key.options,
                            correctOptionIndex = key.correctIdx,
                            selectedOptionIndex = frozenSelected,
                            answerOutcome = frozenOutcome,
                            isFlipped = frozenFlipped,
                            isFreeRecallMode = session.isFreeRecallMode,
                            onFlip = { if (isActiveKey) onFlipCard() },
                            onSelectOption = { idx ->
                                if (isActiveKey) onSelectOption(idx, key.item, key.correctIdx)
                            }
                        )
                    }
                }

                // Pinned Ergonomic Bottom Action Dock
                if (session.isFlipped) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = { onSendToQueueEnd(currentItem, deck.size) },
                            modifier = Modifier
                                .weight(1.1f)
                                .minimumInteractiveComponentSize()
                                .testTag("rate_review_later_button"),
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, semantic.reviewBorder),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = semantic.reviewBg.copy(alpha = 0.7f),
                                contentColor = semantic.reviewText
                            ),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 12.dp)
                        ) {
                            Icon(Icons.Default.Replay, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Revisar depois", maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }

                        Button(
                            onClick = { onMarkMastered(currentItem, deck) },
                            modifier = Modifier
                                .weight(1f)
                                .minimumInteractiveComponentSize()
                                .testTag("rate_mastered_button"),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = semantic.masteryBorder,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 12.dp)
                        ) {
                            Icon(Icons.Default.Check, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Dominei", maxLines = 1)
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onPrevCard,
                        enabled = safeIndex > 0,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("prev_card_button"),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Anterior", modifier = Modifier.size(18.dp))
                    }

                    Button(
                        onClick = onFlipCard,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .minimumInteractiveComponentSize()
                            .testTag("reveal_answer_button"),
                        contentPadding = PaddingValues(vertical = 12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Flip,
                            contentDescription = stringResource(R.string.cd_flip_card),
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(if (session.isFlipped) "Ver Pergunta" else "Ver Resposta")
                    }

                    OutlinedButton(
                        onClick = { onNextCard(deck.size) },
                        enabled = safeIndex < deck.lastIndex,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("next_card_button"),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Próximo", modifier = Modifier.size(18.dp))
                    }
                }
            }
        }

        CelebrationParticlesOverlay(triggerCount = session.celebrationTrigger)
    }
}

@Composable
private fun StreakBadge(streak: Int) {
    val active = streak >= 2
    val semantic = ContabTheme.semantic
    Surface(
        color = if (active) semantic.reviewBg else MaterialTheme.colorScheme.surfaceVariant,
        shape = RoundedCornerShape(50),
        border = if (active) BorderStroke(1.dp, semantic.reviewBorder.copy(alpha = 0.6f)) else null
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Icon(
                imageVector = Icons.Default.LocalFireDepartment,
                contentDescription = "Sequência de acertos",
                tint = if (active) semantic.reviewText else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(15.dp)
            )
            Text(
                text = "$streak",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = if (active) semantic.reviewText else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun EmptyDeckState(
    isCompletedReview: Boolean,
    onResetFilters: () -> Unit
) {
    val semantic = ContabTheme.semantic
    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = null,
                tint = semantic.masteryText,
                modifier = Modifier.size(40.dp)
            )
            Text(
                text = if (isCompletedReview) "Todos os cards revisados!" else "Nenhum card encontrado neste filtro",
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = if (isCompletedReview) {
                    "Excelente! Não há cards pendentes neste filtro. Você pode praticar todos os 57 cards novamente."
                } else {
                    "Limpe a busca ou redefina os filtros para ver todos os 57 flashcards."
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Button(
                onClick = onResetFilters,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("reset_flashcard_filters_button")
            ) {
                Text("Ver todos os 57 cards")
            }
        }
    }
}
