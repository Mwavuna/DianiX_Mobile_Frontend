package com.networkX.dianix.features.ip.presentation.events

import com.networkX.dianix.features.ip.domain.model.IpStatus

sealed interface IpListEvent {

    data object Load : IpListEvent

    data object Refresh : IpListEvent

    data class Search(
        val query: String
    ) : IpListEvent


    data class Edit(
        val id: String
    ) : IpListEvent

    data class Delete(
        val id: String
    ) : IpListEvent

    data class FilterByStatus(
        val status: IpStatus?
    ) : IpListEvent

    data object AddClicked: IpListEvent
}