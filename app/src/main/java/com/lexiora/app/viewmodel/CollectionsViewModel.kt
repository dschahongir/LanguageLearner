package com.lexiora.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lexiora.app.data.local.entity.CollectionEntity
import com.lexiora.app.data.local.entity.WordEntity
import com.lexiora.app.domain.repository.CollectionRepository
import com.lexiora.app.domain.repository.WordRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CollectionWithStats(
    val collection: CollectionEntity,
    val wordCount: Int = 0,
    val masteredCount: Int = 0
) {
    val masteryPercentage: Float
        get() = if (wordCount > 0) masteredCount.toFloat() / wordCount else 0f
}

data class CollectionsUiState(
    val collections: List<CollectionWithStats> = emptyList(),
    val isLoading: Boolean = true,
    val searchQuery: String = ""
)

data class CollectionDetailState(
    val collection: CollectionEntity? = null,
    val words: List<WordEntity> = emptyList(),
    val isLoading: Boolean = true,
    val searchQuery: String = ""
)

@HiltViewModel
class CollectionsViewModel @Inject constructor(
    private val collectionRepository: CollectionRepository,
    private val wordRepository: WordRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CollectionsUiState())
    val uiState: StateFlow<CollectionsUiState> = _uiState.asStateFlow()

    private val _detailState = MutableStateFlow(CollectionDetailState())
    val detailState: StateFlow<CollectionDetailState> = _detailState.asStateFlow()

    private val _wordFormState = MutableStateFlow(WordEntity(word = "", translation = "", collectionId = 0))
    val wordFormState: StateFlow<WordEntity> = _wordFormState.asStateFlow()

    init {
        loadCollections()
    }

    private fun loadCollections() {
        viewModelScope.launch {
            collectionRepository.getAllCollections().collect { collections ->
                val withStats = mutableListOf<CollectionWithStats>()
                for (collection in collections) {
                    val wordCount = wordRepository.getWordCountByCollection(collection.id).first()
                    val masteredCount = wordRepository.getMasteredCountByCollection(collection.id).first()
                    withStats.add(CollectionWithStats(collection, wordCount, masteredCount))
                }
                _uiState.value = CollectionsUiState(
                    collections = withStats,
                    isLoading = false
                )
            }
        }
    }

    fun loadCollectionDetail(collectionId: Long) {
        viewModelScope.launch {
            val collection = collectionRepository.getCollectionById(collectionId)
            wordRepository.getWordsByCollection(collectionId).collect { words ->
                _detailState.value = CollectionDetailState(
                    collection = collection,
                    words = words,
                    isLoading = false
                )
            }
        }
    }

    fun createCollection(title: String, description: String, emoji: String, language: String) {
        viewModelScope.launch {
            collectionRepository.insertCollection(
                CollectionEntity(
                    title = title,
                    description = description,
                    emoji = emoji,
                    language = language
                )
            )
        }
    }

    fun deleteCollection(collection: CollectionEntity) {
        viewModelScope.launch {
            collectionRepository.deleteCollection(collection)
        }
    }

    fun addWord(collectionId: Long, word: String, translation: String, transcription: String, example: String) {
        viewModelScope.launch {
            wordRepository.insertWord(
                WordEntity(
                    word = word,
                    translation = translation,
                    transcription = transcription,
                    example = example,
                    collectionId = collectionId
                )
            )
        }
    }

    fun updateWord(wordEntity: WordEntity) {
        viewModelScope.launch {
            wordRepository.updateWord(wordEntity)
        }
    }

    fun deleteWord(word: WordEntity) {
        viewModelScope.launch {
            wordRepository.deleteWord(word)
        }
    }

    fun loadWordForEdit(wordId: Long) {
        viewModelScope.launch {
            val word = wordRepository.getWordById(wordId)
            if (word != null) {
                _wordFormState.value = word
            }
        }
    }

    fun resetWordForm(collectionId: Long) {
        _wordFormState.value = WordEntity(word = "", translation = "", collectionId = collectionId)
    }
}
