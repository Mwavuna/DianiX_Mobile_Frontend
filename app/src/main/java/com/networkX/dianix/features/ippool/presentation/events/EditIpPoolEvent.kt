package com.networkX.dianix.features.ippool.presentation.events

sealed interface EditIpPoolEvent {
    data class Load(val id: String) : EditIpPoolEvent
    data class NameChanged(val value: String) : EditIpPoolEvent
    data object Update : EditIpPoolEvent
}
