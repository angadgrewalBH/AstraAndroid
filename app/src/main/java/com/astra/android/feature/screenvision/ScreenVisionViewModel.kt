package com.astra.android.feature.screenvision

import android.Manifest
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.astra.android.core.permissions.PermissionManager
import com.astra.android.data.repository.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ScreenVisionViewModel(
    private val settings: SettingsRepository,
    private val permissionManager: PermissionManager
) : ViewModel() {

    val screenVisionEnabled: StateFlow<Boolean> = settings.observeBool(
        SettingsRepository.Keys.SCREEN_VISION,
        false
    ).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    val mediaPermissionGranted: Boolean
        get() = permissionManager.isGranted(Manifest.permission.READ_MEDIA_IMAGES)

    fun setEnabled(enabled: Boolean) {
        viewModelScope.launch {
            settings.putBool(SettingsRepository.Keys.SCREEN_VISION, enabled)
        }
    }
}
