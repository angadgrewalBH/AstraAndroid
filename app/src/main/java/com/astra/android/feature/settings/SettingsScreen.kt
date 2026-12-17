package com.astra.android.feature.settings

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.astra.android.app.AstraViewModelFactory
import com.astra.android.app.LocalAppContainer
import com.astra.android.core.ui.components.AstraCard
import com.astra.android.core.ui.components.AstraScreen
import com.astra.android.core.ui.components.PrimaryButton
import com.astra.android.core.ui.components.SectionHeader
import com.astra.android.core.ui.theme.Dimens
import com.astra.android.core.ui.theme.PrimaryViolet
import com.astra.android.core.ui.theme.SurfaceVariantDark
import com.astra.android.core.ui.theme.TextSecondary

@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    viewModel: SettingsViewModel = viewModel(factory = AstraViewModelFactory(LocalAppContainer.current))
) {
    val savedName by viewModel.assistantName.collectAsState()
    var name by remember { mutableStateOf(savedName) }

    AstraScreen(title = "Settings", onBack = onBack) {
        SectionHeader("Assistant")
        AstraCard {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Assistant name") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(Dimens.radiusSm),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = PrimaryViolet,
                    unfocusedBorderColor = SurfaceVariantDark,
                    focusedLabelColor = PrimaryViolet,
                    cursorColor = PrimaryViolet
                )
            )
            Spacer(Modifier.height(Dimens.spaceLg))
            PrimaryButton(
                text = "Save",
                enabled = name.isNotBlank() && name != savedName,
                onClick = { viewModel.setAssistantName(name) }
            )
        }
        Spacer(Modifier.height(Dimens.spaceXl))
        Text(
            text = "The assistant name appears on the dashboard and in conversation.",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary
        )
    }
}
