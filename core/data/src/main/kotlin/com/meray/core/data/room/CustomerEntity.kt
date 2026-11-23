package com.meray.core.data.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "customers")
class CustomerEntity(
    @PrimaryKey
    val id: String,
    val name: String,
)
