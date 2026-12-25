package com.daglang.core.data.android.datasource

import android.content.Context
import com.daglang.core.data.datasource.StudyStatsDataSource
import com.daglang.core.model.progress.StudyStats
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

private const val PREFERENCES_NAME = "study_stats"
private const val KEY_XP = "total_xp"
private const val KEY_DAYS = "total_days"
private const val KEY_STREAK = "streak_days"
private const val KEY_LAST_DAY = "last_study_day"
private const val KEY_FREEZE_MONTH = "freeze_month"
private const val KEY_FREEZES_USED = "freezes_used"
private const val NO_DAY = -1L

/** Несколько чисел не требуют таблицы, поэтому хранятся в SharedPreferences. */
class PreferencesStudyStatsDataSource
    @Inject
    constructor(
        @ApplicationContext private val context: Context,
    ) : StudyStatsDataSource {
        private val preferences by lazy { context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE) }

        override suspend fun getStats(): StudyStats =
            withContext(Dispatchers.IO) {
                StudyStats(
                    totalXp = preferences.getInt(KEY_XP, 0),
                    totalDays = preferences.getInt(KEY_DAYS, 0),
                    streakDays = preferences.getInt(KEY_STREAK, 0),
                    lastStudyDay = preferences.getLong(KEY_LAST_DAY, NO_DAY).takeIf { it != NO_DAY },
                    freezeMonth = preferences.getInt(KEY_FREEZE_MONTH, 0),
                    freezesUsed = preferences.getInt(KEY_FREEZES_USED, 0),
                )
            }

        override suspend fun save(stats: StudyStats) {
            withContext(Dispatchers.IO) {
                preferences
                    .edit()
                    .putInt(KEY_XP, stats.totalXp)
                    .putInt(KEY_DAYS, stats.totalDays)
                    .putInt(KEY_STREAK, stats.streakDays)
                    .putLong(KEY_LAST_DAY, stats.lastStudyDay ?: NO_DAY)
                    .putInt(KEY_FREEZE_MONTH, stats.freezeMonth)
                    .putInt(KEY_FREEZES_USED, stats.freezesUsed)
                    .apply()
            }
        }
    }
