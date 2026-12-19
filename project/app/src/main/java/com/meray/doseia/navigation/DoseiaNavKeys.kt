package com.meray.doseia.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable


    @Serializable
    internal data object Customers : NavKey

    @Serializable
    internal data object AllJobs : NavKey

    @Serializable
    internal data object Machines : NavKey

    @Serializable
    internal data class CustomerJobs(val customerId: String) : NavKey

