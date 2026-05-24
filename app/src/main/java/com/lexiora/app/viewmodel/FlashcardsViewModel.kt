package com.lexiora.app.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lexiora.app.data.local.entity.CollectionEntity
import com.lexiora.app.data.local.entity.StudySessionEntity
import com.lexiora.app.data.local.entity.WordEntity
import com.lexiora.app.domain.repository.CollectionRepository
import com.lexiora.app.domain.repository.StudySessionRepository
import com.lexiora.app.domain.repository.WordRepository
import com.lexiora.app.domain.usecase.SpacedRepetitionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class FlashcardsUiState(
    val collections: List<CollectionEntity> = emptyList(),
    val isLoading: Boolean = true
)

data class FlashcardSessionState(
    val words: List<WordEntity> = emptyList(),
    val currentIndex: Int = 0,
    val isFlipped: Boolean = false,
    val correctCount: Int = 0,
    val wrongCount: Int = 0,
    val isSessionComplete: Boolean = false,
    val startTime: Long = System.currentTimeMillis()
) {
    val currentWord: WordEntity? get() = words.getOrNull(currentIndex)
    val progress: Float get() = if (words.isNotEmpty()) currentIndex.toFloat() / words.size else 0f
    val totalWords: Int get() = words.size
}

@HiltViewModel
class FlashcardsViewModel @Inject constructor(
    private val wordRepository: WordRepository,
    private val collectionRepository: CollectionRepository,
    private val sessionRepository: StudySessionRepository,
    private val spacedRepetition: SpacedRepetitionUseCase
) : ViewModel() {

    private val _collectionsState = MutableStateFlow(FlashcardsUiState())
    val collectionsState: StateFlow<FlashcardsUiState> = _collectionsState.asStateFlow()

    private val _sessionState = MutableStateFlow(FlashcardSessionState())
    val sessionState: StateFlow<FlashcardSessionState> = _sessionState.asStateFlow()

    init {
        loadCollections()
    }

    private fun loadCollections() {
        viewModelScope.launch {
            collectionRepository.getAllCollections().collect { collections ->
                _collectionsState.value = FlashcardsUiState(
                    collections = collections,
                    isLoading = false
                )
            }
        }
    }

    fun startSession(collectionId: Long) {
        viewModelScope.launch {
            val words = if (collectionId == -1L) {
                wordRepository.getWordsForReviewLimit(20)
            } else {
                wordRepository.getWordsByCollection(collectionId).first()
            }
            _sessionState.value = FlashcardSessionState(
                words = words.shuffled(),
                startTime = System.currentTimeMillis()
            )
        }
    }

    fun flipCard() {
        _sessionState.update { it.copy(isFlipped = !it.isFlipped) }
    }

    fun onSwipeRight() {
        val state = _sessionState.value
        val word = state.currentWord ?: return

        viewModelScope.launch {
            val updated = spacedRepetition.calculateNextReview(word, SpacedRepetitionUseCase.QUALITY_CORRECT)
            wordRepository.updateWord(updated)
        }

        moveToNext(correct = true)
    }

    fun onSwipeLeft() {
        val state = _sessionState.value
        val word = state.currentWord ?: return

        viewModelScope.launch {
            val updated = spacedRepetition.calculateNextReview(word, SpacedRepetitionUseCase.QUALITY_WRONG)
            wordRepository.updateWord(updated)
        }

        moveToNext(correct = false)
    }

    private fun moveToNext(correct: Boolean) {
        _sessionState.update { state ->
            val newIndex = state.currentIndex + 1
            val isComplete = newIndex >= state.words.size

            if (isComplete) {
                saveSession(
                    correct = state.correctCount + if (correct) 1 else 0,
                    wrong = state.wrongCount + if (!correct) 1 else 0,
                    startTime = state.startTime
                )
            }

            state.copy(
                currentIndex = newIndex,
                isFlipped = false,
                correctCount = state.correctCount + if (correct) 1 else 0,
                wrongCount = state.wrongCount + if (!correct) 1 else 0,
                isSessionComplete = isComplete
            )
        }
    }

    private fun saveSession(correct: Int, wrong: Int, startTime: Long) {
        viewModelScope.launch {
            sessionRepository.insertSession(
                StudySessionEntity(
                    correctAnswers = correct,
                    wrongAnswers = wrong,
                    duration = System.currentTimeMillis() - startTime,
                    type = "flashcard"
                )
            )
        }
    }

    fun resetSession() {
        _sessionState.value = FlashcardSessionState()
    }
}
