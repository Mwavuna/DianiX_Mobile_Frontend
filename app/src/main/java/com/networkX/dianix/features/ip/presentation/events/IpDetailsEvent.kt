package com.networkX.dianix.features.ip.presentation.events

sealed interface IpDetailsEvent {

    data class Load(
        val id: String
    ) : IpDetailsEvent

    data object  Edit : IpDetailsEvent

    data object Delete: IpDetailsEvent

    data object Refresh : IpDetailsEvent


}