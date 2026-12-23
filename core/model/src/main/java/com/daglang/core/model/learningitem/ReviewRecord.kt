package com.daglang.core.model.learningitem

import kotlin.time.Instant

enum class ReviewerRole {
    LINGUIST,
    NATIVE_SPEAKER,
}

enum class ReviewDecision {
    ACCEPTED,
    CHANGES_REQUESTED,
}

data class ReviewRecord(
    val reviewerId: String,
    val role: ReviewerRole,
    val decision: ReviewDecision,
    val reviewedAt: Instant,
    val comment: String?,
)
