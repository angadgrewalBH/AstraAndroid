package com.astra.android.feature.automation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.astra.android.data.repository.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AutomationViewModel(private val settings: SettingsRepository) : ViewModel() {

    val automationEnabled: StateFlow<Boolean> = settings.observeBool(
        SettingsRepository.Keys.AUTOMATION,
        false
    ).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    fun setEnabled(enabled: Boolean) {
        viewModelScope.launch {
            settings.putBool(SettingsRepository.Keys.AUTOMATION, enabled)
        }
    }
}
