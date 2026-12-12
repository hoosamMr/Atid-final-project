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
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.Snapshot
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.meray.doseia.presentation.customers.CustomersScreen
import com.meray.doseia.presentation.jobs.JobsScreen
import kotlinx.serialization.Serializable


private val topLevelTabs = listOf(
    Customers to "Customers",
    AllJobs to "Jobs",
    Machines to "Machines"
)

@Composable
internal fun DoseiaNavDisplay() {

    val navState = rememberDoseiaNavigationState()


    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            DoseiaBottomBar(
                selectedTab = navState.selectedTab,
                onTabSelected = navState::selectTab
            )

        }
    ) { innerPadding ->
        NavDisplay(
            backStack = navState.backStack,
            modifier = Modifier.padding(innerPadding),
            onBack = navState::goBack,
            entryProvider = entryProvider {
                entry<Customers> {
                    CustomersScreen(
                        modifier = Modifier,
                        onCustomerClick = { customerId ->
                           navState.navigateTo(CustomerJobs(customerId))
                        }
                    )
                }
                entry<CustomerJobs> { destination ->
                    JobsScreen(
                        modifier = Modifier,
                        customerId = destination.customerId,
                        onBack = navState::goBack// <-> {navState.goBack()}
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

