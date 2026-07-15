package com.networkX.dianix.features.ippool.domain.model

data class IpPool(
    val id: String,
    val name: String,
    val networkAddress: String,
    val subnetMask: String,
    val cidr: String,
    val networkId: String,
    val broadcastAddress: String,
    val firstHost: String,
    val lastHost: String,
    val usableHosts: String,
    val status: String,
    val createdAt: String?,
    val updatedAt: String?
)
