package com.networkX.dianix.features.ip.presentation.states

import com.networkX.dianix.features.ip.domain.model.Ip
import com.networkX.dianix.features.ip.domain.model.IpStatus

data class IpListUiState(
    val isLoading: Boolean = false,
    val ips: List<Ip> = emptyList(),
    val searchQuery: String = "",
    val selectedStatus: IpStatus? = null,
    val error: String? = null
)