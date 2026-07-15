package com.networkX.dianix.features.ippool.presentation.events

sealed interface IpPoolListEvent {
    data object Load : IpPoolListEvent
    data object Refresh : IpPoolListEvent
    data class Delete(val id: String) : IpPoolListEvent
    data class Archive(val id: String) : IpPoolListEvent
    data object AddClicked : IpPoolListEvent
    data class Clicked(val id: String) : IpPoolListEvent
}
