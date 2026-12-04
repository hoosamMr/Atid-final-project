package com.meray.core.data.roomdb.customer

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.meray.core.data.roomdb.WriteDao
import com.meray.core.model.Customer
import kotlinx.coroutines.flow.Flow

@Dao
interface CustomerDao : WriteDao<CustomerEntity>{
    @Query("SELECT * FROM customers")
    fun observeCustomers() : Flow<List<CustomerEntity>>
    @Insert
    suspend fun addCustomer(customer : CustomerEntity)
    @Query("SELECT * FROM customers WHERE id =:id")
    suspend fun getCustomerById(id : String) : CustomerEntity?
}