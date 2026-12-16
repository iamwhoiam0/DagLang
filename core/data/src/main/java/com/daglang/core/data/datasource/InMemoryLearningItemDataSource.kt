
package com.daglang.core.data.datasource

import com.daglang.core.model.learningitem.LearningItem

/**
 * Источник учебных элементов, хранящий данные в оперативной памяти.
 *
 * Используется временно, до подключения постоянного хранилища.
 *
 * @param initialItems начальный список учебных элементов.
 */
class InMemoryLearningItemDataSource(
    private val initialItems: List<LearningItem> = emptyList()
) : LearningItemDataSource {

    override suspend fun getLearningItemById(itemId: Long): LearningItem? {
        return initialItems.find { it.id == itemId }
    }

    override suspend fun getLearningItemsByLessonId(lessonId: Long): List<LearningItem> {
        return initialItems.filter { it.lessonId == lessonId }
    }
}
