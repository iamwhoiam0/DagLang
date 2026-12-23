package com.daglang.core.model.learningitem

enum class AudioSpeed {
    SLOW,
    NORMAL,
}

data class AudioVariant(
    val id: Long,
    val speakerId: String,
    val speed: AudioSpeed,
    val dialectCode: String?,
    val filePath: String,
)
