package com.astra.android.feature.assistant

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowForward
import androidx.compose.material.icons.rounded.SmartToy
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.astra.android.app.AstraViewModelFactory
import com.astra.android.app.LocalAppContainer
import com.astra.android.app.navigation.Destination
import com.astra.android.core.network.ConnectionState
import com.astra.android.core.ui.components.AstraCard
import com.astra.android.core.ui.components.GradientBackground
import com.astra.android.core.ui.components.SectionHeader
import com.astra.android.core.ui.components.StatusChip
import com.astra.android.core.ui.components.StatusTone
import com.astra.android.core.ui.theme.Dimens
import com.astra.android.core.ui.theme.PrimaryViolet
import com.astra.android.core.ui.theme.TextSecondary
import com.astra.android.data.repository.DiagnosticsReport

@Composable
fun DashboardScreen(
    onNavigate: (Destination) -> Unit,
    viewModel: DashboardViewModel = viewModel(factory = AstraViewModelFactory(LocalAppContainer.current))
) {
    val report = viewModel.report.collectAsState().value
    val activeProvider = viewModel.activeProvider.collectAsState().value
    val assistantName = viewModel.assistantName.collectAsState().value

    GradientBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = Dimens.spaceXl, vertical = Dimens.spaceXl)
        ) {
            DashboardHeader(assistantName, report)
            Spacer(Modifier.height(Dimens.spaceXl))

            // Active provider card
            AstraCard {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(Dimens.spaceLg)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.SmartToy,
                        contentDescription = null,
                        tint = PrimaryViolet,
                        modifier = Modifier.size(28.dp)
                    )
                    Column(Modifier.weight(1f)) {
                        Text(
                            text = "Active model provider",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary
                        )
                        Text(
                            text = activeProvider?.name ?: "None configured",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    StatusChip(
                        text = if (activeProvider != null) "Active" else "Setup",
                        tone = if (activeProvider != null) StatusTone.Success else StatusTone.Warning
                    )
                }
            }
            Spacer(Modifier.height(Dimens.spaceXl))

            SectionHeader("Modules")
            val modules = Destination.entries.filterNot { it.isTopLevel }
            modules.forEach { destination ->
                ModuleCard(destination) { onNavigate(destination) }
                Spacer(Modifier.height(Dimens.spaceMd))
            }
            Spacer(Modifier.height(Dimens.spaceXl))
        }
    }
}

@Composable
private fun DashboardHeader(assistantName: String, report: DiagnosticsReport?) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(
                text = assistantName,
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.onBackground,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "Your private on-device assistant",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }
        val (tone, label) = when (report?.connectionState) {
            ConnectionState.Online -> StatusTone.Success to "Online"
            ConnectionState.Offline -> StatusTone.Error to "Offline"
            else -> StatusTone.Neutral to "…"
        }
        StatusChip(text = label, tone = tone)
    }
}

@Composable
private fun ModuleCard(destination: Destination, onClick: () -> Unit) {
    AstraCard(
        modifier = Modifier.clickable(onClick = onClick),
        contentPadding = Dimens.spaceLg
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Dimens.spaceLg)
        ) {
            Icon(
                imageVector = destination.icon,
                contentDescription = null,
                tint = PrimaryViolet,
                modifier = Modifier.size(24.dp)
            )
            Text(
                text = destination.label,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Medium
            )
            Icon(
                imageVector = Icons.Rounded.ArrowForward,
                contentDescription = null,
                tint = TextSecondary,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}
