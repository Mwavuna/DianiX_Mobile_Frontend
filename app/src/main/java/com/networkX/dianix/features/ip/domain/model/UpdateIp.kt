package com.networkX.dianix.features.ip.domain.model

data class UpdateIp(
    val ipAddress: String?,
    val status: IpStatus?,
    val ownerName: String?,
    val synNumber: String?,
    val notes: String?
)
