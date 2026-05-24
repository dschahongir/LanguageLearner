package com.lexiora.app.di;

import com.lexiora.app.data.local.LexioraDatabase;
import com.lexiora.app.data.local.dao.CollectionDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideCollectionDaoFactory implements Factory<CollectionDao> {
  private final Provider<LexioraDatabase> databaseProvider;

  public DatabaseModule_ProvideCollectionDaoFactory(Provider<LexioraDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public CollectionDao get() {
    return provideCollectionDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideCollectionDaoFactory create(
      Provider<LexioraDatabase> databaseProvider) {
    return new DatabaseModule_ProvideCollectionDaoFactory(databaseProvider);
  }

  public static CollectionDao provideCollectionDao(LexioraDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideCollectionDao(database));
  }
}
