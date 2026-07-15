package com.networkX.dianix.features.ippool.data.remote

import com.networkX.dianix.core.utils.ApiResponse
import com.networkX.dianix.features.ippool.data.remote.dto.IpPoolDto
import retrofit2.http.*

interface IpPoolApi {
    @GET("ip-pools")
    suspend fun getAllIpPools(): ApiResponse<List<IpPoolDto>>

    @GET("ip-pools/{id}")
    suspend fun getIpPoolById(@Path("id") id: String): ApiResponse<IpPoolDto?>

    @POST("ip-pools")
    suspend fun createIpPool(@Body body: Map<String, String>): ApiResponse<IpPoolDto>

    @PATCH("ip-pools/{id}")
    suspend fun updateIpPoolName(@Path("id") id: String, @Body body: Map<String, String>): ApiResponse<IpPoolDto?>

    @POST("ip-pools/{id}/archive")
    suspend fun archiveIpPool(@Path("id") id: String): ApiResponse<Unit>

    @DELETE("ip-pools/{id}")
    suspend fun deleteIpPool(@Path("id") id: String): ApiResponse<Unit>
}
