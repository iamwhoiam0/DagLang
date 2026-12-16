package com.daglang.core.model.learningitem

data class LearningItem(
    val id: Long,
    val lessonId: Long,

    val type: ItemType,

    val sourceText: String,
    val translation: String,

    val examples: List<Example>,

    val grammarInfo: GrammarInfo?,

    val audioVariants: List<AudioVariant>,

    val contentSource: ContentSource,

    val status: ContentStatus,
    val reviewRecords: List<ReviewRecord>
)