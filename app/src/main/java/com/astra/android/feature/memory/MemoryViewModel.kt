package com.astra.android.feature.memory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.astra.android.data.repository.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MemoryViewModel(private val settings: SettingsRepository) : ViewModel() {

    val memoryEnabled: StateFlow<Boolean> = settings.observeBool(
        SettingsRepository.Keys.MEMORY_ENABLED,
        true
    ).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), true)

    val analyticsEnabled: StateFlow<Boolean> = settings.observeBool(
        SettingsRepository.Keys.PRIVACY_ANALYTICS,
        false
    ).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    fun setMemoryEnabled(enabled: Boolean) {
        viewModelScope.launch {
            settings.putBool(SettingsRepository.Keys.MEMORY_ENABLED, enabled)
        }
    }

    fun setAnalyticsEnabled(enabled: Boolean) {
        viewModelScope.launch {
            settings.putBool(SettingsRepository.Keys.PRIVACY_ANALYTICS, enabled)
        }
    }
}
