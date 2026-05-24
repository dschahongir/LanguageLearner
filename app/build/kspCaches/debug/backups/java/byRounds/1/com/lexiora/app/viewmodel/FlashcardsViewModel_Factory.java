package com.lexiora.app.viewmodel;

import com.lexiora.app.domain.repository.CollectionRepository;
import com.lexiora.app.domain.repository.StudySessionRepository;
import com.lexiora.app.domain.repository.WordRepository;
import com.lexiora.app.domain.usecase.SpacedRepetitionUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class FlashcardsViewModel_Factory implements Factory<FlashcardsViewModel> {
  private final Provider<WordRepository> wordRepositoryProvider;

  private final Provider<CollectionRepository> collectionRepositoryProvider;

  private final Provider<StudySessionRepository> sessionRepositoryProvider;

  private final Provider<SpacedRepetitionUseCase> spacedRepetitionProvider;

  public FlashcardsViewModel_Factory(Provider<WordRepository> wordRepositoryProvider,
      Provider<CollectionRepository> collectionRepositoryProvider,
      Provider<StudySessionRepository> sessionRepositoryProvider,
      Provider<SpacedRepetitionUseCase> spacedRepetitionProvider) {
    this.wordRepositoryProvider = wordRepositoryProvider;
    this.collectionRepositoryProvider = collectionRepositoryProvider;
    this.sessionRepositoryProvider = sessionRepositoryProvider;
    this.spacedRepetitionProvider = spacedRepetitionProvider;
  }

  @Override
  public FlashcardsViewModel get() {
    return newInstance(wordRepositoryProvider.get(), collectionRepositoryProvider.get(), sessionRepositoryProvider.get(), spacedRepetitionProvider.get());
  }

  public static FlashcardsViewModel_Factory create(Provider<WordRepository> wordRepositoryProvider,
      Provider<CollectionRepository> collectionRepositoryProvider,
      Provider<StudySessionRepository> sessionRepositoryProvider,
      Provider<SpacedRepetitionUseCase> spacedRepetitionProvider) {
    return new FlashcardsViewModel_Factory(wordRepositoryProvider, collectionRepositoryProvider, sessionRepositoryProvider, spacedRepetitionProvider);
  }

  public static FlashcardsViewModel newInstance(WordRepository wordRepository,
      CollectionRepository collectionRepository, StudySessionRepository sessionRepository,
      SpacedRepetitionUseCase spacedRepetition) {
    return new FlashcardsViewModel(wordRepository, collectionRepository, sessionRepository, spacedRepetition);
  }
}
