package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.data.model.FlashcardItem
import com.example.data.model.FlashcardWithProgress
import com.example.ui.CardAnswerOutcome
import com.example.ui.theme.ContabTheme
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun FlippableChallengeCard(
    item: FlashcardWithProgress,
    shuffledOptions: List<String>,
    correctOptionIndex: Int,
    selectedOptionIndex: Int?,
    answerOutcome: CardAnswerOutcome,
    isFlipped: Boolean,
    isFreeRecallMode: Boolean,
    onFlip: () -> Unit,
    onSelectOption: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioLowBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "elastic_card_flip"
    )
    val liftScale = 1f + 0.025f * sin(Math.toRadians(rotation.toDouble())).toFloat()
    val showingBack = rotation > 90f
    val isMastered = item.masteryScore >= 3

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 240.dp)
            .graphicsLayer {
                rotationY = rotation
                scaleX = liftScale
                scaleY = liftScale
                cameraDistance = 14 * density
            }
            .clip(RoundedCornerShape(24.dp))
            .clickable(onClick = onFlip)
            .testTag("flashcard_surface"),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            width = if (showingBack) 1.5.dp else 1.dp,
            color = if (showingBack) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
        ),
        shadowElevation = 6.dp,
        tonalElevation = 2.dp
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer {
                    if (showingBack) rotationY = 180f
                }
                .padding(20.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ClusterBadge(cluster = item.card.cluster)
                    val semantic = ContabTheme.semantic
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (showingBack && answerOutcome != CardAnswerOutcome.UNANSWERED) {
                            OutcomeBadge(outcome = answerOutcome)
                        } else if (isMastered) {
                            Surface(color = semantic.masteryBg, shape = RoundedCornerShape(50)) {
                                Text(
                                    text = "✓ Dominado",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = semantic.masteryText,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = if (showingBack) "VERSO" else "#${item.card.id.toString().padStart(2, '0')}",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                Text(
                    text = "${item.card.theoryId}. ${item.card.theoryTitle}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.secondary,
                    fontWeight = FontWeight.SemiBold
                )

                if (!showingBack) {
                    Text(
                        text = item.card.prompt,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    AnimatedVisibility(visible = !isFreeRecallMode) {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.padding(top = 4.dp)
                        ) {
                            shuffledOptions.forEachIndexed { idx, optionText ->
                                OptionChallengeItem(
                                    index = idx,
                                    text = optionText,
                                    isSelected = selectedOptionIndex == idx,
                                    isCorrectOption = idx == correctOptionIndex,
                                    hasAnswered = selectedOptionIndex != null,
                                    onClick = { onSelectOption(idx) }
                                )
                            }
                        }
                    }

                    if (isFreeRecallMode) {
                        Text(
                            text = "Modo Livre ativo: tente lembrar a resposta e toque no card para revelar.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                } else {
                    EnhancedCardBack(card = item.card)
                }
            }
        }
    }
}

@Composable
private fun OptionChallengeItem(
    index: Int,
    text: String,
    isSelected: Boolean,
    isCorrectOption: Boolean,
    hasAnswered: Boolean,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val pressScale by animateFloatAsState(
        targetValue = if (isPressed) 0.96f else 1f,
        animationSpec = tween(durationMillis = 90),
        label = "option_press_scale"
    )

    val semantic = ContabTheme.semantic
    val shakeOffset = remember { Animatable(0f) }
    LaunchedEffect(hasAnswered, isSelected) {
        if (hasAnswered && isSelected && !isCorrectOption) {
            val sequence = listOf(-16f, 16f, -12f, 12f, -6f, 6f, 0f)
            sequence.forEach { target ->
                shakeOffset.animateTo(target, animationSpec = tween(durationMillis = 42))
            }
        } else {
            shakeOffset.snapTo(0f)
        }
    }

    val containerColor = when {
        hasAnswered && isCorrectOption -> semantic.masteryBg
        hasAnswered && isSelected && !isCorrectOption -> semantic.errorBg
        else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
    }
    val borderColor = when {
        hasAnswered && isCorrectOption -> semantic.masteryBorder
        hasAnswered && isSelected && !isCorrectOption -> semantic.errorBorder
        else -> MaterialTheme.colorScheme.outlineVariant
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize()
            .offset { IntOffset(shakeOffset.value.roundToInt(), 0) }
            .graphicsLayer {
                scaleX = pressScale
                scaleY = pressScale
            }
            .clip(RoundedCornerShape(14.dp))
            .clickable(
                enabled = !hasAnswered,
                interactionSource = interactionSource,
                indication = androidx.compose.material3.ripple(),
                onClick = onClick
            )
            .testTag("flashcard_option_$index"),
        shape = RoundedCornerShape(14.dp),
        color = containerColor,
        border = BorderStroke(if (hasAnswered && (isCorrectOption || isSelected)) 1.5.dp else 1.dp, borderColor)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = borderColor.copy(alpha = 0.22f),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.size(26.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = ('A' + index).toString(),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = when {
                            hasAnswered && isCorrectOption -> semantic.masteryText
                            hasAnswered && isSelected -> semantic.errorText
                            else -> MaterialTheme.colorScheme.onSurface
                        }
                    )
                }
            }

            Text(
                text = text,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f)
            )

            if (hasAnswered && isCorrectOption) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Alternativa correta",
                    tint = semantic.masteryText,
                    modifier = Modifier.size(20.dp)
                )
            } else if (hasAnswered && isSelected && !isCorrectOption) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Alternativa incorreta",
                    tint = semantic.errorText,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
private fun OutcomeBadge(outcome: CardAnswerOutcome) {
    val semantic = ContabTheme.semantic
    val (bg, fg) = when (outcome) {
        CardAnswerOutcome.CORRECT -> semantic.masteryBg to semantic.masteryText
        CardAnswerOutcome.WRONG -> semantic.errorBg to semantic.errorText
        CardAnswerOutcome.SKIPPED -> semantic.reviewBg to semantic.reviewText
        CardAnswerOutcome.UNANSWERED -> MaterialTheme.colorScheme.surfaceVariant to MaterialTheme.colorScheme.onSurfaceVariant
    }
    Surface(color = bg, shape = RoundedCornerShape(50)) {
        Text(
            text = outcome.badgeText,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = fg,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun EnhancedCardBack(card: FlashcardItem) {
    val semantic = ContabTheme.semantic
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        BackExplanationBlock(
            title = "Por que esta é a correta",
            body = card.directAnswer,
            containerColor = semantic.masteryBg.copy(alpha = 0.65f),
            accentColor = semantic.masteryText,
            borderColor = semantic.masteryBorder
        )
        BackExplanationBlock(
            title = "Por que as outras estão erradas (Pegadinha)",
            body = card.whyOthersAreWrong,
            containerColor = semantic.reviewBg.copy(alpha = 0.65f),
            accentColor = semantic.reviewText,
            borderColor = semantic.reviewBorder
        )
        BackExplanationBlock(
            title = "Na Prática / Exemplo",
            body = card.practicalExample,
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.8f),
            accentColor = MaterialTheme.colorScheme.secondary,
            borderColor = MaterialTheme.colorScheme.secondary
        )
    }
}

@Composable
private fun BackExplanationBlock(
    title: String,
    body: String,
    containerColor: Color,
    accentColor: Color,
    borderColor: Color
) {
    Surface(
        color = containerColor,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, borderColor.copy(alpha = 0.45f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = accentColor
            )
            Text(
                text = body,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun QuickSummaryListView(
    deck: List<FlashcardWithProgress>,
    onToggleMastered: (FlashcardWithProgress) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(deck, key = { it.card.id }) { item ->
            val isMastered = item.masteryScore >= 3
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("quick_list_card_${item.card.id}")
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ClusterBadge(cluster = item.card.cluster)
                        FilterChip(
                            selected = isMastered,
                            onClick = { onToggleMastered(item) },
                            label = { Text(if (isMastered) "✓ Dominado" else "Marcar domínio") },
                            modifier = Modifier.testTag("quick_list_master_${item.card.id}")
                        )
                    }
                    Text(
                        text = "${item.card.theoryId}. ${item.card.theoryTitle}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = item.card.prompt,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    EnhancedCardBack(card = item.card)
                }
            }
        }
    }
}
