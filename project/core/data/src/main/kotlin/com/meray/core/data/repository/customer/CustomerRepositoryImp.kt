package com.meray.core.data.repository.customer

import com.meray.core.data.repository.CrudRepository
import com.meray.core.data.roomdb.customer.CustomerDao
import com.meray.core.model.Customer
import kotlinx.coroutines.flow.Flow
import com.meray.core.data.roomdb.customer.CustomerEntity
import kotlinx.coroutines.flow.map
import java.util.UUID

class CustomerRepositoryImp(
    private val customerDao: CustomerDao
):  CrudRepository<Customer, String>{

    override suspend fun add(entity: Customer) {
        val trimmedName = entity.name.trim()
        require(trimmedName.isNotEmpty()){"Customer name cannot be blank"}

        customerDao.insert(CustomerEntity(id = entity.id, name = entity.name))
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
        val name = entity.name.trim()
        require(name.isNotEmpty()){"Customer name cannot be blank"}

        customerDao.update(CustomerEntity(id =entity.id, name = name))
    }

    override suspend fun delete(id: String) {
        val row = customerDao.getCustomerById(id) ?: return
        customerDao.delete(row)

    }




}