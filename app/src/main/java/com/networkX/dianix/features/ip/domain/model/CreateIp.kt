package com.networkX.dianix.features.ip.domain.model

data class CreateIp(
    val ipAddress: String,
    val status: IpStatus = IpStatus.UNASSIGNED,
    val ownerName: String?,
    val synNumber: String?,
    val notes: String?
)
