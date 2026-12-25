package com.daglang.core.data.android.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

/** Слово, которое нужно повторить. Часть прогресса пользователя. */
@Entity(
    tableName = "review_items",
    foreignKeys = [
        ForeignKey(
            entity = LearningItemEntity::class,
            parentColumns = ["id"],
            childColumns = ["itemId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
)
data class ReviewItemEntity(
    @PrimaryKey
    val itemId: Long,
)
