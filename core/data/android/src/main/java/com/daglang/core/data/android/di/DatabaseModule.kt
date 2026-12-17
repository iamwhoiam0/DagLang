package com.daglang.core.data.android.di

import android.content.Context
import androidx.room.Room
import com.daglang.core.data.android.dao.LearningItemDao
import com.daglang.core.data.android.database.DagLangDatabase
import com.daglang.core.data.android.datasource.RoomLearningItemDataSource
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
    abstract fun bindLearningItemDataSource(
        dataSource: RoomLearningItemDataSource
    ): LearningItemDataSource

    companion object {

        @Provides
        @Singleton
        fun provideDatabase(
            @ApplicationContext context: Context
        ): DagLangDatabase {
            return Room.databaseBuilder(
                context,
                DagLangDatabase::class.java,
                "daglang_database"
            ).build()
        }

        @Provides
        fun provideLearningItemDao(
            database: DagLangDatabase
        ): LearningItemDao {
            return database.learningItemDao()
        }
    }
}