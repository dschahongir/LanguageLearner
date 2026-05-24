package com.lexiora.app.ui.screens.collections

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.lexiora.app.ui.components.ModernTopBar
import com.lexiora.app.ui.theme.Purple
import com.lexiora.app.viewmodel.CollectionsViewModel

@Composable
fun AddEditWordScreen(
    collectionId: Long,
    wordId: Long? = null,
    onBack: () -> Unit,
    viewModel: CollectionsViewModel = hiltViewModel()
) {
    val isEditing = wordId != null && wordId > 0
    val formState by viewModel.wordFormState.collectAsState()

    var word by remember { mutableStateOf("") }
    var translation by remember { mutableStateOf("") }
    var transcription by remember { mutableStateOf("") }
    var example by remember { mutableStateOf("") }

    LaunchedEffect(wordId) {
        if (isEditing && wordId != null) {
            viewModel.loadWordForEdit(wordId)
        } else {
            viewModel.resetWordForm(collectionId)
        }
    }

    LaunchedEffect(formState) {
        if (isEditing && formState.id > 0) {
            word = formState.word
            translation = formState.translation
            transcription = formState.transcription
            example = formState.example
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        ModernTopBar(
            title = if (isEditing) "Edit Word" else "Add Word",
            onBackClick = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = word,
                onValueChange = { word = it },
                label = { Text("Word") },
                placeholder = { Text("e.g., Hello") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )
            OutlinedTextField(
                value = translation,
                onValueChange = { translation = it },
                label = { Text("Translation") },
                placeholder = { Text("e.g., Привет") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )
            OutlinedTextField(
                value = transcription,
                onValueChange = { transcription = it },
                label = { Text("Transcription (optional)") },
                placeholder = { Text("e.g., [həˈloʊ]") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )
            OutlinedTextField(
                value = example,
                onValueChange = { example = it },
                label = { Text("Example sentence (optional)") },
                placeholder = { Text("e.g., Hello, how are you?") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                maxLines = 3
            )

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    if (word.isNotBlank() && translation.isNotBlank()) {
                        if (isEditing) {
                            viewModel.updateWord(
                                formState.copy(
                                    word = word,
                                    translation = translation,
                                    transcription = transcription,
                                    example = example
                                )
                            )
                        } else {
                            viewModel.addWord(collectionId, word, translation, transcription, example)
                        }
                        onBack()
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Purple),
                enabled = word.isNotBlank() && translation.isNotBlank()
            ) {
                Text(
                    text = if (isEditing) "Save" else "Add Word",
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }
        }
    }
}
