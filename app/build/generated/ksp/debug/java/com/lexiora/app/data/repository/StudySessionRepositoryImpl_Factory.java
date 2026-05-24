package com.lexiora.app.data.repository;

import com.lexiora.app.data.local.dao.StudySessionDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class StudySessionRepositoryImpl_Factory implements Factory<StudySessionRepositoryImpl> {
  private final Provider<StudySessionDao> studySessionDaoProvider;

  public StudySessionRepositoryImpl_Factory(Provider<StudySessionDao> studySessionDaoProvider) {
    this.studySessionDaoProvider = studySessionDaoProvider;
  }

  @Override
  public StudySessionRepositoryImpl get() {
    return newInstance(studySessionDaoProvider.get());
  }

  public static StudySessionRepositoryImpl_Factory create(
      Provider<StudySessionDao> studySessionDaoProvider) {
    return new StudySessionRepositoryImpl_Factory(studySessionDaoProvider);
  }

  public static StudySessionRepositoryImpl newInstance(StudySessionDao studySessionDao) {
    return new StudySessionRepositoryImpl(studySessionDao);
  }
}
