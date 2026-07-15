package com.networkX.dianix.features.ippool.data.repository

import com.networkX.dianix.features.ippool.data.mapper.toDomain
import com.networkX.dianix.features.ippool.data.remote.IpPoolApi
import com.networkX.dianix.features.ippool.domain.model.CreateIpPool
import com.networkX.dianix.features.ippool.domain.model.IpPool
import com.networkX.dianix.features.ippool.domain.repository.IpPoolRepository
import javax.inject.Inject

class IpPoolRepositoryImpl @Inject constructor(
    private val api: IpPoolApi
) : IpPoolRepository {
    override suspend fun getAllIpPools(): List<IpPool> =
        api.getAllIpPools().data?.map { it.toDomain() } ?: emptyList()

    override suspend fun getIpPoolById(id: String): IpPool? =
        api.getIpPoolById(id).data?.toDomain()

    override suspend fun createIpPool(pool: CreateIpPool): IpPool =
        api.createIpPool(mapOf(
            "name" to pool.name,
            "networkAddress" to pool.networkAddress,
            "subnetMask" to pool.subnetMask
        )).data!!.toDomain()

    override suspend fun updateIpPoolName(id: String, name: String): IpPool? =
        api.updateIpPoolName(id, mapOf("name" to name)).data?.toDomain()

    override suspend fun archiveIpPool(id: String): Boolean =
        api.archiveIpPool(id).success

    override suspend fun deleteIpPool(id: String): Boolean =
        api.deleteIpPool(id).success
}
