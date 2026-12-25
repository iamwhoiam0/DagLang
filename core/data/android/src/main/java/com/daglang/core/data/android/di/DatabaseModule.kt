package com.daglang.core.data.android.di

import android.content.Context
import androidx.room.Room
import com.daglang.core.data.android.dao.CourseContentDao
import com.daglang.core.data.android.dao.LearningItemDao
import com.daglang.core.data.android.dao.LessonProgressDao
import com.daglang.core.data.android.dao.ReviewDao
import com.daglang.core.data.android.database.ContentSyncCallback
import com.daglang.core.data.android.database.DagLangDatabase
import com.daglang.core.data.android.datasource.RoomCourseContentDataSource
import com.daglang.core.data.android.datasource.RoomLearningItemDataSource
import com.daglang.core.data.android.datasource.RoomLessonProgressDataSource
import com.daglang.core.data.android.datasource.RoomReviewDataSource
import com.daglang.core.data.datasource.CourseContentDataSource
import com.daglang.core.data.datasource.LearningItemDataSource
import com.daglang.core.data.datasource.LessonProgressDataSource
import com.daglang.core.data.datasource.ReviewDataSource
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Модуль внедрения зависимостей для локальной базы данных.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class DatabaseModule {
    @Binds
    @Singleton
    abstract fun bindLearningItemDataSource(dataSource: RoomLearningItemDataSource): LearningItemDataSource

    @Binds
    @Singleton
    abstract fun bindCourseContentDataSource(dataSource: RoomCourseContentDataSource): CourseContentDataSource

    @Binds
    @Singleton
    abstract fun bindLessonProgressDataSource(dataSource: RoomLessonProgressDataSource): LessonProgressDataSource

    @Binds
    @Singleton
    abstract fun bindReviewDataSource(dataSource: RoomReviewDataSource): ReviewDataSource

    companion object {
        @Provides
        @Singleton
        fun provideDatabase(
            @ApplicationContext context: Context,
        ): DagLangDatabase =
            Room
                .databaseBuilder(
                    context,
                    DagLangDatabase::class.java,
                    "daglang_database",
                ).addCallback(ContentSyncCallback(context))
                .build()

        @Provides
        fun provideLearningItemDao(database: DagLangDatabase): LearningItemDao = database.learningItemDao()

        @Provides
        fun provideCourseContentDao(database: DagLangDatabase): CourseContentDao = database.courseContentDao()

        @Provides
        fun provideLessonProgressDao(database: DagLangDatabase): LessonProgressDao = database.lessonProgressDao()

        @Provides
        fun provideReviewDao(database: DagLangDatabase): ReviewDao = database.reviewDao()
    }
}
