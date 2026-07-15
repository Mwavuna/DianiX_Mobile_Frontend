package com.networkX.dianix.features.ippool.presentation.states

data class AddIpPoolUiState(
    val isLoading: Boolean = false,
    val name: String = "",
    val networkAddress: String = "",
    val subnetMask: String = "",
    val error: String? = null
)
