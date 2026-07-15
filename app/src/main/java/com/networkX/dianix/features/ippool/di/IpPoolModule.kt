package com.networkX.dianix.features.ippool.di

import com.networkX.dianix.features.ippool.data.remote.IpPoolApi
import com.networkX.dianix.features.ippool.data.repository.IpPoolRepositoryImpl
import com.networkX.dianix.features.ippool.domain.repository.IpPoolRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class IpPoolModule {

    @Binds
    @Singleton
    abstract fun bindsIpPoolRepository(
        impl: IpPoolRepositoryImpl
    ): IpPoolRepository

    companion object {
        @Provides
        @Singleton
        fun providesIpPoolApi(retrofit: Retrofit): IpPoolApi =
            retrofit.create(IpPoolApi::class.java)
    }
}
