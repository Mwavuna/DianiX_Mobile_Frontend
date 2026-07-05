package com.networkX.dianix.features.ip.presentation.events

import com.networkX.dianix.features.ip.domain.model.IpStatus

sealed interface AddIpEvent {

    data class IpAddressChanged(
        val value: String
    ) : AddIpEvent

    data class StatusChanged(
        val value: IpStatus
    ) : AddIpEvent

    data class OwnerNameChanged(
        val value: String
    ) : AddIpEvent

    data class SynNumberChanged(
        val value: String
    ) : AddIpEvent

    data class NotesChanged(
        val value: String
    ) : AddIpEvent

    data object Save : AddIpEvent

    data object Reset : AddIpEvent
}