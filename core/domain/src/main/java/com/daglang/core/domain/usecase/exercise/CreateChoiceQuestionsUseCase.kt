package com.daglang.core.domain.usecase.exercise

import com.daglang.core.model.exercise.ChoiceQuestion
import com.daglang.core.model.learningitem.LearningItem
import javax.inject.Inject
import kotlin.random.Random

/**
 * Создаёт вопросы «выбери перевод». Неверные варианты берутся из переводов того же урока.
 */
class CreateChoiceQuestionsUseCase
    @Inject
    constructor() {
        operator fun invoke(
            items: List<LearningItem>,
            random: Random = Random.Default,
            pool: List<LearningItem> = items,
        ): List<ChoiceQuestion> {
            val translations = pool.map { it.translation }.distinct()

            // Если в уроке только один перевод, выбирать не из чего.
            if (translations.size < 2) return emptyList()

            return items.map { item ->
                val wrongAnswers =
                    (translations - item.translation)
                        .shuffled(random)
                        .take(WRONG_ANSWERS_COUNT)

                ChoiceQuestion(
                    itemId = item.id,
                    prompt = item.sourceText,
                    options = (wrongAnswers + item.translation).shuffled(random),
                    correctAnswer = item.translation,
                )
            }
        }

        private companion object {
            const val WRONG_ANSWERS_COUNT = 2
        }
    }
