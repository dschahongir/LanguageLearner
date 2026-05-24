package com.lexiora.app.data.repository

import com.lexiora.app.data.local.dao.WordDao
import com.lexiora.app.data.local.entity.WordEntity
import com.lexiora.app.domain.repository.WordRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WordRepositoryImpl @Inject constructor(
    private val wordDao: WordDao
) : WordRepository {

    override fun getAllWords(): Flow<List<WordEntity>> = wordDao.getAllWords()

    override fun getWordsByCollection(collectionId: Long): Flow<List<WordEntity>> =
        wordDao.getWordsByCollection(collectionId)

    override fun getWordsForReview(): Flow<List<WordEntity>> =
        wordDao.getWordsForReview(System.currentTimeMillis())

    override suspend fun getWordsForReviewLimit(limit: Int): List<WordEntity> =
        wordDao.getWordsForReviewLimit(System.currentTimeMillis(), limit)

    override suspend fun getWordById(id: Long): WordEntity? = wordDao.getWordById(id)

    override fun getTotalWordCount(): Flow<Int> = wordDao.getTotalWordCount()

    override fun getLearnedWordCount(): Flow<Int> = wordDao.getLearnedWordCount()

    override fun getMasteredWordCount(): Flow<Int> = wordDao.getMasteredWordCount()

    override fun searchWords(query: String): Flow<List<WordEntity>> = wordDao.searchWords(query)

    override fun getWordCountByCollection(collectionId: Long): Flow<Int> =
        wordDao.getWordCountByCollection(collectionId)

    override fun getMasteredCountByCollection(collectionId: Long): Flow<Int> =
        wordDao.getMasteredCountByCollection(collectionId)

    override suspend fun getRandomWords(limit: Int): List<WordEntity> =
        wordDao.getRandomWords(limit)

    override suspend fun getRandomWordsExcluding(excludeId: Long, limit: Int): List<WordEntity> =
        wordDao.getRandomWordsExcluding(excludeId, limit)

    override suspend fun insertWord(word: WordEntity): Long = wordDao.insertWord(word)

    override suspend fun insertWords(words: List<WordEntity>) = wordDao.insertWords(words)

    override suspend fun updateWord(word: WordEntity) = wordDao.updateWord(word)

    override suspend fun deleteWord(word: WordEntity) = wordDao.deleteWord(word)

    override suspend fun deleteAllWords() = wordDao.deleteAllWords()
}
