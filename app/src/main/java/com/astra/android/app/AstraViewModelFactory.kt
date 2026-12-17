package com.astra.android.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.astra.android.core.ai.GeminiClient
import com.astra.android.feature.assistant.DashboardViewModel
import com.astra.android.feature.automation.AutomationViewModel
import com.astra.android.feature.diagnostics.DiagnosticsViewModel
import com.astra.android.feature.memory.MemoryViewModel
import com.astra.android.feature.overlay.OverlayViewModel
import com.astra.android.feature.permissions.PermissionsViewModel
import com.astra.android.feature.providers.ProvidersViewModel
import com.astra.android.feature.screenvision.ScreenVisionViewModel
import com.astra.android.feature.settings.SettingsViewModel
import com.astra.android.feature.voice.VoiceViewModel

class AstraViewModelFactory(
    private val container: AppContainer
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(DashboardViewModel::class.java) ->
                DashboardViewModel(
                    container.diagnosticsRepository,
                    container.providerRepository,
                    container.settingsRepository,
                    container.geminiClient
                )

            modelClass.isAssignableFrom(ProvidersViewModel::class.java) ->
                ProvidersViewModel(container.providerRepository)

            modelClass.isAssignableFrom(VoiceViewModel::class.java) ->
                VoiceViewModel(container.settingsRepository, container.permissionManager)

            modelClass.isAssignableFrom(OverlayViewModel::class.java) ->
                OverlayViewModel(container.settingsRepository)

            modelClass.isAssignableFrom(ScreenVisionViewModel::class.java) ->
                ScreenVisionViewModel(container.settingsRepository, container.permissionManager)

            modelClass.isAssignableFrom(AutomationViewModel::class.java) ->
                AutomationViewModel(container.settingsRepository)

            modelClass.isAssignableFrom(SettingsViewModel::class.java) ->
                SettingsViewModel(container.settingsRepository)

            modelClass.isAssignableFrom(MemoryViewModel::class.java) ->
                MemoryViewModel(container.settingsRepository)

            modelClass.isAssignableFrom(PermissionsViewModel::class.java) ->
                PermissionsViewModel(container.permissionManager)

            modelClass.isAssignableFrom(DiagnosticsViewModel::class.java) ->
                DiagnosticsViewModel(container.diagnosticsRepository)

            else -> throw IllegalArgumentException("Unknown ViewModel: ${modelClass.name}")
        } as T
    }
}
