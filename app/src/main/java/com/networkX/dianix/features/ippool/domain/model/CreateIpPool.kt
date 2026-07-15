package com.networkX.dianix.features.ippool.domain.model

data class CreateIpPool(
    val name: String,
    val networkAddress: String,
    val subnetMask: String
)
