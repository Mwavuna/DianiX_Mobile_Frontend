package com.networkX.dianix.features.ip.domain.repository

import com.networkX.dianix.features.ip.domain.model.CreateIp
import com.networkX.dianix.features.ip.domain.model.Ip
import com.networkX.dianix.features.ip.domain.model.IpStatus
import com.networkX.dianix.features.ip.domain.model.UpdateIp

interface IpRepository {

    suspend fun getAllIps(): List<Ip>

    suspend fun getIpById(id: String): Ip?

    suspend fun getIpByAddress(ipAddress: String): Ip?

    suspend fun getIpsByStatus(status: IpStatus): List<Ip>

    suspend fun searchIps(query: String): List<Ip>

    suspend fun createIp(ip: CreateIp): Ip

    suspend fun updateIp(
        id: String,
        ip: UpdateIp
    ): Ip?

    suspend fun deleteIp(id: String): Boolean
}