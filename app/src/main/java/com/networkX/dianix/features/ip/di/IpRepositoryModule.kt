package com.networkX.dianix.features.ip.di

import com.networkX.dianix.features.ip.data.remote.IpApi
import com.networkX.dianix.features.ip.data.repository.IpRepositoryImpl
import com.networkX.dianix.features.ip.domain.repository.IpRepository
import dagger.Binds
import dagger.Module
import javax.inject.Singleton
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class IpRepositoryModule {
    @Binds
    @Singleton
    abstract fun bindsIpRepository(
        impl: IpRepositoryImpl
    ): IpRepository
}