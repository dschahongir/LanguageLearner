package com.lexiora.app.di;

import android.content.Context;
import com.lexiora.app.data.local.LexioraDatabase;
import com.lexiora.app.data.local.dao.CollectionDao;
import com.lexiora.app.data.local.dao.WordDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class DatabaseModule_ProvideDatabaseFactory implements Factory<LexioraDatabase> {
  private final Provider<Context> contextProvider;

  private final Provider<WordDao> wordDaoProvider;

  private final Provider<CollectionDao> collectionDaoProvider;

  public DatabaseModule_ProvideDatabaseFactory(Provider<Context> contextProvider,
      Provider<WordDao> wordDaoProvider, Provider<CollectionDao> collectionDaoProvider) {
    this.contextProvider = contextProvider;
    this.wordDaoProvider = wordDaoProvider;
    this.collectionDaoProvider = collectionDaoProvider;
  }

  @Override
  public LexioraDatabase get() {
    return provideDatabase(contextProvider.get(), wordDaoProvider, collectionDaoProvider);
  }

  public static DatabaseModule_ProvideDatabaseFactory create(Provider<Context> contextProvider,
      Provider<WordDao> wordDaoProvider, Provider<CollectionDao> collectionDaoProvider) {
    return new DatabaseModule_ProvideDatabaseFactory(contextProvider, wordDaoProvider, collectionDaoProvider);
  }

  public static LexioraDatabase provideDatabase(Context context, Provider<WordDao> wordDaoProvider,
      Provider<CollectionDao> collectionDaoProvider) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideDatabase(context, wordDaoProvider, collectionDaoProvider));
  }
}
