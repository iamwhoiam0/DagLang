package com.daglang.core.data.android.database

import android.content.Context
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.daglang.core.data.content.ContentParser

private const val CONTENT_FILE = "content.json"

/**
 * Заполняет базу из assets/content.json. Выполняется один раз при создании базы,
 * в одной транзакции и до первого запроса приложения.
 */
internal class ContentSeedCallback(
    private val context: Context,
) : RoomDatabase.Callback() {
    override fun onCreate(db: SupportSQLiteDatabase) {
        val text =
            context.assets
                .open(CONTENT_FILE)
                .bufferedReader()
                .use { it.readText() }

        db.insertContent(ContentParser.parse(text))
    }
}
