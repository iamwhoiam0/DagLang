package com.daglang.core.data.android.di

import com.daglang.core.data.android.datasource.PreferencesStudyStatsDataSource
import com.daglang.core.data.datasource.StudyStatsDataSource
import com.daglang.core.data.repository.StudyStatsRepositoryImpl
import com.daglang.core.domain.repository.StudyStatsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class StudyStatsModule {
    @Binds
    @Singleton
    abstract fun bindDataSource(dataSource: PreferencesStudyStatsDataSource): StudyStatsDataSource

    @Binds
    @Singleton
    abstract fun bindRepository(repository: StudyStatsRepositoryImpl): StudyStatsRepository
}
