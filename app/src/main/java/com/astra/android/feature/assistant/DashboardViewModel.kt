package com.astra.android.feature.assistant

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.astra.android.data.providers.AiProvider
import com.astra.android.data.repository.AiProviderRepository
import com.astra.android.data.repository.DiagnosticsRepository
import com.astra.android.data.repository.DiagnosticsReport
import com.astra.android.data.repository.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class DashboardViewModel(
    diagnostics: DiagnosticsRepository,
    providers: AiProviderRepository,
    settings: SettingsRepository
) : ViewModel() {

    val report: StateFlow<DiagnosticsReport?> = diagnostics.report.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        null
    )

    val activeProvider: StateFlow<AiProvider?> = providers.observeActive().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        null
    )

    val assistantName: StateFlow<String> = settings.observeString(
        SettingsRepository.Keys.ASSISTANT_NAME,
        "Astra"
    ).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), "Astra")
}
