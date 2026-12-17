package com.astra.android.feature.voice

import android.Manifest
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.astra.android.core.permissions.PermissionManager
import com.astra.android.data.repository.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class VoiceViewModel(
    private val settings: SettingsRepository,
    private val permissionManager: PermissionManager
) : ViewModel() {

    val wakeWordEnabled: StateFlow<Boolean> = settings.observeBool(
        SettingsRepository.Keys.VOICE_WAKE_WORD,
        false
    ).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    val micGranted: Boolean
        get() = permissionManager.isGranted(Manifest.permission.RECORD_AUDIO)

    fun setWakeWord(enabled: Boolean) {
        viewModelScope.launch {
            settings.putBool(SettingsRepository.Keys.VOICE_WAKE_WORD, enabled)
        }
    }
}
