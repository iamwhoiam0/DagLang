package com.daglang.core.data.android.database

import androidx.sqlite.db.SupportSQLiteDatabase
import com.daglang.core.data.content.ContentPack
import com.daglang.core.data.content.CourseContent
import com.daglang.core.data.content.ItemContent
import com.daglang.core.data.content.LanguageContent
import com.daglang.core.data.content.LessonContent
import com.daglang.core.data.content.UnitContent

// Делает учебные таблицы копией content.json в одной транзакции.
// INSERT OR REPLACE здесь нельзя: он удаляет старую строку, а каскад стёр бы прогресс.

internal fun SupportSQLiteDatabase.syncContent(pack: ContentPack) {
    beginTransaction()
    try {
        pack.languages.forEach { syncLanguage(it) }
        deleteRemovedContent(pack)
        setTransactionSuccessful()
    } finally {
        endTransaction()
    }
}

private fun SupportSQLiteDatabase.syncLanguage(language: LanguageContent) {
    upsert(
        table = "languages",
        id = language.id,
        values = mapOf("name" to language.name, "code" to language.code, "writingInfo" to language.writingInfo),
    )
    language.courses.forEachIndexed { order, course -> syncCourse(language.id, order, course) }
}

private fun SupportSQLiteDatabase.syncCourse(
    languageId: Long,
    order: Int,
    course: CourseContent,
) {
    upsert(
        table = "courses",
        id = course.id,
        values =
            mapOf(
                "languageId" to languageId,
                "name" to course.name,
                "description" to course.description,
                "displayOrder" to order,
            ),
    )
    course.units.forEachIndexed { unitOrder, unit -> syncUnit(course.id, unitOrder, unit) }
}

private fun SupportSQLiteDatabase.syncUnit(
    courseId: Long,
    order: Int,
    unit: UnitContent,
) {
    upsert(
        table = "units",
        id = unit.id,
        values =
            mapOf(
                "courseId" to courseId,
                "name" to unit.name,
                "description" to unit.description,
                "displayOrder" to order,
            ),
    )
    unit.lessons.forEachIndexed { lessonOrder, lesson -> syncLesson(unit.id, lessonOrder, lesson) }
}

private fun SupportSQLiteDatabase.syncLesson(
    unitId: Long,
    order: Int,
    lesson: LessonContent,
) {
    upsert(
        table = "lessons",
        id = lesson.id,
        values =
            mapOf(
                "unitId" to unitId,
                "name" to lesson.name,
                "displayOrder" to order,
                "estimatedDurationMinutes" to lesson.durationMinutes,
            ),
    )
    lesson.items.forEach { syncItem(lesson.id, it) }
}

private fun SupportSQLiteDatabase.syncItem(
    lessonId: Long,
    item: ItemContent,
) {
    upsert(
        table = "learning_items",
        id = item.id,
        values =
            mapOf(
                "lessonId" to lessonId,
                "type" to item.type.name,
                "sourceText" to item.text,
                "translation" to item.translation,
                "contentSourceName" to item.source,
                "status" to item.status.name,
            ),
    )

    // На примеры никто не ссылается, поэтому их проще записать заново.
    execSQL("DELETE FROM examples WHERE learningItemId = ?", arrayOf<Any?>(item.id))
    item.example?.let { example ->
        execSQL(
            "INSERT INTO examples (learningItemId, sourceText, translation) VALUES (?, ?, ?)",
            arrayOf<Any?>(item.id, example.text, example.translation),
        )
    }
}

private fun SupportSQLiteDatabase.upsert(
    table: String,
    id: Long,
    values: Map<String, Any>,
) {
    val columns = values.keys.joinToString()
    val placeholders = values.keys.joinToString { "?" }
    val assignments = values.keys.joinToString { "$it = ?" }

    execSQL(
        "INSERT OR IGNORE INTO $table (id, $columns) VALUES (?, $placeholders)",
        (listOf<Any>(id) + values.values).toTypedArray(),
    )
    execSQL(
        "UPDATE $table SET $assignments WHERE id = ?",
        (values.values + id).toTypedArray(),
    )
}

// Удаление идёт после обновления, чтобы перенесённые уроки и слова уже имели новых родителей.
private fun SupportSQLiteDatabase.deleteRemovedContent(pack: ContentPack) {
    val courses = pack.languages.flatMap { it.courses }
    val units = courses.flatMap { it.units }
    val lessons = units.flatMap { it.lessons }

    deleteMissing("learning_items", lessons.flatMap { it.items }.map { it.id })
    deleteMissing("lessons", lessons.map { it.id })
    deleteMissing("units", units.map { it.id })
    deleteMissing("courses", courses.map { it.id })
    deleteMissing("languages", pack.languages.map { it.id })
}

private fun SupportSQLiteDatabase.deleteMissing(
    table: String,
    keptIds: List<Long>,
) {
    // В запрос подставляются только числа, поэтому это безопасно.
    execSQL("DELETE FROM $table WHERE id NOT IN (${keptIds.joinToString()})")
}
