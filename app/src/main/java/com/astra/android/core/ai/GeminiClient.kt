
package com.astra.android.core.ai

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.io.IOException
import java.util.concurrent.TimeUnit

class GeminiClient {

    private val httpClient = OkHttpClient.Builder()
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(20, TimeUnit.SECONDS)
        .build()

    suspend fun sendMessage(
        apiKey: String,
        message: String
    ): String = withContext(Dispatchers.IO) {

        require(apiKey.isNotBlank()) {
            "Gemini API key is missing. Configure it in AI Providers."
        }

        require(message.isNotBlank()) {
            "Message cannot be empty."
        }

        val body = JSONObject()
            .put("model", MODEL)
            .put("input", message)
            .toString()

        val request = Request.Builder()
            .url(ENDPOINT)
            .addHeader("x-goog-api-key", apiKey)
            .addHeader("Content-Type", "application/json")
            .post(body.toRequestBody(JSON_MEDIA_TYPE))
            .build()

        try {
            httpClient.newCall(request).execute().use { response ->
                val responseBody = response.body?.string().orEmpty()

                if (!response.isSuccessful) {
                    val detail = runCatching {
                        JSONObject(responseBody)
                            .optJSONObject("error")
                            ?.optString("message")
                    }.getOrNull()

                    throw IOException(
                        "Gemini API error (${response.code}): " +
                            (detail?.takeIf { it.isNotBlank() }
                                ?: response.message)
                    )
                }

                val json = JSONObject(responseBody)
                extractText(json).ifBlank {
                    throw IOException(
                        "Gemini returned no text. Check the API response."
                    )
                }
            }
        } catch (e: IOException) {
            throw IOException(
                e.message ?: "Unable to connect to Gemini. Check your internet.",
                e
            )
        }
    }

    private fun extractText(response: JSONObject): String {
        val steps = response.optJSONArray("steps")
            ?: return ""

        val result = StringBuilder()

        for (i in 0 until steps.length()) {
            val step = steps.optJSONObject(i) ?: continue

            if (step.optString("type") != "model_output") continue

            val content = step.optJSONArray("content") ?: continue

            for (j in 0 until content.length()) {
                val item = content.optJSONObject(j) ?: continue

                if (item.optString("type") == "text") {
                    val text = item.optString("text")
                    if (text.isNotBlank()) {
                        if (result.isNotEmpty()) result.append('\n')
                        result.append(text)
                    }
                }
            }
        }

        return result.toString().trim()
    }

    companion object {
        private const val MODEL = "gemini-3.8-flash"

        private const val ENDPOINT =
            "https://generativelanguage.googleapis.com/v1beta/interactions"

        private val JSON_MEDIA_TYPE =
            "application/json; charset=utf-8".toMediaType()
    }
}
	
