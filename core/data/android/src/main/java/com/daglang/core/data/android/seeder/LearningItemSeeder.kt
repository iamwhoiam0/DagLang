package com.daglang.core.data.android.seeder

import com.daglang.core.data.android.dao.LearningItemDao
import com.daglang.core.data.android.entity.ExampleEntity
import com.daglang.core.data.android.entity.LearningItemEntity
import javax.inject.Inject

/**
 * Заполняет базу начальными учебными данными.
 */
class LearningItemSeeder @Inject constructor(
    private val learningItemDao: LearningItemDao,
) {

    suspend fun seedIfEmpty() {
        if (learningItemDao.getLearningItemsCount() > 0) {
            return
        }

        val learningItems = listOf(
            LearningItemEntity(
                id = 1L,
                lessonId = 1L,
                type = "WORD",
                sourceText = "apple",
                translation = "яблоко",
                grammarExplanation = null,
                grammarNotes = null,
                contentSourceName = "Test data",
                contentSourceReference = null,
                status = "PUBLISHED",
            ),
            LearningItemEntity(
                id = 2L,
                lessonId = 1L,
                type = "WORD",
                sourceText = "book",
                translation = "книга",
                grammarExplanation = null,
                grammarNotes = null,
                contentSourceName = "Test data",
                contentSourceReference = null,
                status = "PUBLISHED",
            ),
            LearningItemEntity(
                id = 3L,
                lessonId = 1L,
                type = "PHRASE",
                sourceText = "Good morning",
                translation = "Доброе утро",
                grammarExplanation = null,
                grammarNotes = null,
                contentSourceName = "Test data",
                contentSourceReference = null,
                status = "PUBLISHED",
            ),
        )

        val examples = listOf(
            ExampleEntity(
                learningItemId = 1L,
                sourceText = "I eat an apple.",
                translation = "Я ем яблоко.",
            ),
            ExampleEntity(
                learningItemId = 2L,
                sourceText = "This is my book.",
                translation = "Это моя книга.",
            ),
            ExampleEntity(
                learningItemId = 3L,
                sourceText = "Good morning, everyone!",
                translation = "Доброе утро всем!",
            ),
        )

        learningItemDao.insertLearningItems(learningItems)
        learningItemDao.insertExamples(examples)
    }
}