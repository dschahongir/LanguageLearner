package com.lexiora.app.ui.screens.collections

import androidx.compose.foundation.background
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
import com.lexiora.app.data.local.entity.WordEntity
import com.lexiora.app.domain.usecase.MasteryLevel
import com.lexiora.app.domain.usecase.SpacedRepetitionUseCase
import com.lexiora.app.ui.components.*
import com.lexiora.app.ui.theme.*
import com.lexiora.app.viewmodel.CollectionsViewModel

@Composable
fun CollectionDetailScreen(
    collectionId: Long,
    onBack: () -> Unit,
    onAddWord: (Long) -> Unit,
    viewModel: CollectionsViewModel = hiltViewModel()
) {
    val state by viewModel.detailState.collectAsState()
    val spacedRepetition = remember { SpacedRepetitionUseCase() }

    LaunchedEffect(collectionId) { viewModel.loadCollectionDetail(collectionId) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        ModernTopBar(
            title = state.collection?.title ?: "Collection",
            subtitle = "${state.words.size} words",
            onBackClick = onBack,
            actions = {
                IconButton(onClick = { onAddWord(collectionId) }) {
                    Icon(Icons.Rounded.Add, contentDescription = "Add Word", tint = Purple)
                }
            }
        )

        if (state.isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Purple)
            }
        } else if (state.words.isEmpty()) {
            EmptyState(
                emoji = "📝",
                title = "No words yet",
                subtitle = "Tap + to add your first word"
            )
        } else {
            LazyColumn(
                contentPadding = PaddingValues(20.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Collection stats
                item {
                    val mastered = state.words.count { it.repetitions >= 3 }
                    val total = state.words.size
                    if (total > 0) mastered.toFloat() / total else 0f

                    SurfaceCard {
                        ProgressWithLabel(
                            current = mastered,
                            total = total,
                            label = "Mastery Progress"
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }

                items(state.words, key = { it.id }) { word ->
                    WordItem(
                        word = word,
                        masteryLevel = spacedRepetition.getMasteryLevel(word),
                        onDelete = { viewModel.deleteWord(word) }
                    )
                }

                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}

@Composable
private fun WordItem(
    word: WordEntity,
    masteryLevel: MasteryLevel,
    onDelete: () -> Unit
) {
    var showMenu by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Mastery indicator
            Box(
                modifier = Modifier
                    .size(8.dp, 40.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(Color(masteryLevel.color))
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = word.word,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (word.transcription.isNotBlank()) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = word.transcription,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Text(
                    text = word.translation,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (word.example.isNotBlank()) {
                    Text(
                        text = word.example,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                        maxLines = 1
                    )
                }
            }

            Box {
                IconButton(onClick = { showMenu = true }) {
                    Icon(
                        Icons.Rounded.MoreVert,
                        contentDescription = "More",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                DropdownMenu(expanded = showMenu, onDismissRequest = { showMenu = false }) {
                    DropdownMenuItem(
                        text = { Text("Delete") },
                        onClick = { onDelete(); showMenu = false },
                        leadingIcon = { Icon(Icons.Rounded.Delete, contentDescription = null, tint = ErrorRed) }
                    )
                }
            }
        }
    }
}
