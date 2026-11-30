package com.meray.core.data.roomdb.customer

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CustomerDao{
    @Query("SELECT * FROM customers")
    fun observeCustomers() : Flow<List<CustomerEntity>>
    @Insert
    suspend fun addCustomer(customer : CustomerEntity)
}