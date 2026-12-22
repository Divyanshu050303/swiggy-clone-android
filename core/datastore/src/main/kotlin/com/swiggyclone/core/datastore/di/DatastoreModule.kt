package com.swiggyclone.core.datastore.di

import com.swiggyclone.core.datastore.SecureTokenStorage
import com.swiggyclone.core.security.authentication.TokenStore
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal abstract class DatastoreModule {
    @Binds
    abstract fun tokenStore(impl: SecureTokenStorage): TokenStore
}
