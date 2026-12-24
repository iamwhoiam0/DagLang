package com.daglang.core.domain.usecase.exercise

import com.daglang.core.model.exercise.LessonStep
import com.daglang.core.model.exercise.NewWord
import com.daglang.core.model.learningitem.LearningItem
import javax.inject.Inject
import kotlin.random.Random

/**
 * Составляет урок: сначала знакомство со всеми словами, затем задания в случайном порядке.
 */
class CreateLessonStepsUseCase
    @Inject
    constructor(
        private val createChoiceQuestions: CreateChoiceQuestionsUseCase,
    ) {
        operator fun invoke(
            items: List<LearningItem>,
            random: Random = Random.Default,
        ): List<LessonStep> {
            val newWords =
                items.map { item ->
                    NewWord(
                        itemId = item.id,
                        word = item.sourceText,
                        translation = item.translation,
                        example = item.examples.firstOrNull(),
                    )
                }

            return newWords + createChoiceQuestions(items, random).shuffled(random)
        }
    }
