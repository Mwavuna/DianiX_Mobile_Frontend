package com.networkX.dianix.features.ippool.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.networkX.dianix.features.ippool.presentation.pages.IpPoolListPage

fun NavGraphBuilder.ipPoolGraph(
    navController: NavHostController
) {
    composable<IpPoolList> {
        IpPoolListPage(navController = navController)
    }

    // AddIpPool and EditIpPool will be added here once their pages are implemented
}
