package com.astra.android.data.providers

/**
 * The catalog of known providers the user can add. These are templates;
 * nothing is stored until the user saves a configuration.
 */
object AiProviderRegistry {

    fun templates(): List<AiProvider> = listOf(
        AiProvider(
            id = "openai",
            name = "OpenAI",
            type = ProviderType.OPENAI,
            baseUrl = "https://api.openai.com/v1",
            apiKey = "",
            enabled = false
        ),
        AiProvider(
            id = "anthropic",
            name = "Anthropic",
            type = ProviderType.ANTHROPIC,
            baseUrl = "https://api.anthropic.com/v1",
            apiKey = "",
            enabled = false
        ),
        AiProvider(
            id = "gemini",
            name = "Google Gemini",
            type = ProviderType.GOOGLE,
            baseUrl = "https://generativelanguage.googleapis.com/v1beta",
            apiKey = "",
            enabled = false
        ),
        AiProvider(
            id = "ollama",
            name = "Ollama (local)",
            type = ProviderType.OLLAMA,
            baseUrl = "http://127.0.0.1:11434",
            apiKey = "",
            enabled = false
        )
    )
}
