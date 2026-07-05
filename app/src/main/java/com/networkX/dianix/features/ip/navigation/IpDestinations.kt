package com.networkX.dianix.features.ip.navigation

import kotlinx.serialization.Serializable

@Serializable
data object IpList

@Serializable
data object AddIp

@Serializable
data class IpDetails(
    val id: String
)

@Serializable
data class EditIp(
    val id: String
)