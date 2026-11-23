package com.meray.doseia.navigation

import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.snapshots.Snapshot
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.meray.doseia.presentation.customers.CustomersScreen
import com.meray.doseia.presentation.jobs.JobsScreen
import kotlinx.serialization.Serializable

@Serializable
internal data object Customers : NavKey

@Serializable
internal data object AllJobs : NavKey

@Serializable
internal data object Machines : NavKey

@Serializable
internal data class CustomerJobs(val customerId: String) : NavKey

private val topLevelTabs = listOf(
    Customers to "Customers",
    AllJobs to "Jobs",
    Machines to "Machines"
)

@Composable
internal fun DoseiaNavDisplay() {
    val backStack = rememberNavBackStack(Customers)
    val currentDestination = backStack.lastOrNull()
    val selectedTab = when (currentDestination) {
        is CustomerJobs -> Customers
        else -> currentDestination
    }

    val goBack: () -> Unit = {
        if (backStack.size > 1) backStack.removeLastOrNull()
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                topLevelTabs.forEach { (destination, label) ->
                    NavigationBarItem(
                        selected = selectedTab == destination,
                        onClick = {
                            if (selectedTab != destination) {
                                Snapshot.withMutableSnapshot {
                                    backStack.clear()
                                    backStack.add(destination)
                                }
                            }
                        },
                        icon = { Text(label.take(1)) },
                        label = { Text(label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavDisplay(
            backStack = backStack,
            modifier = Modifier.padding(innerPadding),
            onBack = goBack,
            entryProvider = entryProvider {
                entry<Customers> {
                    CustomersScreen(
                        modifier = Modifier,
                        onCustomerClick = { customerId ->
                            backStack.add(CustomerJobs(customerId))
                        }
                    )
                }
                entry<CustomerJobs> { destination ->
                    JobsScreen(
                        modifier = Modifier,
                        customerId = destination.customerId,
                        onBack = goBack
                    )
                }
                entry<AllJobs> { jobs ->
                    JobsScreen(
                        modifier = Modifier,
                        onBack = {},
                        customerId = null

                    )
                }
                entry<Machines> { Text("Machines") }
            },
            transitionSpec = {
                slideInHorizontally(initialOffsetX = { it }) togetherWith
                    slideOutHorizontally(targetOffsetX = { -it })
            },
            popTransitionSpec = {
                slideInHorizontally(initialOffsetX = { -it }) togetherWith
                    slideOutHorizontally(targetOffsetX = { it })
            },
            predictivePopTransitionSpec = {
                slideInHorizontally(initialOffsetX = { -it }) togetherWith
                    slideOutHorizontally(targetOffsetX = { it })
            }
        )
    }
}

/*
       {Manual Navigation 3 entry provider
          entryProvider = { key ->
           when(key){
               is Customers -> NavEntry(key){
                   CustomersScreen(
                       modifier = modifier,
                       onCustomerClick = { customerID -> backStack.add(
                           CustomerJobs(customerID)
                       )}
                   )
               }
               is CustomerJobs -> NavEntry(key){
                   JobsScreen(modifier = modifier, customerId = key.customerId, onBack = goBack)
               }
               else -> error("Unknown Key $key")
           }
       }
       */
