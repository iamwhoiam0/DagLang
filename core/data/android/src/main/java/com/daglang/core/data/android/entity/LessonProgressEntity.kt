package com.daglang.core.data.android.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

/** Прогресс пользователя. Хранится отдельно от учебного контента. */
@Entity(
    tableName = "lesson_progress",
    foreignKeys = [
        ForeignKey(
            entity = LessonEntity::class,
            parentColumns = ["id"],
            childColumns = ["lessonId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
)
data class LessonProgressEntity(
    @PrimaryKey
    val lessonId: Long,
    val completedAtEpochMillis: Long,
)
