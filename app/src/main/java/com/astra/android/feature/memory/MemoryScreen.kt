package com.astra.android.feature.memory

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.PrivacyTip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.astra.android.app.AstraViewModelFactory
import com.astra.android.app.LocalAppContainer
import com.astra.android.core.ui.components.AstraCard
import com.astra.android.core.ui.components.AstraScreen
import com.astra.android.core.ui.components.SectionHeader
import com.astra.android.core.ui.components.SettingRow
import com.astra.android.core.ui.theme.Dimens
import com.astra.android.core.ui.theme.TextSecondary

@Composable
fun MemoryScreen(
    onBack: () -> Unit,
    viewModel: MemoryViewModel = viewModel(factory = AstraViewModelFactory(LocalAppContainer.current))
) {
    val memoryEnabled by viewModel.memoryEnabled.collectAsState()
    val analyticsEnabled by viewModel.analyticsEnabled.collectAsState()

    AstraScreen(title = "Memory & Privacy", onBack = onBack) {
        SectionHeader("Memory")
        AstraCard {
            SettingRow(
                title = "Remember context",
                subtitle = "Store conversation history on this device.",
                icon = Icons.Rounded.Memory,
                checked = memoryEnabled,
                onCheckedChange = viewModel::setMemoryEnabled
            )
        }
        Spacer(Modifier.height(Dimens.spaceXl))

        SectionHeader("Privacy")
        AstraCard {
            SettingRow(
                title = "Share anonymous analytics",
                subtitle = "Help improve Astra with usage data.",
                icon = Icons.Rounded.PrivacyTip,
                checked = analyticsEnabled,
                onCheckedChange = viewModel::setAnalyticsEnabled
            )
        }
        Spacer(Modifier.height(Dimens.spaceXl))
        Text(
            text = "All memory is stored locally in an encrypted Room database. "
                + "Nothing leaves this device without your explicit consent.",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary
        )
    }
}
