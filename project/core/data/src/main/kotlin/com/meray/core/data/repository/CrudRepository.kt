package com.meray.core.data.repository

import kotlinx.coroutines.flow.Flow

interface CrudRepository<T : Any, ID : Any>{
    suspend fun add(entity : T)
    suspend fun get(id : ID) : T?
    suspend fun getAll(): Flow<List<T>>
    suspend fun update(entity: T)
    suspend fun delete(id : ID)
}