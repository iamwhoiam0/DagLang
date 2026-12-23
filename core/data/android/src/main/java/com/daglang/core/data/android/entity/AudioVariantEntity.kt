package com.daglang.core.data.android.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "audio_variants",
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
data class AudioVariantEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val learningItemId: Long,
    val speakerId: String,
    val speed: String,
    val dialectCode: String?,
    val filePath: String,
)
