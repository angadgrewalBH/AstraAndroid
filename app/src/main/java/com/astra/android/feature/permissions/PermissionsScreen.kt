package com.astra.android.feature.permissions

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
import androidx.compose.material.icons.rounded.Image
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.viewmodel.compose.viewModel
import com.astra.android.app.AstraViewModelFactory
import com.astra.android.app.LocalAppContainer
import com.astra.android.core.ui.components.AstraCard
import com.astra.android.core.ui.components.AstraScreen
import com.astra.android.core.ui.components.PrimaryButton
import com.astra.android.core.ui.components.SectionHeader
import com.astra.android.core.ui.components.StatusChip
import com.astra.android.core.ui.components.StatusTone
import com.astra.android.core.ui.theme.Dimens
import com.astra.android.core.ui.theme.TextSecondary

private data class PermissionItem(
    val label: String,
    val description: String,
    val permission: String,
    val icon: ImageVector
)

private val permissionItems = listOf(
    PermissionItem("Microphone", "Capture your voice", Manifest.permission.RECORD_AUDIO, Icons.Rounded.Mic),
    PermissionItem("Notifications", "Assistant alerts", Manifest.permission.POST_NOTIFICATIONS, Icons.Rounded.Notifications),
    PermissionItem("Media library", "Read images for vision", Manifest.permission.READ_MEDIA_IMAGES, Icons.Rounded.Image)
)

@Composable
fun PermissionsScreen(
    onBack: () -> Unit,
    viewModel: PermissionsViewModel = viewModel(factory = AstraViewModelFactory(LocalAppContainer.current))
) {
    // A simple refresh counter so status updates after returning from the
    // permission dialog.
    var refresh by remember { mutableIntStateOf(0) }

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { refresh++ }

    AstraScreen(title = "Permissions", onBack = onBack) {
        SectionHeader(
            "Runtime permissions",
            subtitle = "Manage what Astra can access on this device."
        )
        permissionItems.forEach { item ->
            val granted = viewModel.isGranted(item.permission)
            AstraCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(Dimens.spaceLg)
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            text = item.label,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = item.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                    }
                    StatusChip(
                        text = if (granted) "Granted" else "Denied",
                        tone = if (granted) StatusTone.Success else StatusTone.Warning
                    )
                }
                Spacer(Modifier.height(Dimens.spaceLg))
                PrimaryButton(
                    text = if (granted) "Granted" else "Allow",
                    enabled = !granted,
                    onClick = { launcher.launch(item.permission) }
                )
            }
            Spacer(Modifier.height(Dimens.spaceLg))
        }
        Spacer(Modifier.height(Dimens.spaceXl))
    }
}
