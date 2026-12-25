package com.daglang.core.data.android.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.daglang.core.data.android.dao.CourseContentDao
import com.daglang.core.data.android.dao.LearningItemDao
import com.daglang.core.data.android.dao.LessonProgressDao
import com.daglang.core.data.android.dao.ReviewDao
import com.daglang.core.data.android.entity.AudioVariantEntity
import com.daglang.core.data.android.entity.CourseEntity
import com.daglang.core.data.android.entity.ExampleEntity
import com.daglang.core.data.android.entity.LanguageEntity
import com.daglang.core.data.android.entity.LearningItemEntity
import com.daglang.core.data.android.entity.LearningUnitEntity
import com.daglang.core.data.android.entity.LessonEntity
import com.daglang.core.data.android.entity.LessonProgressEntity
import com.daglang.core.data.android.entity.ReviewItemEntity

@Database(
    entities = [
        LanguageEntity::class,
        CourseEntity::class,
        LearningUnitEntity::class,
        LessonEntity::class,
        LearningItemEntity::class,
        ExampleEntity::class,
        AudioVariantEntity::class,
        LessonProgressEntity::class,
        ReviewItemEntity::class,
    ],
    version = 1,
    exportSchema = true,
)
abstract class DagLangDatabase : RoomDatabase() {
    abstract fun learningItemDao(): LearningItemDao

    abstract fun courseContentDao(): CourseContentDao

    abstract fun lessonProgressDao(): LessonProgressDao

    abstract fun reviewDao(): ReviewDao
}
