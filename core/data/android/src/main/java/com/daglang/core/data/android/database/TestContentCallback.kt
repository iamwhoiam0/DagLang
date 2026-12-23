package com.daglang.core.data.android.database

import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase

/**
 * Временное тестовое наполнение. Выполняется один раз при создании базы,
 * в одной транзакции и до первого запроса приложения.
 */
internal object TestContentCallback : RoomDatabase.Callback() {
    override fun onCreate(db: SupportSQLiteDatabase) {
        insertHierarchy(db)
        insertLearningItems(db)
    }

    private fun insertHierarchy(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
            INSERT INTO languages (id, name, code, writingInfo)
            VALUES (1, 'Test language', 'test', 'Latin')
            """.trimIndent(),
        )
        db.execSQL(
            """
            INSERT INTO courses (id, languageId, name, description, displayOrder)
            VALUES (1, 1, 'Test course', 'Технические данные', 0)
            """.trimIndent(),
        )
        db.execSQL(
            """
            INSERT INTO units (id, courseId, name, description, displayOrder)
            VALUES (1, 1, 'Test unit', 'Технические данные', 0)
            """.trimIndent(),
        )
        db.execSQL(
            """
            INSERT INTO lessons (id, unitId, name, displayOrder, estimatedDurationMinutes)
            VALUES (1, 1, 'Test lesson', 0, 5)
            """.trimIndent(),
        )
    }

    private fun insertLearningItems(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
            INSERT INTO learning_items (id, lessonId, type, sourceText, translation, contentSourceName, status)
            VALUES (1, 1, 'WORD', 'apple', 'яблоко', 'Test data', 'PUBLISHED')
            """.trimIndent(),
        )
        db.execSQL(
            """
            INSERT INTO learning_items (id, lessonId, type, sourceText, translation, contentSourceName, status)
            VALUES (2, 1, 'WORD', 'book', 'книга', 'Test data', 'PUBLISHED')
            """.trimIndent(),
        )
        db.execSQL(
            """
            INSERT INTO learning_items (id, lessonId, type, sourceText, translation, contentSourceName, status)
            VALUES (3, 1, 'PHRASE', 'Good morning', 'Доброе утро', 'Test data', 'PUBLISHED')
            """.trimIndent(),
        )
        db.execSQL(
            """
            INSERT INTO examples (learningItemId, sourceText, translation)
            VALUES
                (1, 'I eat an apple.', 'Я ем яблоко.'),
                (2, 'This is my book.', 'Это моя книга.'),
                (3, 'Good morning, everyone!', 'Доброе утро всем!')
            """.trimIndent(),
        )
    }
}
