package com.networkX.dianix.features.ippool.data.mapper

import com.networkX.dianix.features.ippool.data.remote.dto.IpPoolDto
import com.networkX.dianix.features.ippool.domain.model.IpPool

fun IpPoolDto.toDomain(): IpPool {
    return IpPool(
        id = id,
        name = name,
        networkAddress = networkAddress,
        subnetMask = subnetMask,
        cidr = cidr,
        networkId = networkId,
        broadcastAddress = broadcastAddress,
        firstHost = firstHost,
        lastHost = lastHost,
        usableHosts = usableHosts,
        status = status,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}
