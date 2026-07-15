package com.networkX.dianix.features.ippool.domain.repository

import com.networkX.dianix.features.ippool.domain.model.CreateIpPool
import com.networkX.dianix.features.ippool.domain.model.IpPool

interface IpPoolRepository {
    suspend fun getAllIpPools(): List<IpPool>
    suspend fun getIpPoolById(id: String): IpPool?
    suspend fun createIpPool(pool: CreateIpPool): IpPool
    suspend fun updateIpPoolName(id: String, name: String): IpPool?
    suspend fun archiveIpPool(id: String): Boolean
    suspend fun deleteIpPool(id: String): Boolean
}
