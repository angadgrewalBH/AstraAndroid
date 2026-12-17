package com.astra.android.data.repository

import android.os.Build
import com.astra.android.core.network.ConnectionState
import com.astra.android.core.network.ConnectivityObserver
import com.astra.android.core.permissions.Permissions
import com.astra.android.core.permissions.PermissionManager
import com.astra.android.data.providers.AiProvider
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine

/**
 * An immutable snapshot of the assistant's health.
 */
data class DiagnosticsReport(
    val connectionState: ConnectionState,
    val activeProvider: AiProvider?,
    val providerCount: Int,
    val grantedPermissions: Int,
    val totalPermissions: Int,
    val sdkInt: Int,
    val manufacturer: String,
    val model: String,
    val isEmulator: Boolean
)

/**
 * Aggregates connectivity, provider and permission state into a live report.
 */
class DiagnosticsRepository(
    private val connectivity: ConnectivityObserver,
    private val providers: AiProviderRepository,
    private val permissionManager: PermissionManager
) {

    val report: Flow<DiagnosticsReport> = combine(
        connectivity.state,
        providers.observeAll(),
        providers.observeActive()
    ) { connection, allProviders, active ->
        DiagnosticsReport(
            connectionState = connection,
            activeProvider = active,
            providerCount = allProviders.size,
            grantedPermissions = permissionManager.grantedCount(Permissions.ALL),
            totalPermissions = Permissions.ALL.size,
            sdkInt = Build.VERSION.SDK_INT,
            manufacturer = Build.MANUFACTURER,
            model = Build.MODEL,
            isEmulator = Build.FINGERPRINT.startsWith("generic")
                || Build.FINGERPRINT.contains("emulator")
                || Build.MODEL.contains("Emulator")
        )
    }
}
