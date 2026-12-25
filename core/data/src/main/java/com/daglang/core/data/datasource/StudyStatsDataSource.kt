package com.daglang.core.data.datasource

import com.daglang.core.model.progress.StudyStats

interface StudyStatsDataSource {
    suspend fun getStats(): StudyStats

    suspend fun save(stats: StudyStats)
}
