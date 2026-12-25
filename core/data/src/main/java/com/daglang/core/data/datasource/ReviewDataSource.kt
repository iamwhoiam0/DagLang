package com.daglang.core.data.datasource

/** Хранилище списка на повторение. */
interface ReviewDataSource {
    suspend fun getItemIds(): Set<Long>

    suspend fun add(itemId: Long)

    suspend fun remove(itemIds: Set<Long>)
}
