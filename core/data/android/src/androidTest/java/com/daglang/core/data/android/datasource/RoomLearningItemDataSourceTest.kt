package com.daglang.core.data.android.datasource

import androidx.room.Room
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.daglang.core.data.android.database.DagLangDatabase
import com.daglang.core.data.android.entity.AudioVariantEntity
import com.daglang.core.data.android.entity.ExampleEntity
import com.daglang.core.data.android.entity.LearningItemEntity
import com.daglang.core.model.learningitem.AudioSpeed
import com.daglang.core.model.learningitem.AudioVariant
import com.daglang.core.model.learningitem.Example
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class RoomLearningItemDataSourceTest {
    private lateinit var database: DagLangDatabase
    private lateinit var dataSource: RoomLearningItemDataSource

    @Before
    fun setUp() {
        database =
            Room
                .inMemoryDatabaseBuilder(
                    InstrumentationRegistry.getInstrumentation().targetContext,
                    DagLangDatabase::class.java,
                ).allowMainThreadQueries()
                .build()

        dataSource =
            RoomLearningItemDataSource(
                database.learningItemDao(),
            )

        insertParentLessons()
    }

    private fun insertParentLessons() {
        val db = database.openHelper.writableDatabase
        db.execSQL("INSERT INTO languages (id, name, code, writingInfo) VALUES (1, 'Test', 'test', '')")
        db.execSQL(
            "INSERT INTO courses (id, languageId, name, description, displayOrder) VALUES (1, 1, 'Test', '', 0)",
        )
        db.execSQL("INSERT INTO units (id, courseId, name, description, displayOrder) VALUES (1, 1, 'Test', '', 0)")
        listOf(10L, 20L).forEach { lessonId ->
            db.execSQL(
                "INSERT INTO lessons (id, unitId, name, displayOrder, estimatedDurationMinutes) " +
                    "VALUES ($lessonId, 1, 'Test', 0, 5)",
            )
        }
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun getLearningItemById_returnsLearningItemWithRelations() =
        runBlocking {
            // Arrange
            val learningItem =
                createLearningItemEntity(
                    id = 1L,
                    lessonId = 10L,
                )

            val examples =
                listOf(
                    createExampleEntity(
                        learningItemId = 1L,
                        sourceText = "Good morning",
                        translation = "Доброе утро",
                    ),
                    createExampleEntity(
                        learningItemId = 1L,
                        sourceText = "Good evening",
                        translation = "Добрый вечер",
                    ),
                )

            val audioVariants =
                listOf(
                    createAudioVariantEntity(
                        learningItemId = 1L,
                        id = 101L,
                        speed = "NORMAL",
                    ),
                    createAudioVariantEntity(
                        learningItemId = 1L,
                        id = 102L,
                        speed = "SLOW",
                    ),
                )

            val dao = database.learningItemDao()

            dao.insertLearningItems(listOf(learningItem))
            dao.insertExamples(examples)
            dao.insertAudioVariants(audioVariants)

            // Act
            val result = dataSource.getLearningItemById(1L)

            // Assert
            assertEquals(1L, result?.id)
            assertEquals(10L, result?.lessonId)

            assertEquals(
                listOf(
                    Example("Good morning", "Доброе утро"),
                    Example("Good evening", "Добрый вечер"),
                ),
                result?.examples,
            )

            assertEquals(
                listOf(
                    AudioVariant(
                        id = 101L,
                        speakerId = "speaker_1",
                        speed = AudioSpeed.NORMAL,
                        dialectCode = "NORTH",
                        filePath = "audio/normal.mp3",
                    ),
                    AudioVariant(
                        id = 102L,
                        speakerId = "speaker_1",
                        speed = AudioSpeed.SLOW,
                        dialectCode = "NORTH",
                        filePath = "audio/slow.mp3",
                    ),
                ),
                result?.audioVariants,
            )
        }

    @Test
    fun getLearningItemById_returnsNullWhenItemDoesNotExist() =
        runBlocking {
            // Act
            val result = dataSource.getLearningItemById(999L)

            // Assert
            assertNull(result)
        }

    @Test
    fun getLearningItemsByLessonId_returnsOnlyItemsFromRequestedLesson() =
        runBlocking {
            // Arrange
            val entities =
                listOf(
                    createLearningItemEntity(id = 1L, lessonId = 10L),
                    createLearningItemEntity(id = 2L, lessonId = 10L),
                    createLearningItemEntity(id = 3L, lessonId = 20L),
                )

            database.learningItemDao().insertLearningItems(entities)

            // Act
            val result = dataSource.getLearningItemsByLessonId(10L)

            // Assert
            assertEquals(2, result.size)
            assertEquals(listOf(1L, 2L), result.map { it.id })
        }

    @Test
    fun getLearningItemsByLessonId_returnsEmptyListWhenLessonHasNoItems() =
        runBlocking {
            // Act
            val result = dataSource.getLearningItemsByLessonId(999L)

            // Assert
            assertTrue(result.isEmpty())
        }

    private fun createLearningItemEntity(
        id: Long,
        lessonId: Long,
    ) = LearningItemEntity(
        id = id,
        lessonId = lessonId,
        type = "WORD",
        sourceText = "Test word",
        translation = "Тестовое слово",
        grammarExplanation = null,
        grammarNotes = null,
        contentSourceName = "Test source",
        contentSourceReference = null,
        status = "PUBLISHED",
    )

    private fun createExampleEntity(
        learningItemId: Long,
        sourceText: String,
        translation: String,
    ) = ExampleEntity(
        learningItemId = learningItemId,
        sourceText = sourceText,
        translation = translation,
    )

    private fun createAudioVariantEntity(
        learningItemId: Long,
        id: Long,
        speed: String,
    ) = AudioVariantEntity(
        id = id,
        learningItemId = learningItemId,
        speakerId = "speaker_1",
        speed = speed,
        dialectCode = "NORTH",
        filePath =
            if (speed == "NORMAL") {
                "audio/normal.mp3"
            } else {
                "audio/slow.mp3"
            },
    )
}
