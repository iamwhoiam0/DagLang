package com.daglang.core.data.android.database

import androidx.sqlite.db.SupportSQLiteDatabase
import com.daglang.core.data.content.ContentPack
import com.daglang.core.data.content.CourseContent
import com.daglang.core.data.content.ItemContent
import com.daglang.core.data.content.LanguageContent
import com.daglang.core.data.content.LessonContent
import com.daglang.core.data.content.UnitContent

// Значения передаются параметрами (?), поэтому кавычки и апострофы в тексте не ломают SQL.

internal fun SupportSQLiteDatabase.insertContent(pack: ContentPack) {
    pack.languages.forEach { insertLanguage(it) }
}

private fun SupportSQLiteDatabase.insertLanguage(language: LanguageContent) {
    execSQL(
        "INSERT INTO languages (id, name, code, writingInfo) VALUES (?, ?, ?, ?)",
        arrayOf<Any?>(language.id, language.name, language.code, language.writingInfo),
    )
    language.courses.forEachIndexed { order, course -> insertCourse(language.id, order, course) }
}

private fun SupportSQLiteDatabase.insertCourse(
    languageId: Long,
    order: Int,
    course: CourseContent,
) {
    execSQL(
        "INSERT INTO courses (id, languageId, name, description, displayOrder) VALUES (?, ?, ?, ?, ?)",
        arrayOf<Any?>(course.id, languageId, course.name, course.description, order),
    )
    course.units.forEachIndexed { unitOrder, unit -> insertUnit(course.id, unitOrder, unit) }
}

private fun SupportSQLiteDatabase.insertUnit(
    courseId: Long,
    order: Int,
    unit: UnitContent,
) {
    execSQL(
        "INSERT INTO units (id, courseId, name, description, displayOrder) VALUES (?, ?, ?, ?, ?)",
        arrayOf<Any?>(unit.id, courseId, unit.name, unit.description, order),
    )
    unit.lessons.forEachIndexed { lessonOrder, lesson -> insertLesson(unit.id, lessonOrder, lesson) }
}

private fun SupportSQLiteDatabase.insertLesson(
    unitId: Long,
    order: Int,
    lesson: LessonContent,
) {
    execSQL(
        "INSERT INTO lessons (id, unitId, name, displayOrder, estimatedDurationMinutes) VALUES (?, ?, ?, ?, ?)",
        arrayOf<Any?>(lesson.id, unitId, lesson.name, order, lesson.durationMinutes),
    )
    lesson.items.forEach { insertItem(lesson.id, it) }
}

private fun SupportSQLiteDatabase.insertItem(
    lessonId: Long,
    item: ItemContent,
) {
    execSQL(
        "INSERT INTO learning_items " +
            "(id, lessonId, type, sourceText, translation, contentSourceName, status) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?)",
        arrayOf<Any?>(
            item.id,
            lessonId,
            item.type.name,
            item.text,
            item.translation,
            item.source,
            item.status.name,
        ),
    )

    item.example?.let { example ->
        execSQL(
            "INSERT INTO examples (learningItemId, sourceText, translation) VALUES (?, ?, ?)",
            arrayOf<Any?>(item.id, example.text, example.translation),
        )
    }
}
