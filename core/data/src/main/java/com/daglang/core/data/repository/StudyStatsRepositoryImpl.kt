package com.daglang.core.data.repository

import com.daglang.core.data.datasource.StudyStatsDataSource
import com.daglang.core.domain.repository.StudyStatsRepository
import com.daglang.core.model.progress.StudyStats
import javax.inject.Inject

class StudyStatsRepositoryImpl
    @Inject
    constructor(
        private val dataSource: StudyStatsDataSource,
    ) : StudyStatsRepository {
        override suspend fun getStats(): StudyStats = dataSource.getStats()

        override suspend fun save(stats: StudyStats) = dataSource.save(stats)
    }
