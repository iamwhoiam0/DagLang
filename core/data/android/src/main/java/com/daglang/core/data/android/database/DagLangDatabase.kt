package com.daglang.core.data.android.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.daglang.core.data.android.dao.LearningItemDao
import com.daglang.core.data.android.entity.AudioVariantEntity
import com.daglang.core.data.android.entity.ExampleEntity
import com.daglang.core.data.android.entity.LearningItemEntity

@Database(
    entities = [
        LearningItemEntity::class,
        ExampleEntity::class,
        AudioVariantEntity::class,
    ],
    version = 1,
    exportSchema = true,
)
abstract class DagLangDatabase : RoomDatabase() {
    abstract fun learningItemDao(): LearningItemDao
}
