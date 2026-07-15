package com.networkX.dianix.features.ippool.presentation.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.networkX.dianix.core.components.InputField
import com.networkX.dianix.core.components.InputType
import com.networkX.dianix.core.navigation.HandleUiEffects
import com.networkX.dianix.features.ippool.presentation.events.AddIpPoolEvent
import com.networkX.dianix.features.ippool.presentation.viewmodels.AddIpPoolViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddIpPoolPage(
    navController: NavHostController,
    viewModel: AddIpPoolViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    HandleUiEffects(
        effects = viewModel.effect,
        navController = navController,
        snackbarHostState = snackbarHostState
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add IP Pool") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Configure Network Pool",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Start)
            )

            InputField(
                type = InputType.TEXT,
                value = uiState.name,
                onValueChange = { viewModel.onEvent(AddIpPoolEvent.NameChanged(it)) },
                placeholder = "e.g. Office LAN",
                label = "Pool Name",
                autoFocus = true,
                modifier = Modifier.fillMaxWidth()
            )

            InputField(
                type = InputType.IP_ADDRESS,
                value = uiState.networkAddress,
                onValueChange = { viewModel.onEvent(AddIpPoolEvent.NetworkAddressChanged(it)) },
                placeholder = "e.g. 192.168.1.0",
                label = "Network Address",
                autoFocus = false,
                modifier = Modifier.fillMaxWidth()
            )

            InputField(
                type = InputType.IP_ADDRESS,
                value = uiState.subnetMask,
                onValueChange = { viewModel.onEvent(AddIpPoolEvent.SubnetMaskChanged(it)) },
                placeholder = "e.g. 255.255.255.0",
                label = "Subnet Mask",
                autoFocus = false,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { viewModel.onEvent(AddIpPoolEvent.Save) },
                modifier = Modifier.fillMaxWidth(),
                enabled = !uiState.isLoading && uiState.name.isNotBlank() && uiState.networkAddress.isNotBlank() && uiState.subnetMask.isNotBlank()
            ) {
                if (uiState.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.padding(4.dp),
                        color = MaterialTheme.colorScheme.onPrimary,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text("Create Pool")
                }
            }
        }
    }
}
