package com.astra.android.feature.providers

import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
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
import com.astra.android.data.providers.AiProvider
import com.astra.android.data.providers.AiProviderRegistry
import com.astra.android.data.providers.ProviderType

private data class ProviderDraft(var baseUrl: String, var apiKey: String)

@Composable
fun ProvidersScreen(
    onBack: () -> Unit,
    viewModel: ProvidersViewModel = viewModel(factory = AstraViewModelFactory(LocalAppContainer.current))
) {
    val providers by viewModel.providers.collectAsState()
    val activeId = viewModel.active.collectAsState().value?.id
    val drafts = remember { mutableStateMapOf<String, ProviderDraft>() }

    AstraScreen(title = "AI Providers", onBack = onBack) {
        SectionHeader("Add a provider", subtitle = "Pick a template to configure a model provider.")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(Dimens.spaceSm)
        ) {
            AiProviderRegistry.templates().forEach { template ->
                val exists = providers.any { it.id == template.id }
                TemplateChip(
                    label = template.type.label,
                    onClick = { if (!exists) viewModel.save(template) }
                )
            }
        }
        Spacer(Modifier.height(Dimens.spaceXl))

        SectionHeader("Configured providers")
        if (providers.isEmpty()) {
            Text(
                text = "No providers configured yet. Add one above.",
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
            Spacer(Modifier.height(Dimens.spaceLg))
        }

        providers.forEach { provider ->
            val draft = drafts.getOrPut(provider.id) {
                ProviderDraft(provider.baseUrl, provider.apiKey)
            }
            ProviderCard(
                provider = provider,
                isActive = provider.id == activeId,
                draft = draft,
                viewModel = viewModel
            )
            Spacer(Modifier.height(Dimens.spaceLg))
        }
    }
}

@Composable
private fun TemplateChip(label: String, onClick: () -> Unit) {
    TextButton(
        onClick = onClick,
        shape = RoundedCornerShape(Dimens.radiusSm)
    ) {
        Text(label, style = MaterialTheme.typography.labelLarge, color = PrimaryViolet)
    }
}

@Composable
private fun ProviderCard(
    provider: AiProvider,
    isActive: Boolean,
    draft: ProviderDraft,
    viewModel: ProvidersViewModel
) {
    AstraCard {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Dimens.spaceLg)
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = provider.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = provider.type.label + if (isActive) " · active" else "",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
            }
            androidx.compose.material3.Switch(
                checked = provider.enabled,
                onCheckedChange = { viewModel.setEnabled(provider.id, it) }
            )
        }
        Spacer(Modifier.height(Dimens.spaceMd))

        OutlinedTextField(
            value = draft.baseUrl,
            onValueChange = { draft.baseUrl = it },
            label = { Text("Base URL") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(Dimens.radiusSm),
            colors = fieldColors()
        )
        Spacer(Modifier.height(Dimens.spaceSm))
        OutlinedTextField(
            value = draft.apiKey,
            onValueChange = { draft.apiKey = it },
            label = { Text("API key") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(Dimens.radiusSm),
            colors = fieldColors()
        )
        Spacer(Modifier.height(Dimens.spaceMd))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            PrimaryButton(
                text = "Save",
                modifier = Modifier.weight(1f),
                onClick = {
                    viewModel.save(
                        provider.copy(
                            baseUrl = draft.baseUrl.trim(),
                            apiKey = draft.apiKey.trim()
                        )
                    )
                }
            )
            Spacer(Modifier.width(Dimens.spaceSm))
            IconButton(onClick = { viewModel.delete(provider.id) }) {
                Icon(
                    imageVector = Icons.Rounded.Delete,
                    contentDescription = "Delete provider",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

@Composable
private fun fieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = PrimaryViolet,
    unfocusedBorderColor = SurfaceVariantDark,
    focusedLabelColor = PrimaryViolet,
    cursorColor = PrimaryViolet
)
