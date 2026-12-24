package com.daglang.core.data.android.di

import com.daglang.core.data.repository.CourseContentRepositoryImpl
import com.daglang.core.data.repository.LearningItemRepositoryImpl
import com.daglang.core.data.repository.LessonProgressRepositoryImpl
import com.daglang.core.domain.repository.CourseContentRepository
import com.daglang.core.domain.repository.LearningItemRepository
import com.daglang.core.domain.repository.LessonProgressRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindLearningItemRepository(repository: LearningItemRepositoryImpl): LearningItemRepository

    @Binds
    @Singleton
    abstract fun bindCourseContentRepository(repository: CourseContentRepositoryImpl): CourseContentRepository

    @Binds
    @Singleton
    abstract fun bindLessonProgressRepository(repository: LessonProgressRepositoryImpl): LessonProgressRepository
}
