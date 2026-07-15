package com.networkX.dianix.features.ippool.presentation.events

sealed interface IpPoolDetailsEvent {
    data class Load(val id: String) : IpPoolDetailsEvent
    data object Refresh : IpPoolDetailsEvent
}
