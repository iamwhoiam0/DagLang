package com.daglang.core.domain.repository

/** Элементы, в которых пользователь ошибался. */
interface ReviewRepository {
    suspend fun getItemIds(): Set<Long>

    suspend fun add(itemId: Long)

    suspend fun remove(itemIds: Set<Long>)
}
