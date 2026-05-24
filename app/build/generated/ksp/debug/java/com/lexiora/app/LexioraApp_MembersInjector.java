package com.lexiora.app;

import androidx.hilt.work.HiltWorkerFactory;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class LexioraApp_MembersInjector implements MembersInjector<LexioraApp> {
  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  public LexioraApp_MembersInjector(Provider<HiltWorkerFactory> workerFactoryProvider) {
    this.workerFactoryProvider = workerFactoryProvider;
  }

  public static MembersInjector<LexioraApp> create(
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    return new LexioraApp_MembersInjector(workerFactoryProvider);
  }

  @Override
  public void injectMembers(LexioraApp instance) {
    injectWorkerFactory(instance, workerFactoryProvider.get());
  }

  @InjectedFieldSignature("com.lexiora.app.LexioraApp.workerFactory")
  public static void injectWorkerFactory(LexioraApp instance, HiltWorkerFactory workerFactory) {
    instance.workerFactory = workerFactory;
  }
}
