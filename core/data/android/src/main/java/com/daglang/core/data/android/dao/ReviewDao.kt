package com.daglang.core.data.android.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.daglang.core.data.android.entity.ReviewItemEntity

@Dao
interface ReviewDao {
    @Query("SELECT itemId FROM review_items")
    suspend fun getItemIds(): List<Long>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(item: ReviewItemEntity)

    @Query("DELETE FROM review_items WHERE itemId IN (:itemIds)")
    suspend fun delete(itemIds: List<Long>)
}
