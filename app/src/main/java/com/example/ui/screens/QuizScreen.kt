package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.TheoryCluster
import com.example.data.model.TheoryWithProgress
import com.example.ui.QuizSessionState
import com.example.ui.components.ClusterBadge
import com.example.ui.components.MasteryProgressRing
import com.example.ui.theme.ContabTheme

@Composable
fun QuizScreen(
    session: QuizSessionState,
    allTheories: List<TheoryWithProgress>,
    onStartQuiz: (modeTitle: String, cluster: TheoryCluster?, limit: Int?) -> Unit,
    onSelectOption: (Int) -> Unit,
    onSubmitAnswer: () -> Unit,
    onNextQuestion: () -> Unit,
    onExitQuiz: () -> Unit,
    onReviewTheory: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    if (session.isActive) {
        BackHandler(onBack = onExitQuiz)
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (!session.isActive) {
                QuizModeSelection(onStartQuiz = onStartQuiz)
            } else if (session.isFinished) {
                QuizResultsView(
                    session = session,
                    allTheories = allTheories,
                    onReviewTheory = onReviewTheory,
                    onExitQuiz = onExitQuiz,
                    onRetry = {
                        onStartQuiz(session.modeTitle, session.cluster, session.limit)
                    }
                )
            } else {
                ActiveQuizQuestionView(
                    session = session,
                    onSelectOption = onSelectOption,
                    onSubmitAnswer = onSubmitAnswer,
                    onNextQuestion = onNextQuestion,
                    onExitQuiz = onExitQuiz
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun QuizModeSelection(
    onStartQuiz: (modeTitle: String, cluster: TheoryCluster?, limit: Int?) -> Unit
) {
    Text(
        text = "Simulados de Fixação",
        style = MaterialTheme.typography.headlineMedium,
        color = MaterialTheme.colorScheme.onBackground
    )
    Text(
        text = "Teste sua capacidade de identificar conceitos, autores e aplicações contábeis de cada teoria.",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )

    QuizModeCard(
        title = "Simulado Completo (19 Teorias)",
        subtitle = "Uma questão contextualizada para cada teoria da atividade.",
        badgeText = "19 questões",
        icon = Icons.Default.School,
        accentColor = MaterialTheme.colorScheme.primary,
        testTag = "start_full_quiz_button",
        onClick = { onStartQuiz("Simulado Completo (19)", null, null) }
    )

    QuizModeCard(
        title = "Quiz Rápido",
        subtitle = "Revisão expressa com 5 questões sorteadas entre todas as teorias.",
        badgeText = "5 questões",
        icon = Icons.Default.Bolt,
        accentColor = MaterialTheme.colorScheme.secondary,
        testTag = "start_quick_quiz_button",
        onClick = { onStartQuiz("Quiz Rápido (5)", null, 5) }
    )

    Text(
        text = "Praticar por Eixo Temático",
        style = MaterialTheme.typography.titleMedium,
        modifier = Modifier.padding(top = 6.dp)
    )

    TheoryCluster.entries.forEach { cluster ->
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.medium)
                .clickable { onStartQuiz("Eixo: ${cluster.shortTitle}", cluster, null) }
                .testTag("start_cluster_quiz_${cluster.id}"),
            color = MaterialTheme.colorScheme.surface,
            shape = MaterialTheme.shapes.medium,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = cluster.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = cluster.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun QuizModeCard(
    title: String,
    subtitle: String,
    badgeText: String,
    icon: ImageVector,
    accentColor: Color,
    testTag: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.large)
            .clickable(onClick = onClick)
            .testTag(testTag),
        color = MaterialTheme.colorScheme.surface,
        shape = MaterialTheme.shapes.large,
        border = BorderStroke(1.5.dp, accentColor.copy(alpha = 0.45f)),
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = accentColor.copy(alpha = 0.14f),
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier.size(52.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accentColor,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Surface(
                    color = accentColor.copy(alpha = 0.12f),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = badgeText,
                        style = MaterialTheme.typography.labelSmall,
                        color = accentColor,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun ActiveQuizQuestionView(
    session: QuizSessionState,
    onSelectOption: (Int) -> Unit,
    onSubmitAnswer: () -> Unit,
    onNextQuestion: () -> Unit,
    onExitQuiz: () -> Unit
) {
    val question = session.questions.getOrNull(session.currentIndex) ?: return

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Questão ${session.currentIndex + 1} de ${session.questions.size}",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.primary
        )
        TextButton(
            onClick = onExitQuiz,
            modifier = Modifier.testTag("exit_quiz_button")
        ) {
            Text("Encerrar")
        }
    }

    LinearProgressIndicator(
        progress = { (session.currentIndex + 1).toFloat() / session.questions.size.toFloat() },
        modifier = Modifier
            .fillMaxWidth()
            .height(6.dp)
            .clip(RoundedCornerShape(3.dp)),
        color = MaterialTheme.colorScheme.primary,
        trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
    )

    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = MaterialTheme.shapes.large,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ClusterBadge(cluster = question.cluster)
            Text(
                text = question.question,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }

    val semantic = ContabTheme.semantic
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        question.options.forEachIndexed { index, optionText ->
            val isSelected = session.selectedOptionIndex == index
            val isCorrectOption = index == question.correctIndex

            val borderColor = when {
                session.isAnswerSubmitted && isCorrectOption -> semantic.masteryBorder
                session.isAnswerSubmitted && isSelected && !isCorrectOption -> semantic.errorBorder
                isSelected -> MaterialTheme.colorScheme.primary
                else -> MaterialTheme.colorScheme.outlineVariant
            }
            val containerColor = when {
                session.isAnswerSubmitted && isCorrectOption -> semantic.masteryBg
                session.isAnswerSubmitted && isSelected && !isCorrectOption -> semantic.errorBg
                isSelected -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                else -> MaterialTheme.colorScheme.surface
            }

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .clip(MaterialTheme.shapes.medium)
                    .clickable(enabled = !session.isAnswerSubmitted) { onSelectOption(index) }
                    .testTag("quiz_option_$index"),
                color = containerColor,
                shape = MaterialTheme.shapes.medium,
                border = BorderStroke(if (isSelected || (session.isAnswerSubmitted && isCorrectOption)) 2.dp else 1.dp, borderColor)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = borderColor.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.size(28.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = ('A' + index).toString(),
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = if (session.isAnswerSubmitted && isCorrectOption) semantic.masteryText
                                else if (session.isAnswerSubmitted && isSelected) semantic.errorText
                                else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                    Text(
                        text = optionText,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                    if (session.isAnswerSubmitted && isCorrectOption) {
                        Icon(Icons.Default.CheckCircle, contentDescription = "Correta", tint = semantic.masteryText)
                    } else if (session.isAnswerSubmitted && isSelected && !isCorrectOption) {
                        Icon(Icons.Default.Close, contentDescription = "Incorreta", tint = semantic.errorText)
                    }
                }
            }
        }
    }

    AnimatedVisibility(visible = session.isAnswerSubmitted) {
        Surface(
            color = MaterialTheme.colorScheme.surfaceVariant,
            shape = MaterialTheme.shapes.medium,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "Comentário • ${question.theoryTitle}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = question.explanation,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }

    if (!session.isAnswerSubmitted) {
        Button(
            onClick = onSubmitAnswer,
            enabled = session.selectedOptionIndex != null,
            modifier = Modifier
                .fillMaxWidth()
                .minimumInteractiveComponentSize()
                .testTag("submit_quiz_answer_button"),
            contentPadding = PaddingValues(vertical = 14.dp)
        ) {
            Text("Confirmar Resposta")
        }
    } else {
        Button(
            onClick = onNextQuestion,
            modifier = Modifier
                .fillMaxWidth()
                .minimumInteractiveComponentSize()
                .testTag("next_quiz_question_button"),
            contentPadding = PaddingValues(vertical = 14.dp)
        ) {
            Text(
                if (session.currentIndex + 1 >= session.questions.size) "Ver Resultado Final" else "Próxima Questão"
            )
            Spacer(modifier = Modifier.width(6.dp))
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
        }
    }
}

@Composable
private fun QuizResultsView(
    session: QuizSessionState,
    allTheories: List<TheoryWithProgress>,
    onReviewTheory: (Int) -> Unit,
    onExitQuiz: () -> Unit,
    onRetry: () -> Unit
) {
    val total = session.questions.size.coerceAtLeast(1)
    val ratio = session.correctCount.toFloat() / total.toFloat()
    val percentage = (ratio * 100).toInt()

    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = MaterialTheme.shapes.large,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Icon(
                imageVector = Icons.Default.EmojiEvents,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.size(42.dp)
            )
            Text(
                text = session.modeTitle,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.secondary
            )
            val semantic = ContabTheme.semantic
            MasteryProgressRing(
                progress = ratio,
                centerTitle = "$percentage%",
                centerSubtitle = "${session.correctCount}/$total acertos",
                activeColor = if (percentage >= 70) semantic.masteryBorder else MaterialTheme.colorScheme.secondary
            )
            Text(
                text = when {
                    percentage >= 85 -> "Excelente domínio científico!"
                    percentage >= 60 -> "Bom desempenho! Revise os pontos pendentes."
                    else -> "Continue praticando com os guias e flashcards."
                },
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.SemiBold
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onExitQuiz,
                    modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .testTag("quiz_back_to_modes_button")
                ) {
                    Text("Modos")
                }
                Button(
                    onClick = onRetry,
                    modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .testTag("quiz_retry_button")
                ) {
                    Text("Refazer")
                }
            }
        }
    }

    if (session.missedTheoryIds.isNotEmpty()) {
        Text(
            text = "Teorias recomendadas para revisão",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(top = 4.dp)
        )
        val missedList = allTheories.filter { it.theory.id in session.missedTheoryIds }
        missedList.forEach { item ->
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(MaterialTheme.shapes.medium)
                    .clickable { onReviewTheory(item.theory.id) }
                    .testTag("review_missed_theory_${item.theory.id}"),
                color = MaterialTheme.colorScheme.surface,
                shape = MaterialTheme.shapes.medium,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = item.theory.title,
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            text = item.theory.authorsAndYear,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = "Abrir guia",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
