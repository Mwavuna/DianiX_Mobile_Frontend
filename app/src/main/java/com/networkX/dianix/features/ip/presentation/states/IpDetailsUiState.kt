package com.networkX.dianix.features.ip.presentation.states

import com.networkX.dianix.features.ip.domain.model.Ip

data class IpDetailsUiState(
    val isLoading: Boolean = false,
    val ip: Ip? = null,
    val error: String? = null
)