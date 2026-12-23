    package com.daglang.core.data.android.entity

    import androidx.room.Entity
    import androidx.room.PrimaryKey

    @Entity(tableName = "learning_items")
    data class LearningItemEntity(
        @PrimaryKey
        val id: Long,
        val lessonId: Long,
        val type: String,
        val sourceText: String,
        val translation: String,
        val grammarExplanation: String?,
        val grammarNotes: String?,
        val contentSourceName: String,
        val contentSourceReference: String?,
        val status: String,
    )
