package com.lexiora.app.domain.usecase;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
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
public final class SpacedRepetitionUseCase_Factory implements Factory<SpacedRepetitionUseCase> {
  @Override
  public SpacedRepetitionUseCase get() {
    return newInstance();
  }

  public static SpacedRepetitionUseCase_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static SpacedRepetitionUseCase newInstance() {
    return new SpacedRepetitionUseCase();
  }

  private static final class InstanceHolder {
    private static final SpacedRepetitionUseCase_Factory INSTANCE = new SpacedRepetitionUseCase_Factory();
  }
}
