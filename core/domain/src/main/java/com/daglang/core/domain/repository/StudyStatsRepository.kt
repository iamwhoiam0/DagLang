package com.daglang.core.domain.repository

import com.daglang.core.model.progress.StudyStats

interface StudyStatsRepository {
    suspend fun getStats(): StudyStats

    suspend fun save(stats: StudyStats)
}
