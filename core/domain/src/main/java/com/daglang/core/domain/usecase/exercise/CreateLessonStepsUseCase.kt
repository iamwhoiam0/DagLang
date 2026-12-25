package com.daglang.core.domain.usecase.exercise

import com.daglang.core.model.exercise.LessonStep
import com.daglang.core.model.exercise.NewWord
import com.daglang.core.model.exercise.SentenceTask
import com.daglang.core.model.learningitem.LearningItem
import javax.inject.Inject
import kotlin.random.Random

/**
 * Составляет урок: сначала знакомство со всеми словами, затем выбор перевода и в конце сборка предложений.
 */
class CreateLessonStepsUseCase
    @Inject
    constructor(
        private val createChoiceQuestions: CreateChoiceQuestionsUseCase,
    ) {
        operator fun invoke(
            items: List<LearningItem>,
            random: Random = Random.Default,
            pool: List<LearningItem> = items,
            withNewWords: Boolean = true,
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

            val questions = createChoiceQuestions(items, random, pool).shuffled(random)
            val sentences = items.mapNotNull { createSentenceTask(it, random) }.shuffled(random)

            return if (withNewWords) newWords + questions + sentences else questions + sentences
        }

        private fun createSentenceTask(
            item: LearningItem,
            random: Random,
        ): SentenceTask? {
            val example = item.examples.firstOrNull()
            val answer =
                example
                    ?.sourceText
                    .orEmpty()
                    .split(' ')
                    .map { it.trim('.', ',', '!', '?', ';', ':') }
                    .filter { it.isNotEmpty() }

            // Из одного слова предложение не соберёшь.
            if (example == null || answer.size < 2) return null

            val shuffled = answer.shuffled(random)
            // Банк слов не должен сразу показывать готовый ответ.
            val words = if (shuffled == answer) answer.drop(1) + answer.first() else shuffled

            return SentenceTask(
                itemId = item.id,
                prompt = example.translation,
                words = words,
                answer = answer,
            )
        }
    }
