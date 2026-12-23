package com.daglang.core.data.android.dao

import androidx.room.Dao
import androidx.room.Query
import com.daglang.core.data.android.entity.CourseEntity
import com.daglang.core.data.android.entity.LanguageEntity
import com.daglang.core.data.android.entity.LearningUnitEntity
import com.daglang.core.data.android.entity.LessonEntity

@Dao
interface CourseContentDao {
    @Query("SELECT * FROM languages ORDER BY name")
    suspend fun getLanguages(): List<LanguageEntity>

    @Query("SELECT * FROM courses WHERE languageId = :languageId ORDER BY displayOrder")
    suspend fun getCoursesByLanguageId(languageId: Long): List<CourseEntity>

    @Query("SELECT * FROM courses WHERE id = :courseId")
    suspend fun getCourseById(courseId: Long): CourseEntity?

    @Query("SELECT * FROM units WHERE courseId = :courseId ORDER BY displayOrder")
    suspend fun getUnitsByCourseId(courseId: Long): List<LearningUnitEntity>

    @Query("SELECT * FROM lessons WHERE unitId = :unitId ORDER BY displayOrder")
    suspend fun getLessonsByUnitId(unitId: Long): List<LessonEntity>
}
