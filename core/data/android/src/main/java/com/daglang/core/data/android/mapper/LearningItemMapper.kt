package com.daglang.core.data.android.mapper

import com.daglang.core.data.android.entity.LearningItemWithRelations
import com.daglang.core.model.learningitem.AudioSpeed
import com.daglang.core.model.learningitem.AudioVariant
import com.daglang.core.model.learningitem.ContentSource
import com.daglang.core.model.learningitem.ContentStatus
import com.daglang.core.model.learningitem.Example
import com.daglang.core.model.learningitem.GrammarInfo
import com.daglang.core.model.learningitem.ItemType
import com.daglang.core.model.learningitem.LearningItem

/**
 * Преобразует учебный элемент из модели Room в доменную модель.
 *
 * @return доменная модель учебного элемента.
 */
fun LearningItemWithRelations.toDomain(): LearningItem {
    val entity = learningItem

    return LearningItem(
        id = entity.id,
        lessonId = entity.lessonId,
        type = ItemType.valueOf(entity.type),
        sourceText = entity.sourceText,
        translation = entity.translation,
        examples =
            examples.map { example ->
                Example(
                    sourceText = example.sourceText,
                    translation = example.translation,
                )
            },
        grammarInfo =
            entity.grammarExplanation?.let { explanation ->
                GrammarInfo(
                    explanation = explanation,
                    notes = entity.grammarNotes,
                )
            },
        audioVariants =
            audioVariants.map { audio ->
                AudioVariant(
                    id = audio.id,
                    speakerId = audio.speakerId,
                    speed = AudioSpeed.valueOf(audio.speed),
                    dialectCode = audio.dialectCode,
                    filePath = audio.filePath,
                )
            },
        contentSource =
            ContentSource(
                name = entity.contentSourceName,
                reference = entity.contentSourceReference,
            ),
        status = ContentStatus.valueOf(entity.status),
        reviewRecords = emptyList(),
    )
}
