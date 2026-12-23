package com.daglang.core.data.android.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "languages")
data class LanguageEntity(
    @PrimaryKey
    val id: Long,
    val name: String,
    val code: String,
    val writingInfo: String,
)
