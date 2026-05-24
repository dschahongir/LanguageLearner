package com.lexiora.app.ui.screens.flashcards

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.lexiora.app.ui.components.*
import com.lexiora.app.ui.theme.*
import com.lexiora.app.viewmodel.FlashcardsViewModel

@Composable
fun FlashcardsScreen(
    onStartSession: (Long) -> Unit,
    viewModel: FlashcardsViewModel = hiltViewModel()
) {
    val state by viewModel.collectionsState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        ModernTopBar(title = "Flashcards", subtitle = "Choose a collection to study")

        if (state.isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Purple)
            }
        } else if (state.collections.isEmpty()) {
            EmptyState(
                emoji = "📭",
                title = "No collections yet",
                subtitle = "Create a collection in the Library tab to start studying"
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Review all due words
                item {
                    Button(
                        onClick = { onStartSession(-1L) },
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Purple)
                    ) {
                        Icon(Icons.Rounded.Bolt, contentDescription = null, tint = Color.White)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Review All Due Words", fontWeight = FontWeight.SemiBold, color = Color.White)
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
                        onClick = { onStartSession(collection.id) },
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
                                Text(
                                    text = collection.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = collection.language,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                Icons.Rounded.ChevronRight,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(80.dp)) }
            }
        }
    }
}

@Composable
fun FlashcardSessionScreen(
    collectionId: Long,
    onBack: () -> Unit,
    viewModel: FlashcardsViewModel = hiltViewModel()
) {
    val state by viewModel.sessionState.collectAsState()

    LaunchedEffect(collectionId) { viewModel.startSession(collectionId) }

    if (state.isSessionComplete) {
        SessionSummary(
            correct = state.correctCount,
            wrong = state.wrongCount,
            total = state.totalWords,
            onDone = {
                viewModel.resetSession()
                onBack()
            }
        )
        return
    }

    val word = state.currentWord
    if (word == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            EmptyState(
                emoji = "✨",
                title = "No words to review",
                subtitle = "All caught up! Come back later."
            )
        }
        return
    }

    var offsetX by remember { mutableFloatStateOf(0f) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        // Top bar with progress
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { viewModel.resetSession(); onBack() }) {
                Icon(Icons.Rounded.Close, contentDescription = "Close")
            }
            AnimatedLinearProgressBar(
                progress = state.progress,
                modifier = Modifier.weight(1f).padding(horizontal = 12.dp),
                height = 6.dp
            )
            Text(
                text = "${state.currentIndex + 1}/${state.totalWords}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Swipe hint
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 40.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("← Don't know", style = MaterialTheme.typography.labelSmall, color = ErrorRed.copy(alpha = 0.6f))
            Text("Know →", style = MaterialTheme.typography.labelSmall, color = SuccessGreen.copy(alpha = 0.6f))
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Flashcard with swipe
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(horizontal = 32.dp)
                .pointerInput(state.currentIndex) {
                    detectHorizontalDragGestures(
                        onDragEnd = {
                            when {
                                offsetX > 150f -> viewModel.onSwipeRight()
                                offsetX < -150f -> viewModel.onSwipeLeft()
                            }
                            offsetX = 0f
                        },
                        onHorizontalDrag = { _, dragAmount ->
                            offsetX += dragAmount
                        }
                    )
                }
                .graphicsLayer {
                    translationX = offsetX
                    rotationZ = offsetX / 40f
                },
            contentAlignment = Alignment.Center
        ) {
            FlashcardComposable(
                word = word,
                isFlipped = state.isFlipped,
                onFlip = { viewModel.flipCard() }
            )
        }

        // Action buttons
        Row(
            modifier = Modifier.fillMaxWidth().padding(32.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            FloatingActionButton(
                onClick = { viewModel.onSwipeLeft() },
                containerColor = ErrorRed.copy(alpha = 0.1f),
                elevation = FloatingActionButtonDefaults.elevation(0.dp)
            ) {
                Icon(Icons.Rounded.Close, contentDescription = "Don't know", tint = ErrorRed)
            }
            FloatingActionButton(
                onClick = { viewModel.flipCard() },
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                elevation = FloatingActionButtonDefaults.elevation(0.dp)
            ) {
                Icon(Icons.Rounded.Flip, contentDescription = "Flip", tint = MaterialTheme.colorScheme.onSurface)
            }
            FloatingActionButton(
                onClick = { viewModel.onSwipeRight() },
                containerColor = SuccessGreen.copy(alpha = 0.1f),
                elevation = FloatingActionButtonDefaults.elevation(0.dp)
            ) {
                Icon(Icons.Rounded.Check, contentDescription = "Know", tint = SuccessGreen)
            }
        }
    }
}

@Composable
private fun SessionSummary(
    correct: Int,
    wrong: Int,
    total: Int,
    onDone: () -> Unit
) {
    val accuracy = if (total > 0) (correct.toFloat() / total * 100).toInt() else 0
    val showConfetti = accuracy >= 80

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
                text = if (accuracy >= 80) "🎉" else if (accuracy >= 50) "👍" else "💪",
                fontSize = 72.sp
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Session Complete!",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "$accuracy% accuracy",
                style = MaterialTheme.typography.titleLarge,
                color = Purple
            )
            Spacer(modifier = Modifier.height(32.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("$correct", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = SuccessGreen)
                    Text("Correct", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("$wrong", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = ErrorRed)
                    Text("Wrong", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("$total", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                    Text("Total", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
