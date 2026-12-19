package com.meray.doseia.presentation.jobs

import androidx.lifecycle.ViewModel
import com.meray.core.data.repository.job.JobRepository
import com.meray.core.model.Job
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

@HiltViewModel
class JobsViewModel @Inject constructor(
    private val repository : JobRepository
): ViewModel() {
   // val jobs = repository.observeJobs()
   fun observeJobsForCustomer(customerId: String?): Flow<List<Job>> = repository.observeJobs().map{
       jobs -> jobs.filter { job -> job.customer.id == customerId }
     }
    fun observeAllJobs() : Flow<List<Job>> = repository.observeJobs()
   }