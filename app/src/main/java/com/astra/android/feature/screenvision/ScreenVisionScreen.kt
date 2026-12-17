package com.astra.android.feature.screenvision

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CenterFocusStrong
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
import com.astra.android.core.ui.components.AstraCard
import com.astra.android.core.ui.components.AstraScreen
import com.astra.android.core.ui.components.PrimaryButton
import com.astra.android.core.ui.components.SectionHeader
import com.astra.android.core.ui.components.SettingRow
import com.astra.android.core.ui.components.StatusChip
import com.astra.android.core.ui.components.StatusTone
import com.astra.android.core.ui.theme.Dimens
import com.astra.android.core.ui.theme.TextSecondary

@Composable
fun ScreenVisionScreen(
    onBack: () -> Unit,
    viewModel: ScreenVisionViewModel = viewModel(factory = AstraViewModelFactory(LocalAppContainer.current))
) {
    val enabled by viewModel.screenVisionEnabled.collectAsState()
    val mediaGranted = viewModel.mediaPermissionGranted

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { }

    AstraScreen(title = "Screen Vision", onBack = onBack) {
        SectionHeader(
            "Screen Vision",
            subtitle = "Let the assistant read and understand what's on your screen."
        )
        AstraCard {
            SettingRow(
                title = "Enable screen vision",
                subtitle = "Analyze visible content to answer questions.",
                icon = Icons.Rounded.CenterFocusStrong,
                checked = enabled,
                onCheckedChange = viewModel::setEnabled
            )
        }
        Spacer(Modifier.height(Dimens.spaceXl))

        SectionHeader("Media access")
        AstraCard {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(Dimens.spaceLg)
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        text = "Media library",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = "Allows reading images for vision tasks.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
                StatusChip(
                    text = if (mediaGranted) "Granted" else "Denied",
                    tone = if (mediaGranted) StatusTone.Success else StatusTone.Warning
                )
            }
            Spacer(Modifier.height(Dimens.spaceLg))
            PrimaryButton(
                text = if (mediaGranted) "Permission granted" else "Allow media access",
                enabled = !mediaGranted,
                onClick = { permissionLauncher.launch(Manifest.permission.READ_MEDIA_IMAGES) }
            )
        }
        Spacer(Modifier.height(Dimens.spaceXl))
    }
}
