package com.networkX.dianix.features.ippool.presentation.events

sealed interface AddIpPoolEvent {
    data class NameChanged(val value: String) : AddIpPoolEvent
    data class NetworkAddressChanged(val value: String) : AddIpPoolEvent
    data class SubnetMaskChanged(val value: String) : AddIpPoolEvent
    data object Save : AddIpPoolEvent
}
