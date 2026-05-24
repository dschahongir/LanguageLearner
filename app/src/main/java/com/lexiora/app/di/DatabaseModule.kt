package com.lexiora.app.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.lexiora.app.data.local.LexioraDatabase
import com.lexiora.app.data.local.dao.CollectionDao
import com.lexiora.app.data.local.dao.StudySessionDao
import com.lexiora.app.data.local.dao.WordDao
import com.lexiora.app.util.DemoData
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import javax.inject.Provider
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context,
        wordDaoProvider: Provider<WordDao>,
        collectionDaoProvider: Provider<CollectionDao>
    ): LexioraDatabase {
        return Room.databaseBuilder(
            context,
            LexioraDatabase::class.java,
            "lexiora_database"
        )
            .addCallback(object : RoomDatabase.Callback() {
                override fun onCreate(db: SupportSQLiteDatabase) {
                    super.onCreate(db)
                    CoroutineScope(SupervisorJob() + Dispatchers.IO).launch {
                        val collectionDao = collectionDaoProvider.get()
                        val wordDao = wordDaoProvider.get()
                        DemoData.collections.forEach { collection ->
                            val collectionId = collectionDao.insertCollection(collection)
                            val words = DemoData.getWordsForCollection(collectionId, collection.title)
                            wordDao.insertWords(words)
                        }
                    }
                }
            })
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    fun provideWordDao(database: LexioraDatabase): WordDao = database.wordDao()

    @Provides
    fun provideCollectionDao(database: LexioraDatabase): CollectionDao = database.collectionDao()

    @Provides
    fun provideStudySessionDao(database: LexioraDatabase): StudySessionDao = database.studySessionDao()
}
