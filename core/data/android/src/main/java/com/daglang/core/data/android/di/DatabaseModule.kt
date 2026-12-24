package com.daglang.core.data.android.di

import android.content.Context
import androidx.room.Room
import com.daglang.core.data.android.dao.CourseContentDao
import com.daglang.core.data.android.dao.LearningItemDao
import com.daglang.core.data.android.database.DagLangDatabase
import com.daglang.core.data.android.database.TestContentCallback
import com.daglang.core.data.android.datasource.RoomCourseContentDataSource
import com.daglang.core.data.android.datasource.RoomLearningItemDataSource
import com.daglang.core.data.datasource.CourseContentDataSource
import com.daglang.core.data.datasource.LearningItemDataSource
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
                ).addCallback(TestContentCallback)
                .build()

        @Provides
        fun provideLearningItemDao(database: DagLangDatabase): LearningItemDao = database.learningItemDao()

        @Provides
        fun provideCourseContentDao(database: DagLangDatabase): CourseContentDao = database.courseContentDao()
    }
}
