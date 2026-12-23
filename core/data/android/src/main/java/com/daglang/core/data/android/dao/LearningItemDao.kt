package com.daglang.core.data.android.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.daglang.core.data.android.entity.AudioVariantEntity
import com.daglang.core.data.android.entity.ExampleEntity
import com.daglang.core.data.android.entity.LearningItemEntity
import com.daglang.core.data.android.entity.LearningItemWithRelations

@Dao
interface LearningItemDao {
    @Transaction
    @Query("SELECT * FROM learning_items WHERE id = :itemId")
    suspend fun getLearningItemById(itemId: Long): LearningItemWithRelations?

    @Transaction
    @Query("SELECT * FROM learning_items WHERE lessonId = :lessonId")
    suspend fun getLearningItemsByLessonId(lessonId: Long): List<LearningItemWithRelations>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLearningItems(items: List<LearningItemEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExamples(examples: List<ExampleEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAudioVariants(audioVariants: List<AudioVariantEntity>)

    @Query("SELECT COUNT(*) FROM learning_items")
    suspend fun getLearningItemsCount(): Int
}
