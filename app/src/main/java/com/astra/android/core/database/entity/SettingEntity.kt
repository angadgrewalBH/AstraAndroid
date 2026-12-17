package com.astra.android.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * A generic key/value preference persisted in Room.
 */
@Entity(tableName = "settings")
data class SettingEntity(
    @PrimaryKey val key: String,
    val value: String
)
