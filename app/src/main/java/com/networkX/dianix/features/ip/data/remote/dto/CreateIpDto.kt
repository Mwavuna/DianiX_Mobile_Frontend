package com.networkX.dianix.features.ip.data.remote.dto


data class CreateIpDto(
    val ipAddress: String,
    val status: String = "UNASSIGNED",
    val ownerName: String?,
    val synNumber: String?,
    val notes: String?
)