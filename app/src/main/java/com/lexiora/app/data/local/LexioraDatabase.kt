package com.lexiora.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.lexiora.app.data.local.dao.CollectionDao
import com.lexiora.app.data.local.dao.StudySessionDao
import com.lexiora.app.data.local.dao.WordDao
import com.lexiora.app.data.local.entity.CollectionEntity
import com.lexiora.app.data.local.entity.StudySessionEntity
import com.lexiora.app.data.local.entity.WordEntity

@Database(
    entities = [
        WordEntity::class,
        CollectionEntity::class,
        StudySessionEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class LexioraDatabase : RoomDatabase() {
    abstract fun wordDao(): WordDao
    abstract fun collectionDao(): CollectionDao
    abstract fun studySessionDao(): StudySessionDao
}
