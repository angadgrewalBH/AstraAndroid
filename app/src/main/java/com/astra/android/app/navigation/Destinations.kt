package com.astra.android.app.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CenterFocusStrong
import androidx.compose.material.icons.rounded.Cloud
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.PictureInPictureAlt
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Troubleshoot
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * All top-level destinations in the app.
 */
enum class Destination(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val isTopLevel: Boolean = false
) {
    Dashboard("dashboard", "Dashboard", Icons.Rounded.Dashboard, isTopLevel = true),
    Providers("providers", "AI Providers", Icons.Rounded.Cloud),
    Voice("voice", "Voice", Icons.Rounded.Mic),
    Overlay("overlay", "Floating Assistant", Icons.Rounded.PictureInPictureAlt),
    ScreenVision("screenvision", "Screen Vision", Icons.Rounded.CenterFocusStrong),
    Automation("automation", "Automation", Icons.Rounded.Bolt),
    Permissions("permissions", "Permissions", Icons.Rounded.Lock),
    Memory("memory", "Memory & Privacy", Icons.Rounded.Memory),
    Diagnostics("diagnostics", "Connection & Diagnostics", Icons.Rounded.Troubleshoot),
    Settings("settings", "Settings", Icons.Rounded.Settings)
}
