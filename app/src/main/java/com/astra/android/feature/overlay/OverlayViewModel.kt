package com.astra.android.feature.overlay

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.astra.android.data.repository.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class OverlayViewModel(private val settings: SettingsRepository) : ViewModel() {

    val overlayEnabled: StateFlow<Boolean> = settings.observeBool(
        SettingsRepository.Keys.FLOATING_OVERLAY,
        false
    ).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    fun setOverlayEnabled(enabled: Boolean) {
        viewModelScope.launch {
            settings.putBool(SettingsRepository.Keys.FLOATING_OVERLAY, enabled)
        }
    }
}
