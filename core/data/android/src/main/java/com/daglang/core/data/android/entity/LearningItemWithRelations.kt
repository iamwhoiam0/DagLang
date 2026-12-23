package com.daglang.core.data.android.entity

import androidx.room.Embedded
import androidx.room.Relation

data class LearningItemWithRelations(
    @Embedded
    val learningItem: LearningItemEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "learningItemId",
    )
    val examples: List<ExampleEntity>,
    @Relation(
        parentColumn = "id",
        entityColumn = "learningItemId",
    )
    val audioVariants: List<AudioVariantEntity>,
)
