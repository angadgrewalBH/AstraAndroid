package com.astra.android.data.repository

import com.astra.android.core.database.dao.SettingDao
import com.astra.android.core.database.entity.SettingEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * Typed access to persisted app settings.
 */
class SettingsRepository(private val dao: SettingDao) {

    object Keys {
        const val ASSISTANT_NAME = "assistant_name"
        const val FLOATING_OVERLAY = "floating_overlay_enabled"
        const val VOICE_WAKE_WORD = "voice_wake_word_enabled"
        const val SCREEN_VISION = "screen_vision_enabled"
        const val AUTOMATION = "automation_enabled"
        const val MEMORY_ENABLED = "memory_enabled"
        const val PRIVACY_ANALYTICS = "privacy_analytics_enabled"
    }

    fun observeBool(key: String, default: Boolean): Flow<Boolean> =
        dao.observe(key).map { it?.value?.toBoolean() ?: default }

    fun observeString(key: String, default: String): Flow<String> =
        dao.observe(key).map { it?.value ?: default }

    suspend fun putBool(key: String, value: Boolean) {
        dao.put(SettingEntity(key, value.toString()))
    }

    suspend fun putString(key: String, value: String) {
        dao.put(SettingEntity(key, value))
    }
}
