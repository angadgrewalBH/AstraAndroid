package com.astra.android.feature.diagnostics

import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.viewmodel.compose.viewModel
import com.astra.android.app.AstraViewModelFactory
import com.astra.android.app.LocalAppContainer
import com.astra.android.core.network.ConnectionState
import com.astra.android.core.ui.components.AstraCard
import com.astra.android.core.ui.components.AstraScreen
import com.astra.android.core.ui.components.SectionHeader
import com.astra.android.core.ui.components.StatusChip
import com.astra.android.core.ui.components.StatusTone
import com.astra.android.core.ui.theme.Dimens
import com.astra.android.core.ui.theme.TextSecondary
import com.astra.android.data.repository.DiagnosticsReport

@Composable
fun DiagnosticsScreen(
    onBack: () -> Unit,
    viewModel: DiagnosticsViewModel = viewModel(factory = AstraViewModelFactory(LocalAppContainer.current))
) {
    val report = viewModel.report.collectAsState().value

    AstraScreen(title = "Connection & Diagnostics", onBack = onBack) {
        SectionHeader("Status")
        AstraCard {
            ReportRow(
                label = "Network",
                value = when (report?.connectionState) {
                    ConnectionState.Online -> "Online"
                    ConnectionState.Offline -> "Offline"
                    else -> "Unknown"
                },
                tone = when (report?.connectionState) {
                    ConnectionState.Online -> StatusTone.Success
                    ConnectionState.Offline -> StatusTone.Error
                    else -> StatusTone.Neutral
                }
            )
            ReportRow(
                label = "Active provider",
                value = report?.activeProvider?.name ?: "None configured",
                tone = if (report?.activeProvider != null) StatusTone.Success else StatusTone.Warning
            )
            ReportRow(
                label = "Providers configured",
                value = "${report?.providerCount ?: 0}",
                tone = StatusTone.Neutral
            )
            ReportRow(
                label = "Permissions granted",
                value = "${report?.grantedPermissions ?: 0} / ${report?.totalPermissions ?: 0}",
                tone = if ((report?.grantedPermissions ?: 0) == (report?.totalPermissions ?: 0))
                    StatusTone.Success else StatusTone.Warning
            )
        }
        Spacer(Modifier.height(Dimens.spaceXl))

        SectionHeader("Device")
        AstraCard {
            ReportRow("Android SDK", "API ${report?.sdkInt ?: "—"}", StatusTone.Neutral)
            ReportRow("Manufacturer", report?.manufacturer ?: "—", StatusTone.Neutral)
            ReportRow("Model", report?.model ?: "—", StatusTone.Neutral)
            ReportRow(
                "Environment",
                if (report?.isEmulator == true) "Emulator" else "Physical device",
                StatusTone.Neutral
            )
        }
        Spacer(Modifier.height(Dimens.spaceXl))
    }
}

@Composable
private fun ReportRow(label: String, value: String, tone: StatusTone) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = Dimens.spaceMd),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Dimens.spaceLg)
    ) {
        Text(
            text = label,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary
        )
        StatusChip(text = value, tone = tone)
    }
}
