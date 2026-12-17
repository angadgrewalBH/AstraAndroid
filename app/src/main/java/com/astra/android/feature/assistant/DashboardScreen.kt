package com.astra.android.feature.assistant

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Send
import androidx.compose.material.icons.rounded.SmartToy
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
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
    val messages = viewModel.chatMessages.collectAsState().value
    val isSending = viewModel.isSending.collectAsState().value
    val chatError = viewModel.chatError.collectAsState().value

    var draft by remember { mutableStateOf("") }

    GradientBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = Dimens.spaceXl, vertical = Dimens.spaceXl)
        ) {
            DashboardHeader(assistantName, report)
            Spacer(Modifier.height(Dimens.spaceXl))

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

            SectionHeader("Talk to Astra")
            Spacer(Modifier.height(Dimens.spaceMd))

            AstraCard {
                if (messages.isEmpty()) {
                    Text(
                        text = "Hello! I'm Astra. Send me a message to start a conversation.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                    Spacer(Modifier.height(Dimens.spaceMd))
                }

                messages.forEach { message ->
                    ChatBubble(message)
                    Spacer(Modifier.height(Dimens.spaceMd))
                }

                if (isSending) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(Dimens.spaceMd)
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp,
                            color = PrimaryViolet
                        )
                        Text(
                            text = "Astra is thinking...",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                    Spacer(Modifier.height(Dimens.spaceMd))
                }

                if (chatError != null) {
                    Text(
                        text = chatError,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(Modifier.height(Dimens.spaceMd))
                }

                OutlinedTextField(
                    value = draft,
                    onValueChange = { draft = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Ask Astra anything...") },
                    enabled = !isSending,
                    shape = RoundedCornerShape(16.dp),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                    keyboardActions = KeyboardActions(
                        onSend = {
                            if (draft.isNotBlank() && !isSending) {
                                viewModel.sendMessage(draft)
                                draft = ""
                            }
                        }
                    )
                )

                Spacer(Modifier.height(Dimens.spaceMd))

                Button(
                    onClick = {
                        viewModel.sendMessage(draft)
                        draft = ""
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = draft.isNotBlank() && !isSending
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Send,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text("Send message")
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
private fun ChatBubble(message: ChatMessage) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isUser) {
            Arrangement.End
        } else {
            Arrangement.Start
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(0.88f)
                .background(
                    color = if (message.isUser) {
                        PrimaryViolet.copy(alpha = 0.22f)
                    } else {
                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
                    },
                    shape = RoundedCornerShape(16.dp)
                )
                .padding(12.dp)
        ) {
            Text(
                text = if (message.isUser) "You" else "Astra",
                style = MaterialTheme.typography.labelSmall,
                color = if (message.isUser) PrimaryViolet else TextSecondary,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = message.text,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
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
