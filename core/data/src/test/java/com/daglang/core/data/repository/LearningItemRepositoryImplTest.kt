
package com.daglang.core.data.repository

import com.daglang.core.data.datasource.LearningItemDataSource
import com.daglang.core.model.learningitem.ContentSource
import com.daglang.core.model.learningitem.ContentStatus
import com.daglang.core.model.learningitem.ItemType
import com.daglang.core.model.learningitem.LearningItem
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class LearningItemRepositoryImplTest {
    @Test
    fun getLearningItemById_returnsPublishedItem() =
        runBlocking {
            // Arrange
            val publishedItem =
                createLearningItem(
                    id = 1L,
                    lessonId = 10L,
                    status = ContentStatus.PUBLISHED,
                )

            val dataSource =
                FakeLearningItemDataSource(
                    items = listOf(publishedItem),
                )

            val repository = LearningItemRepositoryImpl(dataSource)

            // Act
            val result = repository.getLearningItemById(1L)

            // Assert
            assertEquals(publishedItem, result)
        }

    @Test
    fun getLearningItemById_returnsNullForUnpublishedItem() =
        runBlocking {
            // Arrange
            val draftItem =
                createLearningItem(
                    id = 1L,
                    lessonId = 10L,
                    status = ContentStatus.DRAFT,
                )

            val repository =
                LearningItemRepositoryImpl(
                    FakeLearningItemDataSource(listOf(draftItem)),
                )

            // Act
            val result = repository.getLearningItemById(1L)

            // Assert
            assertNull(result)
        }

    @Test
    fun getLearningItemById_returnsNullWhenItemDoesNotExist() =
        runBlocking {
            // Arrange
            val repository =
                LearningItemRepositoryImpl(
                    FakeLearningItemDataSource(emptyList()),
                )

            // Act
            val result = repository.getLearningItemById(999L)

            // Assert
            assertNull(result)
        }

    @Test
    fun getLearningItemsByLessonId_returnsOnlyPublishedItems() =
        runBlocking {
            // Arrange
            val publishedItem =
                createLearningItem(
                    id = 1L,
                    lessonId = 10L,
                    status = ContentStatus.PUBLISHED,
                )

            val draftItem =
                createLearningItem(
                    id = 2L,
                    lessonId = 10L,
                    status = ContentStatus.DRAFT,
                )

            val anotherPublishedItem =
                createLearningItem(
                    id = 3L,
                    lessonId = 10L,
                    status = ContentStatus.PUBLISHED,
                )

            val repository =
                LearningItemRepositoryImpl(
                    FakeLearningItemDataSource(
                        listOf(publishedItem, draftItem, anotherPublishedItem),
                    ),
                )

            // Act
            val result = repository.getLearningItemsByLessonId(10L)

            // Assert
            assertEquals(
                listOf(publishedItem, anotherPublishedItem),
                result,
            )
        }

    @Test
    fun getLearningItemsByLessonId_returnsEmptyListWhenNoItemsExist() =
        runBlocking {
            // Arrange
            val repository =
                LearningItemRepositoryImpl(
                    FakeLearningItemDataSource(emptyList()),
                )

            // Act
            val result = repository.getLearningItemsByLessonId(10L)

            // Assert
            assertEquals(emptyList<LearningItem>(), result)
        }
}

private class FakeLearningItemDataSource(
    private val items: List<LearningItem>,
) : LearningItemDataSource {
    override suspend fun getLearningItemById(itemId: Long): LearningItem? = items.find { it.id == itemId }

    override suspend fun getLearningItemsByLessonId(lessonId: Long): List<LearningItem> =
        items.filter {
            it.lessonId == lessonId
        }
}

private fun createLearningItem(
    id: Long,
    lessonId: Long,
    status: ContentStatus,
): LearningItem =
    LearningItem(
        id = id,
        lessonId = lessonId,
        type = ItemType.WORD,
        sourceText = "Салам",
        translation = "Привет",
        examples = emptyList(),
        grammarInfo = null,
        audioVariants = emptyList(),
        contentSource =
            ContentSource(
                name = "Test source",
                reference = null,
            ),
        status = status,
        reviewRecords = emptyList(),
    )
