package com.app.integrathlete.di

import android.content.Context
import com.app.integrathlete.entity.SupplementDao
import com.app.integrathlete.network.SupplementApiService
import com.app.integrathlete.repository.SupplementRepository
import com.app.integrathlete.repository.UserPreferencesRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideUserPreferencesRepository(
        @ApplicationContext context: Context
    ): UserPreferencesRepository {
        return UserPreferencesRepository(context)
    }
    
    @Provides
    @Singleton
    fun provideSupplementRepository(
        supplementDao: SupplementDao,
        apiService: SupplementApiService,
        @ApplicationContext context: Context
    ): SupplementRepository {
        return SupplementRepository(supplementDao, apiService, context)
    }
}