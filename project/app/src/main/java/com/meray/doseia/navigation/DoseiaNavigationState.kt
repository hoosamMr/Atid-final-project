package com.meray.doseia.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshots.Snapshot
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack

class DoseiaNavigationState(
    val backStack: NavBackStack<NavKey>
) {
    val selectedTab: NavKey?
        get() = when (val current = backStack.lastOrNull()){
            is CustomerJobs -> Customers
            else -> current
        }
    val currentDestination: NavKey?
        get() = backStack.lastOrNull()

    fun navigateTo(destination : NavKey) = backStack.add(destination)

    fun goBack() {
        if (backStack.size >1 ) backStack.removeLastOrNull()
    }

    fun selectTab(destination: NavKey){
        if(selectedTab == destination) return

        Snapshot.withMutableSnapshot {
            backStack.clear()
            backStack.add(destination)
        }
    }


}

@Composable
internal fun rememberDoseiaNavigationState(): DoseiaNavigationState{
    val backStack = rememberNavBackStack(Customers)
    return  remember(backStack){ DoseiaNavigationState (backStack)}
}
