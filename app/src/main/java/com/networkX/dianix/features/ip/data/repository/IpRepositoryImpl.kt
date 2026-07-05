package com.networkX.dianix.features.ip.data.repository

import com.networkX.dianix.features.ip.data.mapper.toCreateDto
import com.networkX.dianix.features.ip.data.mapper.toDomain
import com.networkX.dianix.features.ip.data.mapper.toDto
import com.networkX.dianix.features.ip.data.mapper.toUpdateDto
import com.networkX.dianix.features.ip.data.remote.IpApi
import com.networkX.dianix.features.ip.domain.model.CreateIp
import com.networkX.dianix.features.ip.domain.model.Ip
import com.networkX.dianix.features.ip.domain.model.IpStatus
import com.networkX.dianix.features.ip.domain.model.UpdateIp
import com.networkX.dianix.features.ip.domain.repository.IpRepository
import javax.inject.Inject

class IpRepositoryImpl @Inject constructor(
    private val api: IpApi
) : IpRepository {

    override suspend fun getAllIps(): List<Ip> {
        return api.getAllIps().data.map{it.toDomain()}
    }
    override suspend fun getIpById(id: String): Ip? =
        api.getIpById(id)?.toDomain()

    override suspend fun getIpByAddress(ipAddress: String): Ip? =
        api.getIpByAddress(ipAddress)?.toDomain()

    override suspend fun getIpsByStatus(status: IpStatus): List<Ip> =
        api.getIpsByStatus(status.name).map { it.toDomain() }

    override suspend fun searchIps(query: String): List<Ip> =
        api.searchIps(query).map { it.toDomain() }

    override suspend fun createIp(ip: CreateIp): Ip =
        api.createIp(ip.toCreateDto()).toDomain()

    override suspend fun updateIp(
        id: String,
        ip: UpdateIp
    ): Ip? =
        api.updateIp(id, ip.toUpdateDto())?.toDomain()

    override suspend fun deleteIp(id: String): Boolean =
        api.deleteIp(id)
}