package com.lexiora.app.viewmodel;

import android.content.Context;
import com.lexiora.app.data.datastore.PreferencesManager;
import com.lexiora.app.domain.repository.CollectionRepository;
import com.lexiora.app.domain.repository.StudySessionRepository;
import com.lexiora.app.domain.repository.WordRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
  private final Provider<PreferencesManager> preferencesManagerProvider;

  private final Provider<WordRepository> wordRepositoryProvider;

  private final Provider<CollectionRepository> collectionRepositoryProvider;

  private final Provider<StudySessionRepository> sessionRepositoryProvider;

  private final Provider<Context> contextProvider;

  public SettingsViewModel_Factory(Provider<PreferencesManager> preferencesManagerProvider,
      Provider<WordRepository> wordRepositoryProvider,
      Provider<CollectionRepository> collectionRepositoryProvider,
      Provider<StudySessionRepository> sessionRepositoryProvider,
      Provider<Context> contextProvider) {
    this.preferencesManagerProvider = preferencesManagerProvider;
    this.wordRepositoryProvider = wordRepositoryProvider;
    this.collectionRepositoryProvider = collectionRepositoryProvider;
    this.sessionRepositoryProvider = sessionRepositoryProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public SettingsViewModel get() {
    return newInstance(preferencesManagerProvider.get(), wordRepositoryProvider.get(), collectionRepositoryProvider.get(), sessionRepositoryProvider.get(), contextProvider.get());
  }

  public static SettingsViewModel_Factory create(
      Provider<PreferencesManager> preferencesManagerProvider,
      Provider<WordRepository> wordRepositoryProvider,
      Provider<CollectionRepository> collectionRepositoryProvider,
      Provider<StudySessionRepository> sessionRepositoryProvider,
      Provider<Context> contextProvider) {
    return new SettingsViewModel_Factory(preferencesManagerProvider, wordRepositoryProvider, collectionRepositoryProvider, sessionRepositoryProvider, contextProvider);
  }

  public static SettingsViewModel newInstance(PreferencesManager preferencesManager,
      WordRepository wordRepository, CollectionRepository collectionRepository,
      StudySessionRepository sessionRepository, Context context) {
    return new SettingsViewModel(preferencesManager, wordRepository, collectionRepository, sessionRepository, context);
  }
}
