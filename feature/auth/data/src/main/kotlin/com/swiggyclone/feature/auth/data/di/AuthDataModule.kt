package com.swiggyclone.feature.auth.data.di

import com.swiggyclone.feature.auth.api.domain.repository.AuthRepository
import com.swiggyclone.feature.auth.data.fake.FakeAuthRemoteDataSource
import com.swiggyclone.feature.auth.data.remote.AuthRemoteDataSource
import com.swiggyclone.feature.auth.data.repository.AuthRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class AuthDataModule {

    @Binds
    abstract fun authRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds
    abstract fun authRemoteDataSource(impl: FakeAuthRemoteDataSource): AuthRemoteDataSource
}
