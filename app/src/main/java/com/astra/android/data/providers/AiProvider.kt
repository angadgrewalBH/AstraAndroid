package com.astra.android.data.providers

import com.astra.android.core.database.entity.ProviderEntity

/**
 * The type of an AI provider. This drives which connection details are
 * relevant and how requests will be authenticated later.
 */
enum class ProviderType(val label: String) {
    OPENAI("OpenAI"),
    ANTHROPIC("Anthropic"),
    GOOGLE("Google Gemini"),
    OLLAMA("Ollama (local)"),
    CUSTOM("Custom")
}

/**
 * A provider the user can configure. Immutable domain model.
 */
data class AiProvider(
    val id: String,
    val name: String,
    val type: ProviderType,
    val baseUrl: String,
    val apiKey: String,
    val enabled: Boolean
) {
    fun toEntity() = ProviderEntity(
        id = id,
        name = name,
        type = type.name,
        baseUrl = baseUrl,
        apiKey = apiKey,
        enabled = enabled
    )

    companion object {
        fun fromEntity(entity: ProviderEntity): AiProvider {
            return AiProvider(
                id = entity.id,
                name = entity.name,
                type = runCatching { ProviderType.valueOf(entity.type) }
                    .getOrDefault(ProviderType.CUSTOM),
                baseUrl = entity.baseUrl,
                apiKey = entity.apiKey,
                enabled = entity.enabled
            )
        }
    }
}
