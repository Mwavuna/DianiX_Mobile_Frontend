package com.networkX.dianix.features.ip.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.networkX.dianix.features.ip.presentation.pages.AddIpPage
import com.networkX.dianix.features.ip.presentation.pages.EditIpPage
import com.networkX.dianix.features.ip.presentation.pages.IpDetailsPage
import com.networkX.dianix.features.ip.presentation.pages.IpListPage

fun NavGraphBuilder.ipGraph(
    navController: NavHostController
) {

    composable<IpList> {

        IpListPage(
            navController = navController
        )

    }

    composable<AddIp> {

        AddIpPage(
            navController = navController
        )

    }

    composable<IpDetails> { entry ->

        val destination = entry.toRoute<IpDetails>()

        IpDetailsPage(
            id = destination.id,
            navController = navController
        )

    }

    composable<EditIp> { entry ->

        val destination = entry.toRoute<EditIp>()

        EditIpPage(
            id = destination.id,
            navController = navController
        )

    }
}