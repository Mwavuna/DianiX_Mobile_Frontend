package com.networkX.dianix.features.ip.data.remote

import com.networkX.dianix.core.utils.ApiResponse
import com.networkX.dianix.features.ip.data.remote.dto.CreateIpDto
import com.networkX.dianix.features.ip.data.remote.dto.IpDto
import com.networkX.dianix.features.ip.data.remote.dto.UpdateIpDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface IpApi {

    @GET("ips")
    suspend fun getAllIps(): ApiResponse<List<IpDto>>
    @GET("ips/{id}")
    suspend fun getIpById(
        @Path("id") id: String
    ): IpDto?

    @GET("ips/address/{ipAddress}")
    suspend fun getIpByAddress(
        @Path("ipAddress") ipAddress: String
    ): IpDto?

    @GET("ips/status/{status}")
    suspend fun getIpsByStatus(
        @Path("status") status: String
    ): List<IpDto>

    @GET("ips/search")
    suspend fun searchIps(
        @Query("q") query: String
    ): List<IpDto>

    @POST("ips")
    suspend fun createIp(
        @Body body: CreateIpDto
    ): IpDto

    @PATCH("ips/{id}")
    suspend fun updateIp(
        @Path("id") id: String,
        @Body body: UpdateIpDto
    ): IpDto?

    @DELETE("ips/{id}")
    suspend fun deleteIp(
        @Path("id") id: String
    ): Boolean
}