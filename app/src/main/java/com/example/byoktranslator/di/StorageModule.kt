package com.example.byoktranslator.di

import android.content.Context
import com.example.byoktranslator.data.local.datastore.SecureApiKeyStorage
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object StorageModule {

    @Provides
    @Singleton
    fun provideSecureApiKeyStorage(
        @ApplicationContext context: Context
    ): SecureApiKeyStorage {
        return SecureApiKeyStorage(context)
    }
}
