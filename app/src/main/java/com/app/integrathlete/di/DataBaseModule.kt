package com.app.integrathlete.di

import android.content.Context
import androidx.room.Room
import com.app.integrathlete.entity.SupplementDao
import com.app.integrathlete.entity.SupplementDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    
    @Provides
    @Singleton
    fun provideSupplementDatabase(
        @ApplicationContext context: Context
    ): SupplementDatabase {
        return Room.databaseBuilder(
            context,
            SupplementDatabase::class.java,
            "supplement_database"
        ).build()
    }
    
    @Provides
    @Singleton
    fun provideSupplementDao(database: SupplementDatabase): SupplementDao {
        return database.supplementDao()
    }
}
