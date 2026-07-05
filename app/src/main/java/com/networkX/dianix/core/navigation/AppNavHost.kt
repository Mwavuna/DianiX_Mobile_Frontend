package com.networkX.dianix.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.networkX.dianix.features.ip.navigation.AddIp
import com.networkX.dianix.features.ip.navigation.EditIp
import com.networkX.dianix.features.ip.navigation.IpDetails
import com.networkX.dianix.features.ip.navigation.IpList
import com.networkX.dianix.features.ip.navigation.ipGraph
import com.networkX.dianix.features.ip.presentation.pages.AddIpPage
import com.networkX.dianix.features.ip.presentation.pages.IpDetailsPage
import com.networkX.dianix.features.ip.presentation.pages.IpListPage

@Composable
fun AppNavHost(
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = IpList
    ) {

        ipGraph(navController = navController)
    }
}