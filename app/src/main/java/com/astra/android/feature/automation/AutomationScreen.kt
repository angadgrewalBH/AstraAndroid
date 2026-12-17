package com.astra.android.feature.automation

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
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
fun AutomationScreen(
    onBack: () -> Unit,
    viewModel: AutomationViewModel = viewModel(factory = AstraViewModelFactory(LocalAppContainer.current))
) {
    val enabled by viewModel.automationEnabled.collectAsState()

    AstraScreen(title = "Automation", onBack = onBack) {
        SectionHeader(
            "Automation",
            subtitle = "Let the assistant perform actions on your behalf."
        )
        AstraCard {
            SettingRow(
                title = "Enable automation",
                subtitle = "Allow the assistant to trigger system actions.",
                icon = Icons.Rounded.Bolt,
                checked = enabled,
                onCheckedChange = viewModel::setEnabled
            )
        }
        Spacer(Modifier.height(Dimens.spaceXl))
        Text(
            text = "Automation actions (notifications, shortcuts, intents) will be "
                + "implemented in a later milestone. This toggle stores your preference.",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary
        )
    }
}
