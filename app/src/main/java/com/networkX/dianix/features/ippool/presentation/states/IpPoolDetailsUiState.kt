package com.networkX.dianix.features.ippool.presentation.states

import com.networkX.dianix.features.ippool.domain.model.IpPool

data class IpPoolDetailsUiState(
    val isLoading: Boolean = false,
    val pool: IpPool? = null,
    val error: String? = null
)
