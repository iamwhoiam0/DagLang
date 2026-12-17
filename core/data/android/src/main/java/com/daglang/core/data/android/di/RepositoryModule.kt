package com.daglang.core.data.android.di

import com.daglang.core.data.repository.LearningItemRepositoryImpl
import com.daglang.core.domain.repository.LearningItemRepository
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
    abstract fun bindLearningItemRepository(
        repository: LearningItemRepositoryImpl
    ): LearningItemRepository
}