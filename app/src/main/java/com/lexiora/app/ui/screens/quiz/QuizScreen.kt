package com.lexiora.app.ui.screens.quiz

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.lexiora.app.ui.components.*
import com.lexiora.app.ui.theme.*
import com.lexiora.app.viewmodel.QuizViewModel

@Composable
fun QuizScreen(
    onStartQuiz: (Long) -> Unit,
    viewModel: QuizViewModel = hiltViewModel()
) {
    val state by viewModel.collectionsState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        ModernTopBar(title = "Quiz Mode", subtitle = "Test your knowledge")

        if (state.isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Purple)
            }
        } else if (state.collections.isEmpty()) {
            EmptyState(
                emoji = "📝",
                title = "No collections yet",
                subtitle = "Add words to start quizzing yourself"
            )
        } else {
            LazyColumn(
                contentPadding = PaddingValues(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Button(
                        onClick = { onStartQuiz(-1L) },
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Purple)
                    ) {
                        Icon(Icons.Rounded.Shuffle, contentDescription = null, tint = Color.White)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Random Quiz", fontWeight = FontWeight.SemiBold, color = Color.White)
                    }
                }

                item {
                    Text(
                        text = "By Collection",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                items(state.collections) { collection ->
                    Card(
                        onClick = { onStartQuiz(collection.id) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = collection.emoji, fontSize = 32.sp)
                            Spacer(modifier = Modifier.width(16.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(collection.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                                Text(collection.language, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Icon(Icons.Rounded.ChevronRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
                item { Spacer(modifier = Modifier.height(80.dp)) }
            }
        }
    }
}

@Composable
fun QuizSessionScreen(
    collectionId: Long,
    onBack: () -> Unit,
    viewModel: QuizViewModel = hiltViewModel()
) {
    val state by viewModel.sessionState.collectAsState()

    LaunchedEffect(collectionId) { viewModel.startQuiz(collectionId) }

    if (state.isComplete) {
        QuizSummary(
            score = state.score,
            total = state.totalQuestions,
            onDone = { viewModel.resetQuiz(); onBack() }
        )
        return
    }

    val question = state.currentQuestion
    if (question == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            EmptyState(emoji = "🤷", title = "Not enough words", subtitle = "Add more words to play quiz mode")
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        // Top bar
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { viewModel.resetQuiz(); onBack() }) {
                Icon(Icons.Rounded.Close, contentDescription = "Close")
            }
            AnimatedLinearProgressBar(
                progress = state.progress,
                modifier = Modifier.weight(1f).padding(horizontal = 12.dp),
                height = 6.dp
            )
            Text(
                text = "${state.currentIndex + 1}/${state.totalQuestions}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Score
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Score: ${state.score}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = Purple
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Question word
            Text(
                text = "What is the translation of:",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = question.word.word,
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            if (question.word.transcription.isNotBlank()) {
                Text(
                    text = question.word.transcription,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Options
            question.options.forEachIndexed { index, option ->
                val isSelected = state.selectedAnswer == index
                val isCorrect = index == question.correctIndex
                val bgColor = when {
                    !state.isAnswered -> MaterialTheme.colorScheme.surface
                    isCorrect -> SuccessGreen.copy(alpha = 0.1f)
                    isSelected && !isCorrect -> ErrorRed.copy(alpha = 0.1f)
                    else -> MaterialTheme.colorScheme.surface
                }
                val borderColor = when {
                    !state.isAnswered && isSelected -> Purple
                    state.isAnswered && isCorrect -> SuccessGreen
                    state.isAnswered && isSelected && !isCorrect -> ErrorRed
                    else -> Color.Transparent
                }

                Card(
                    onClick = { if (!state.isAnswered) viewModel.selectAnswer(index) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(2.dp, borderColor, RoundedCornerShape(16.dp)),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = bgColor)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = option,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = if (state.isAnswered && isCorrect) FontWeight.Bold else FontWeight.Normal,
                            modifier = Modifier.weight(1f)
                        )
                        if (state.isAnswered && isCorrect) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = SuccessGreen)
                        } else if (state.isAnswered && isSelected && !isCorrect) {
                            Icon(Icons.Rounded.Cancel, contentDescription = null, tint = ErrorRed)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Next button
            AnimatedVisibility(visible = state.isAnswered) {
                Button(
                    onClick = { viewModel.nextQuestion() },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Purple)
                ) {
                    Text(
                        text = if (state.currentIndex < state.totalQuestions - 1) "Next" else "Finish",
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
private fun QuizSummary(
    score: Int,
    total: Int,
    onDone: () -> Unit
) {
    val pct = if (total > 0) (score.toFloat() / total * 100).toInt() else 0
    val showConfetti = pct >= 80

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .statusBarsPadding()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = when {
                    pct >= 90 -> "🏆"
                    pct >= 70 -> "🎉"
                    pct >= 50 -> "👍"
                    else -> "💪"
                },
                fontSize = 72.sp
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Quiz Complete!",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))

            AnimatedCircularProgress(
                progress = score.toFloat() / total.coerceAtLeast(1),
                size = 140.dp,
                strokeWidth = 12.dp,
                color = when {
                    pct >= 80 -> SuccessGreen
                    pct >= 50 -> WarningOrange
                    else -> ErrorRed
                }
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("$score/$total", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    Text("$pct%", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            Button(
                onClick = onDone,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Purple)
            ) {
                Text("Done", fontWeight = FontWeight.SemiBold, color = Color.White)
            }
        }
        if (showConfetti) {
            ConfettiEffect(trigger = true, modifier = Modifier.fillMaxSize())
        }
    }
}
