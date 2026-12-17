package com.astra.android.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.astra.android.app.AppContainer
import com.astra.android.app.LocalAppContainer
import com.astra.android.feature.assistant.DashboardScreen
import com.astra.android.feature.automation.AutomationScreen
import com.astra.android.feature.diagnostics.DiagnosticsScreen
import com.astra.android.feature.memory.MemoryScreen
import com.astra.android.feature.overlay.OverlayScreen
import com.astra.android.feature.permissions.PermissionsScreen
import com.astra.android.feature.providers.ProvidersScreen
import com.astra.android.feature.screenvision.ScreenVisionScreen
import com.astra.android.feature.settings.SettingsScreen
import com.astra.android.feature.voice.VoiceScreen

@Composable
fun AstraNavHost(navController: NavHostController, container: AppContainer) {
    CompositionLocalProvider(LocalAppContainer provides container) {
        NavHost(
            navController = navController,
            startDestination = Destination.Dashboard.route
        ) {
            composable(Destination.Dashboard.route) {
                DashboardScreen(onNavigate = { navController.navigate(it.route) })
            }
            composable(Destination.Providers.route) {
                ProvidersScreen(onBack = { navController.popBackStack() })
            }
            composable(Destination.Voice.route) {
                VoiceScreen(onBack = { navController.popBackStack() })
            }
            composable(Destination.Overlay.route) {
                OverlayScreen(onBack = { navController.popBackStack() })
            }
            composable(Destination.ScreenVision.route) {
                ScreenVisionScreen(onBack = { navController.popBackStack() })
            }
            composable(Destination.Automation.route) {
                AutomationScreen(onBack = { navController.popBackStack() })
            }
            composable(Destination.Permissions.route) {
                PermissionsScreen(onBack = { navController.popBackStack() })
            }
            composable(Destination.Memory.route) {
                MemoryScreen(onBack = { navController.popBackStack() })
            }
            composable(Destination.Diagnostics.route) {
                DiagnosticsScreen(onBack = { navController.popBackStack() })
            }
            composable(Destination.Settings.route) {
                SettingsScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}
