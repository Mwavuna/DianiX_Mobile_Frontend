package com.networkX.dianix.features.ip.presentation.states

import com.networkX.dianix.features.ip.domain.model.Ip
import com.networkX.dianix.features.ip.domain.model.IpStatus
import com.networkX.dianix.features.ip.domain.model.UpdateIp

data class EditIpUiState(
    val isLoading: Boolean = false,
    val id : String="",
    val ip: UpdateIp? = UpdateIp(
        ipAddress = "",
        status = IpStatus.UNASSIGNED,
        ownerName = "",
        synNumber = "",
        notes = ""
    ),
    val error: String? = null
)