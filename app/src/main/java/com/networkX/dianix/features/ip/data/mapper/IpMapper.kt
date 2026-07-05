package com.networkX.dianix.features.ip.data.mapper

import com.networkX.dianix.features.ip.data.remote.dto.CreateIpDto
import com.networkX.dianix.features.ip.data.remote.dto.IpDto
import com.networkX.dianix.features.ip.data.remote.dto.UpdateIpDto
import com.networkX.dianix.features.ip.domain.model.CreateIp
import com.networkX.dianix.features.ip.domain.model.Ip
import com.networkX.dianix.features.ip.domain.model.IpStatus
import com.networkX.dianix.features.ip.domain.model.UpdateIp

fun IpDto.toDomain(): Ip {
    return Ip(
        id = id,
        ipAddress = ipAddress,
        status = status.toIpStatus(),
        ownerName = ownerName,
        synNumber = synNumber,
        notes = notes,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun Ip.toDto(): IpDto {
    return IpDto(
        id = id,
        ipAddress = ipAddress,
        status = status.name,
        ownerName = ownerName,
        synNumber = synNumber,
        notes = notes,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun CreateIp.toCreateDto() = CreateIpDto(
    ipAddress = ipAddress,
    status = status.name,
    ownerName = ownerName,
    synNumber = synNumber,
    notes = notes
)

fun UpdateIp.toUpdateDto() = UpdateIpDto(
    ipAddress = ipAddress,
    status = status?.name,
    ownerName = ownerName,
    synNumber = synNumber,
    notes = notes
)
fun String.toIpStatus(): IpStatus =
    runCatching { IpStatus.valueOf(uppercase()) }
        .getOrDefault(IpStatus.UNASSIGNED)