package com.astra.android.app

import com.astra.android.core.ai.GeminiClient
import android.content.Context
import com.astra.android.core.database.AstraDatabase
import com.astra.android.core.network.ConnectivityObserver
import com.astra.android.core.network.NetworkMonitor
import com.astra.android.core.permissions.PermissionManager
import com.astra.android.data.repository.AiProviderRepository
import com.astra.android.data.repository.DiagnosticsRepository
import com.astra.android.data.repository.SettingsRepository
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf

/**
 * Manual, maintainable dependency container (composition root).
 * All long-lived dependencies are created here and shared via CompositionLocal.
 */
class AppContainer(context: Context) {

    private val database = AstraDatabase.getInstance(context)

    val connectivityObserver: ConnectivityObserver = NetworkMonitor(context)
    val permissionManager = PermissionManager(context)
val geminiClient = GeminiClient()

    val providerRepository = AiProviderRepository(database.providerDao())
    val settingsRepository = SettingsRepository(database.settingDao())
    val diagnosticsRepository =
        DiagnosticsRepository(connectivityObserver, providerRepository, permissionManager)
}

val LocalAppContainer = staticCompositionLocalOf<AppContainer> {
    error("AppContainer not provided")
}

@Composable
fun rememberAppContainer(): AppContainer = LocalAppContainer.current
