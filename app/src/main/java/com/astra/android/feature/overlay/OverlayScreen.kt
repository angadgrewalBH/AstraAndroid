package com.astra.android.feature.overlay

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PictureInPictureAlt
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
fun OverlayScreen(
    onBack: () -> Unit,
    viewModel: OverlayViewModel = viewModel(factory = AstraViewModelFactory(LocalAppContainer.current))
) {
    val overlayEnabled by viewModel.overlayEnabled.collectAsState()

    AstraScreen(title = "Floating Assistant", onBack = onBack) {
        SectionHeader(
            "Overlay",
            subtitle = "A small floating bubble that stays above other apps."
        )
        AstraCard {
            SettingRow(
                title = "Enable floating assistant",
                subtitle = "Show the assistant bubble over other apps.",
                icon = Icons.Rounded.PictureInPictureAlt,
                checked = overlayEnabled,
                onCheckedChange = viewModel::setOverlayEnabled
            )
        }
        Spacer(Modifier.height(Dimens.spaceXl))
        Text(
            text = "Requires the 'Display over other apps' permission. "
                + "This will be wired to a foreground overlay service in a later milestone.",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary
        )
    }
}
