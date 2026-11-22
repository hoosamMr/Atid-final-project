package com.meray.doseia.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.meray.doseia.presentation.customers.CustomersScreen
import com.meray.doseia.presentation.jobs.JobsScreen
import kotlinx.serialization.Serializable

@Serializable
internal data object Home : NavKey
@Serializable
internal data class CustomerJobs(val customerId: String) : NavKey

@Composable
internal fun DoseiaNavDisplay(modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(Home)

    val goBack: ()-> Unit={
        if(backStack.size > 1) backStack.removeLastOrNull()
    }
//    NavDisplay(
//        backStack = backStack,
//        modifier = modifier,
//        entryProvider = entryProvider {
//            entry<Home> {
//                CustomersScreen(modifier)
//            }
//        }
//    )
    NavDisplay(
        backStack = backStack,
        modifier = modifier,

        onBack = goBack,
        entryProvider = entryProvider{
            entry<Home> {
                CustomersScreen(
                    modifier = modifier,
                    onCustomerClick = {customerId -> backStack.add(
                        CustomerJobs(customerId))}
                )
            }
            entry<CustomerJobs>{destination ->
                JobsScreen(modifier = modifier, customerId = destination.customerId, onBack = goBack)

            }
        }
    )
}
