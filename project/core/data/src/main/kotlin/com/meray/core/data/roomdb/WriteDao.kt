package com.meray.core.data.roomdb

import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Update

interface WriteDao<T : Any>{

    @Insert
    suspend fun insert(entity : T)


    @Update
    suspend fun update(entity: T) : Int

    @Delete
    suspend fun delete(entity: T) : Int

}