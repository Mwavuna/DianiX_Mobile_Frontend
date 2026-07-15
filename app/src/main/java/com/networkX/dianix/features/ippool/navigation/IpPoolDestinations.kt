package com.networkX.dianix.features.ippool.navigation

import kotlinx.serialization.Serializable

@Serializable
data object IpPoolList

@Serializable
data object AddIpPool

@Serializable
data class IpPoolDetails(val id: String)

@Serializable
data class EditIpPool(val id: String)
