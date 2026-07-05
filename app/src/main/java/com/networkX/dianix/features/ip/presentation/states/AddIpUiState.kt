package com.networkX.dianix.features.ip.presentation.states

import com.networkX.dianix.features.ip.domain.model.CreateIp
import com.networkX.dianix.features.ip.domain.model.Ip
import com.networkX.dianix.features.ip.domain.model.IpStatus

data class AddIpUiState(
    val isLoading: Boolean = false,
    val ip: CreateIp = CreateIp(
        ipAddress = "",
        ownerName = "",
        synNumber = "",
        notes = ""
    ),
    val error: String? = null
)