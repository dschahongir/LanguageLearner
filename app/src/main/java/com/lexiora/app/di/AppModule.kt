package com.lexiora.app.di

import com.lexiora.app.data.repository.CollectionRepositoryImpl
import com.lexiora.app.data.repository.StudySessionRepositoryImpl
import com.lexiora.app.data.repository.WordRepositoryImpl
import com.lexiora.app.domain.repository.CollectionRepository
import com.lexiora.app.domain.repository.StudySessionRepository
import com.lexiora.app.domain.repository.WordRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindWordRepository(impl: WordRepositoryImpl): WordRepository

    @Binds
    @Singleton
    abstract fun bindCollectionRepository(impl: CollectionRepositoryImpl): CollectionRepository

    @Binds
    @Singleton
    abstract fun bindStudySessionRepository(impl: StudySessionRepositoryImpl): StudySessionRepository
}
