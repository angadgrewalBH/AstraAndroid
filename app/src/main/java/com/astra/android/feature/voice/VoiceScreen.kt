package com.astra.android.feature.voice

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
import androidx.compose.material.icons.rounded.Mic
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
fun VoiceScreen(
    onBack: () -> Unit,
    viewModel: VoiceViewModel = viewModel(factory = AstraViewModelFactory(LocalAppContainer.current))
) {
    val wakeWord by viewModel.wakeWordEnabled.collectAsState()
    val micGranted = viewModel.micGranted

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { /* state refreshes on next recomposition */ }

    AstraScreen(title = "Voice", onBack = onBack) {
        SectionHeader("Wake word")
        AstraCard {
            SettingRow(
                title = "Voice activation",
                subtitle = "Listen for a wake word while the assistant runs.",
                icon = Icons.Rounded.Mic,
                checked = wakeWord,
                onCheckedChange = viewModel::setWakeWord
            )
        }
        Spacer(Modifier.height(Dimens.spaceXl))

        SectionHeader("Microphone")
        AstraCard {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(Dimens.spaceLg)
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        text = "Microphone access",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = "Required for capturing your voice.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
                StatusChip(
                    text = if (micGranted) "Granted" else "Denied",
                    tone = if (micGranted) StatusTone.Success else StatusTone.Warning
                )
            }
            Spacer(Modifier.height(Dimens.spaceLg))
            PrimaryButton(
                text = if (micGranted) "Permission granted" else "Allow microphone",
                enabled = !micGranted,
                onClick = { permissionLauncher.launch(Manifest.permission.RECORD_AUDIO) }
            )
        }
        Spacer(Modifier.height(Dimens.spaceXl))
    }
}
