package com.astra.android.core.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.astra.android.core.database.dao.ProviderDao
import com.astra.android.core.database.dao.SettingDao
import com.astra.android.core.database.entity.ProviderEntity
import com.astra.android.core.database.entity.SettingEntity

@Database(
    entities = [ProviderEntity::class, SettingEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AstraDatabase : RoomDatabase() {

    abstract fun providerDao(): ProviderDao
    abstract fun settingDao(): SettingDao

    companion object {
        const val NAME = "astra.db"

        @Volatile
        private var instance: AstraDatabase? = null

        fun getInstance(context: Context): AstraDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    AstraDatabase::class.java,
                    NAME
                ).build().also { instance = it }
            }
        }
    }
}
