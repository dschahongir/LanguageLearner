package com.lexiora.app.data.local.dao

import androidx.room.*
import com.lexiora.app.data.local.entity.WordEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WordDao {

    @Query("SELECT * FROM words ORDER BY createdAt DESC")
    fun getAllWords(): Flow<List<WordEntity>>

    @Query("SELECT * FROM words WHERE collectionId = :collectionId ORDER BY createdAt DESC")
    fun getWordsByCollection(collectionId: Long): Flow<List<WordEntity>>

    @Query("SELECT * FROM words WHERE nextReviewDate <= :now ORDER BY nextReviewDate ASC")
    fun getWordsForReview(now: Long): Flow<List<WordEntity>>

    @Query("SELECT * FROM words WHERE nextReviewDate <= :now ORDER BY nextReviewDate ASC LIMIT :limit")
    suspend fun getWordsForReviewLimit(now: Long, limit: Int): List<WordEntity>

    @Query("SELECT * FROM words WHERE id = :id")
    suspend fun getWordById(id: Long): WordEntity?

    @Query("SELECT COUNT(*) FROM words")
    fun getTotalWordCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM words WHERE repetitions > 0")
    fun getLearnedWordCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM words WHERE repetitions >= 3")
    fun getMasteredWordCount(): Flow<Int>

    @Query("SELECT * FROM words WHERE word LIKE '%' || :query || '%' OR translation LIKE '%' || :query || '%'")
    fun searchWords(query: String): Flow<List<WordEntity>>

    @Query("SELECT COUNT(*) FROM words WHERE collectionId = :collectionId")
    fun getWordCountByCollection(collectionId: Long): Flow<Int>

    @Query("SELECT COUNT(*) FROM words WHERE collectionId = :collectionId AND repetitions >= 3")
    fun getMasteredCountByCollection(collectionId: Long): Flow<Int>

    @Query("SELECT * FROM words ORDER BY RANDOM() LIMIT :limit")
    suspend fun getRandomWords(limit: Int): List<WordEntity>

    @Query("SELECT * FROM words WHERE id != :excludeId ORDER BY RANDOM() LIMIT :limit")
    suspend fun getRandomWordsExcluding(excludeId: Long, limit: Int): List<WordEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWord(word: WordEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWords(words: List<WordEntity>)

    @Update
    suspend fun updateWord(word: WordEntity)

    @Delete
    suspend fun deleteWord(word: WordEntity)

    @Query("DELETE FROM words WHERE collectionId = :collectionId")
    suspend fun deleteWordsByCollection(collectionId: Long)

    @Query("DELETE FROM words")
    suspend fun deleteAllWords()
}
