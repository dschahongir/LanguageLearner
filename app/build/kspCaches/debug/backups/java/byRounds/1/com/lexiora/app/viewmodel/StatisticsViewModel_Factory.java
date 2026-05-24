package com.lexiora.app.viewmodel;

import com.lexiora.app.data.datastore.PreferencesManager;
import com.lexiora.app.domain.repository.StudySessionRepository;
import com.lexiora.app.domain.repository.WordRepository;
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
public final class StatisticsViewModel_Factory implements Factory<StatisticsViewModel> {
  private final Provider<WordRepository> wordRepositoryProvider;

  private final Provider<StudySessionRepository> sessionRepositoryProvider;

  private final Provider<PreferencesManager> preferencesManagerProvider;

  public StatisticsViewModel_Factory(Provider<WordRepository> wordRepositoryProvider,
      Provider<StudySessionRepository> sessionRepositoryProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    this.wordRepositoryProvider = wordRepositoryProvider;
    this.sessionRepositoryProvider = sessionRepositoryProvider;
    this.preferencesManagerProvider = preferencesManagerProvider;
  }

  @Override
  public StatisticsViewModel get() {
    return newInstance(wordRepositoryProvider.get(), sessionRepositoryProvider.get(), preferencesManagerProvider.get());
  }

  public static StatisticsViewModel_Factory create(Provider<WordRepository> wordRepositoryProvider,
      Provider<StudySessionRepository> sessionRepositoryProvider,
      Provider<PreferencesManager> preferencesManagerProvider) {
    return new StatisticsViewModel_Factory(wordRepositoryProvider, sessionRepositoryProvider, preferencesManagerProvider);
  }

  public static StatisticsViewModel newInstance(WordRepository wordRepository,
      StudySessionRepository sessionRepository, PreferencesManager preferencesManager) {
    return new StatisticsViewModel(wordRepository, sessionRepository, preferencesManager);
  }
}
