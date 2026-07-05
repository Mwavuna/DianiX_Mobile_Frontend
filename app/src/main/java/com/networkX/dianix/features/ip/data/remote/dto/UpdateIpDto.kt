package com.networkX.dianix.features.ip.data.remote.dto


data class UpdateIpDto(
    val ipAddress: String?,
    val status: String?,
    val ownerName: String?,
    val synNumber: String?,
    val notes: String?
)