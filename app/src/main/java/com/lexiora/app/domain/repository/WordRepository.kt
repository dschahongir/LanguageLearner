package com.lexiora.app.domain.repository

import com.lexiora.app.data.local.entity.WordEntity
import kotlinx.coroutines.flow.Flow

interface WordRepository {
    fun getAllWords(): Flow<List<WordEntity>>
    fun getWordsByCollection(collectionId: Long): Flow<List<WordEntity>>
    fun getWordsForReview(): Flow<List<WordEntity>>
    suspend fun getWordsForReviewLimit(limit: Int = 20): List<WordEntity>
    suspend fun getWordById(id: Long): WordEntity?
    fun getTotalWordCount(): Flow<Int>
    fun getLearnedWordCount(): Flow<Int>
    fun getMasteredWordCount(): Flow<Int>
    fun searchWords(query: String): Flow<List<WordEntity>>
    fun getWordCountByCollection(collectionId: Long): Flow<Int>
    fun getMasteredCountByCollection(collectionId: Long): Flow<Int>
    suspend fun getRandomWords(limit: Int): List<WordEntity>
    suspend fun getRandomWordsExcluding(excludeId: Long, limit: Int): List<WordEntity>
    suspend fun insertWord(word: WordEntity): Long
    suspend fun insertWords(words: List<WordEntity>)
    suspend fun updateWord(word: WordEntity)
    suspend fun deleteWord(word: WordEntity)
    suspend fun deleteAllWords()
}
