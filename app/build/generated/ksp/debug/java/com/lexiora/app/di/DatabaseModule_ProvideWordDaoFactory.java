package com.lexiora.app.di;

import com.lexiora.app.data.local.LexioraDatabase;
import com.lexiora.app.data.local.dao.WordDao;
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
public final class DatabaseModule_ProvideWordDaoFactory implements Factory<WordDao> {
  private final Provider<LexioraDatabase> databaseProvider;

  public DatabaseModule_ProvideWordDaoFactory(Provider<LexioraDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public WordDao get() {
    return provideWordDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideWordDaoFactory create(
      Provider<LexioraDatabase> databaseProvider) {
    return new DatabaseModule_ProvideWordDaoFactory(databaseProvider);
  }

  public static WordDao provideWordDao(LexioraDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideWordDao(database));
  }
}
