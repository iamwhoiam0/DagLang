package com.daglang.core.data.android.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "courses",
    foreignKeys = [
        ForeignKey(
            entity = LanguageEntity::class,
            parentColumns = ["id"],
            childColumns = ["languageId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("languageId")],
)
data class CourseEntity(
    @PrimaryKey
    val id: Long,
    val languageId: Long,
    val name: String,
    val description: String,
    val displayOrder: Int,
)
