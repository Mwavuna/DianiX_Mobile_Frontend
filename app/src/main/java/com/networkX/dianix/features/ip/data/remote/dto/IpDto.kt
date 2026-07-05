package com.networkX.dianix.features.ip.data.remote.dto

data class IpDto(
    val id: String,
    val ipAddress: String,
    val status: String,
    val ownerName: String?,
    val synNumber: String?,
    val notes: String?,
    val createdAt: String,
    val updatedAt: String
)