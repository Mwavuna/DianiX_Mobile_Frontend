package com.networkX.dianix.features.ip.di

import com.networkX.dianix.features.ip.data.remote.IpApi
import com.networkX.dianix.features.ip.data.repository.IpRepositoryImpl
import com.networkX.dianix.features.ip.domain.repository.IpRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object IpApiModule {
    @Provides
    @Singleton
    fun providesIpApi(
        retrofit: Retrofit
    ): IpApi =
        retrofit.create(IpApi::class.java)

}