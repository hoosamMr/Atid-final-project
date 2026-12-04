package com.meray.core.data.repository.customer

import com.meray.core.data.repository.CrudRepository
import com.meray.core.data.roomdb.customer.CustomerDao
import com.meray.core.model.Customer
import kotlinx.coroutines.flow.Flow
import com.meray.core.data.roomdb.customer.CustomerEntity
import kotlinx.coroutines.flow.map

class CustomerRepositoryImp(
    private val customerDao: CustomerDao
):  CrudRepository<Customer, String>{

    override suspend fun add(entity: Customer) {
        customerDao.insert(
            CustomerEntity(id = entity.id, name = entity.name)
        )
    }

    override suspend fun get(id: String): Customer? = customerDao.getCustomerById(id)?.let {row ->
        Customer(id = row.id, name= row.name)
    }


    override suspend fun getAll(): Flow<List<Customer>> = customerDao.observeCustomers().map { rows ->
        rows.map{row ->
            Customer(id = row.id, name = row.name)
        }
    }

    override suspend fun update(entity: Customer) {
        TODO("Not yet implemented")
    }

    override suspend fun delete(id: String) {
        TODO("Not yet implemented")
    }


}