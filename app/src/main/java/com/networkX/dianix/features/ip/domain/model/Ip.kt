package com.networkX.dianix.features.ip.domain.model

data class Ip(
    val id: String,
    val ipAddress: String,
    val status: IpStatus,
    val ownerName: String?,
    val synNumber: String?,
    val notes: String?,
    val createdAt: String,
    val updatedAt: String
)

enum class IpStatus {
    ASSIGNED,
    UNASSIGNED
}