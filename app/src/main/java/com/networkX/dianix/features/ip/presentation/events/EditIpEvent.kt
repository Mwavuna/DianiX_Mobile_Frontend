package com.networkX.dianix.features.ip.presentation.events

import com.networkX.dianix.features.ip.domain.model.IpStatus

sealed interface EditIpEvent {

    data class Load(
        val id: String
    ) : EditIpEvent

    data class IpAddressChanged(
        val value: String
    ) : EditIpEvent

    data class StatusChanged(
        val value: IpStatus
    ) : EditIpEvent

    data class OwnerNameChanged(
        val value: String
    ) : EditIpEvent

    data class SynNumberChanged(
        val value: String
    ) : EditIpEvent

    data class NotesChanged(
        val value: String
    ) : EditIpEvent

    data object Update : EditIpEvent
}