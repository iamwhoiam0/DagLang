package com.daglang.core.data.android.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "examples",
    foreignKeys = [
        ForeignKey(
            entity = LearningItemEntity::class,
            parentColumns = ["id"],
            childColumns = ["learningItemId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("learningItemId")],
)
data class ExampleEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val learningItemId: Long,
    val sourceText: String,
    val translation: String,
)
