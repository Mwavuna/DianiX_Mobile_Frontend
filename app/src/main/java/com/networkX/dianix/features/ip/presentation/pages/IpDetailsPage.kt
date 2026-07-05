package com.networkX.dianix.features.ip.presentation.pages

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.networkX.dianix.core.navigation.HandleUiEffects
import com.networkX.dianix.features.ip.presentation.events.IpDetailsEvent
import com.networkX.dianix.features.ip.presentation.viewmodels.IpDetailsViewModel

@Composable
fun IpDetailsPage(
    id: String,
    navController: NavHostController,
    viewModel: IpDetailsViewModel = hiltViewModel()
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(id) {
        viewModel.onEvent(
            IpDetailsEvent.Load(id)
        )
    }

    HandleUiEffects(
        effects = viewModel.effect,
        navController = navController,
        snackbarHostState = snackbarHostState
    )

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Text("Details")

    }
}