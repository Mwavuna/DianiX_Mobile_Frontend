package com.networkX.dianix.features.ippool.presentation.states

data class EditIpPoolUiState(
    val isLoading: Boolean = false,
    val id: String = "",
    val name: String = "",
    val error: String? = null
)
