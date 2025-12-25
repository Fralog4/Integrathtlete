package com.app.integrathlete.entity

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

/**
 * Room Database per IntegrAthlete
 * Versione 1 - include tabella supplements
 */
@Database(
    entities = [SupplementEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class SupplementDatabase : RoomDatabase() {
    abstract fun supplementDao(): SupplementDao
}
