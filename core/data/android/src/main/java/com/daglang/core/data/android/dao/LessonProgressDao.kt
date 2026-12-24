package com.daglang.core.data.android.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.daglang.core.data.android.entity.LessonProgressEntity

@Dao
interface LessonProgressDao {
    @Query("SELECT lessonId FROM lesson_progress")
    suspend fun getCompletedLessonIds(): List<Long>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(progress: LessonProgressEntity)
}
