package com.lexiora.app.viewmodel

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

data class QuizQuestion(
    val word: WordEntity,
    val options: List<String>,
    val correctIndex: Int
)

data class QuizUiState(
    val collections: List<CollectionEntity> = emptyList(),
    val isLoading: Boolean = true
)

data class QuizSessionState(
    val questions: List<QuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val score: Int = 0,
    val selectedAnswer: Int? = null,
    val isAnswered: Boolean = false,
    val isComplete: Boolean = false,
    val startTime: Long = System.currentTimeMillis()
) {
    val currentQuestion: QuizQuestion? get() = questions.getOrNull(currentIndex)
    val progress: Float get() = if (questions.isNotEmpty()) currentIndex.toFloat() / questions.size else 0f
    val totalQuestions: Int get() = questions.size
    val wrongAnswers: Int get() = (currentIndex - score).coerceAtLeast(0)
}

@HiltViewModel
class QuizViewModel @Inject constructor(
    private val wordRepository: WordRepository,
    private val collectionRepository: CollectionRepository,
    private val sessionRepository: StudySessionRepository,
    private val spacedRepetition: SpacedRepetitionUseCase
) : ViewModel() {

    private val _collectionsState = MutableStateFlow(QuizUiState())
    val collectionsState: StateFlow<QuizUiState> = _collectionsState.asStateFlow()

    private val _sessionState = MutableStateFlow(QuizSessionState())
    val sessionState: StateFlow<QuizSessionState> = _sessionState.asStateFlow()

    init {
        loadCollections()
    }

    private fun loadCollections() {
        viewModelScope.launch {
            collectionRepository.getAllCollections().collect { collections ->
                _collectionsState.value = QuizUiState(
                    collections = collections,
                    isLoading = false
                )
            }
        }
    }

    fun startQuiz(collectionId: Long) {
        viewModelScope.launch {
            val words = if (collectionId == -1L) {
                wordRepository.getRandomWords(10)
            } else {
                wordRepository.getWordsByCollection(collectionId).first().shuffled().take(10)
            }

            if (words.size < 2) return@launch

            val allWords = wordRepository.getRandomWords(50)
            val questions = words.map { word ->
                val wrongOptions = allWords
                    .filter { it.id != word.id }
                    .shuffled()
                    .take(3)
                    .map { it.translation }

                val options = (wrongOptions + word.translation).shuffled()
                val correctIdx = options.indexOf(word.translation)

                QuizQuestion(
                    word = word,
                    options = options,
                    correctIndex = correctIdx
                )
            }

            _sessionState.value = QuizSessionState(
                questions = questions,
                startTime = System.currentTimeMillis()
            )
        }
    }

    fun selectAnswer(index: Int) {
        val state = _sessionState.value
        if (state.isAnswered) return
        val question = state.currentQuestion ?: return
        val isCorrect = index == question.correctIndex

        viewModelScope.launch {
            val quality = if (isCorrect) SpacedRepetitionUseCase.QUALITY_CORRECT
            else SpacedRepetitionUseCase.QUALITY_WRONG
            val updated = spacedRepetition.calculateNextReview(question.word, quality)
            wordRepository.updateWord(updated)
        }

        _sessionState.update {
            it.copy(
                selectedAnswer = index,
                isAnswered = true,
                score = if (isCorrect) it.score + 1 else it.score
            )
        }
    }

    fun nextQuestion() {
        _sessionState.update { state ->
            val newIndex = state.currentIndex + 1
            val isComplete = newIndex >= state.questions.size

            if (isComplete) {
                saveSession(state.score, state.wrongAnswers, state.startTime)
            }

            state.copy(
                currentIndex = newIndex,
                selectedAnswer = null,
                isAnswered = false,
                isComplete = isComplete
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
                    type = "quiz"
                )
            )
        }
    }

    fun resetQuiz() {
        _sessionState.value = QuizSessionState()
    }
}
