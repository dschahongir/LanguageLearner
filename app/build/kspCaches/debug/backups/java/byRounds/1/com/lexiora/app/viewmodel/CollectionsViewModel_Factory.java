package com.lexiora.app.viewmodel;

import com.lexiora.app.domain.repository.CollectionRepository;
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
public final class CollectionsViewModel_Factory implements Factory<CollectionsViewModel> {
  private final Provider<CollectionRepository> collectionRepositoryProvider;

  private final Provider<WordRepository> wordRepositoryProvider;

  public CollectionsViewModel_Factory(Provider<CollectionRepository> collectionRepositoryProvider,
      Provider<WordRepository> wordRepositoryProvider) {
    this.collectionRepositoryProvider = collectionRepositoryProvider;
    this.wordRepositoryProvider = wordRepositoryProvider;
  }

  @Override
  public CollectionsViewModel get() {
    return newInstance(collectionRepositoryProvider.get(), wordRepositoryProvider.get());
  }

  public static CollectionsViewModel_Factory create(
      Provider<CollectionRepository> collectionRepositoryProvider,
      Provider<WordRepository> wordRepositoryProvider) {
    return new CollectionsViewModel_Factory(collectionRepositoryProvider, wordRepositoryProvider);
  }

  public static CollectionsViewModel newInstance(CollectionRepository collectionRepository,
      WordRepository wordRepository) {
    return new CollectionsViewModel(collectionRepository, wordRepository);
  }
}
