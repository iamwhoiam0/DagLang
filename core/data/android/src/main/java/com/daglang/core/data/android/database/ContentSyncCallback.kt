package com.daglang.core.data.android.database

import android.content.Context
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.daglang.core.data.content.ContentParser

private const val CONTENT_FILE = "content.json"
private const val PREFERENCES_NAME = "content_sync"
private const val KEY_CONTENT_HASH = "content_hash"

/**
 * При открытии базы переносит в неё изменения из assets/content.json.
 * Выполняется до первого запроса приложения и не трогает прогресс пользователя.
 */
internal class ContentSyncCallback(
    private val context: Context,
) : RoomDatabase.Callback() {
    override fun onOpen(db: SupportSQLiteDatabase) {
        val text =
            context.assets
                .open(CONTENT_FILE)
                .bufferedReader()
                .use { it.readText() }
        val preferences = context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)
        val isUpToDate = preferences.getInt(KEY_CONTENT_HASH, 0) == text.hashCode()

        // Пустая база заполняется всегда, даже если настройки восстановились из резервной копии.
        if (isUpToDate && !db.isContentEmpty()) return

        db.syncContent(ContentParser.parse(text))
        preferences.edit().putInt(KEY_CONTENT_HASH, text.hashCode()).apply()
    }

    private fun SupportSQLiteDatabase.isContentEmpty(): Boolean =
        query("SELECT COUNT(*) FROM languages").use { cursor ->
            cursor.moveToFirst()
            cursor.getInt(0) == 0
        }
}
