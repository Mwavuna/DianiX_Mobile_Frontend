package com.networkX.dianix.features.ip.presentation.pages

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.networkX.dianix.core.navigation.HandleUiEffects
import com.networkX.dianix.features.ip.presentation.viewmodels.AddIpViewModel

@Composable
fun EditIpPage(
    id : String,
    navController: NavHostController,
    viewModel: AddIpViewModel = hiltViewModel()
) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    HandleUiEffects(
        effects = viewModel.effect,
        navController = navController,
        snackbarHostState = snackbarHostState
    )

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Text("Add IP")

    }
}