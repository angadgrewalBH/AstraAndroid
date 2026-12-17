package com.astra.android.feature.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.astra.android.data.repository.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(private val settings: SettingsRepository) : ViewModel() {

    val assistantName: StateFlow<String> = settings.observeString(
        SettingsRepository.Keys.ASSISTANT_NAME,
        "Astra"
    ).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), "Astra")

    fun setAssistantName(name: String) {
        viewModelScope.launch {
            settings.putString(SettingsRepository.Keys.ASSISTANT_NAME, name.trim())
        }
    }
}
