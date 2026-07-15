package com.networkX.dianix.features.ippool.presentation.states

import com.networkX.dianix.features.ippool.domain.model.IpPool

data class IpPoolListUiState(
    val isLoading: Boolean = false,
    val pools: List<IpPool> = emptyList(),
    val error: String? = null
)
