package com.meray.doseia.presentation.jobs

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
internal fun JobsScreen(
    modifier : Modifier,

    onBack: ()-> Unit,
    customerId : String?,
    viewModel : JobsViewModel = hiltViewModel()
) {

    val jobsFlow =
        if (customerId != null) remember(customerId, viewModel)
        { viewModel.observeJobsForCustomer(customerId) }
        else viewModel.observeAllJobs()

    val jobs by jobsFlow.collectAsStateWithLifecycle(initialValue = emptyList())

        Column(
            modifier = modifier.fillMaxSize()
        ) {
           if (customerId != null){
               TextButton(
                   onClick = onBack,
                   modifier = modifier.padding(horizontal = 8.dp)
               ) {
                   Text("Back")
               }
           }
            LazyColumn(contentPadding = PaddingValues(16.dp)) {
                items(jobs, key = { it.id }) { job ->
                    Text(
                        text = "${job.title} - ${job.customer.name}",
                        modifier = modifier.padding(8.dp)
                    )
                }
            }
        }


    }

