package com.astra.android.feature.assistant

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.astra.android.core.ai.GeminiClient
import com.astra.android.data.providers.AiProvider
import com.astra.android.data.providers.ProviderType
import com.astra.android.data.repository.AiProviderRepository
import com.astra.android.data.repository.DiagnosticsRepository
import com.astra.android.data.repository.DiagnosticsReport
import com.astra.android.data.repository.SettingsRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ChatMessage(
    val text: String,
    val isUser: Boolean
)

class DashboardViewModel(
    diagnostics: DiagnosticsRepository,
    private val providers: AiProviderRepository,
    settings: SettingsRepository,
    private val geminiClient: GeminiClient
) : ViewModel() {

    val report: StateFlow<DiagnosticsReport?> = diagnostics.report.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        null
    )

    val activeProvider: StateFlow<AiProvider?> = providers.observeActive().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        null
    )

    val assistantName: StateFlow<String> = settings.observeString(
        SettingsRepository.Keys.ASSISTANT_NAME,
        "Astra"
    ).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), "Astra")

    private val _chatMessages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages

    private val _isSending = MutableStateFlow(false)
    val isSending: StateFlow<Boolean> = _isSending

    private val _chatError = MutableStateFlow<String?>(null)
    val chatError: StateFlow<String?> = _chatError

    fun sendMessage(message: String) {
        val cleanedMessage = message.trim()

        if (cleanedMessage.isBlank() || _isSending.value) return

        _chatMessages.value = _chatMessages.value +
            ChatMessage(cleanedMessage, isUser = true)

        _chatError.value = null
        _isSending.value = true

        viewModelScope.launch {
            try {
                val provider = providers.observeActive().first()

                if (provider == null) {
                    throw IllegalStateException(
                        "No active AI provider. Configure and enable Google Gemini first."
                    )
                }

                if (provider.type != ProviderType.GOOGLE) {
                    throw IllegalStateException(
                        "The first Astra chat version currently supports Google Gemini only."
                    )
                }

                if (provider.apiKey.isBlank()) {
                    throw IllegalStateException(
                        "Gemini API key is missing. Add it in AI Providers."
                    )
                }

                val reply = geminiClient.sendMessage(
                    apiKey = provider.apiKey,
                    message = cleanedMessage
                )

                _chatMessages.value = _chatMessages.value +
                    ChatMessage(reply, isUser = false)

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _chatError.value = e.message ?: "Something went wrong. Please try again."
            } finally {
                _isSending.value = false
            }
        }
    }
}
