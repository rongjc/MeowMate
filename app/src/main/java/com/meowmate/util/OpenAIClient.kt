package com.meowmate.util

import com.meowmate.data.model.ChatMessage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

object OpenAIClient {

    private val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    suspend fun askCatQuestion(
        apiKey: String,
        question: String,
        chatHistory: List<ChatMessage>
    ): String = withContext(Dispatchers.IO) {
        if (apiKey.isBlank()) {
            return@withContext "🐱 Please add your OpenAI API key in Settings to use the AI Cat Expert! Go to Settings → OpenAI API Key."
        }

        try {
            val messages = JSONArray()

            // System message
            messages.put(JSONObject().apply {
                put("role", "system")
                put("content", "You are an expert cat behaviorist, veterinarian, and feline enthusiast. You know everything about cats - their behavior, health, nutrition, psychology, breeds, and care. Answer questions in a friendly, informative way. Use cat-related emojis occasionally. Keep responses concise but comprehensive.")
            })

            // Add chat history (last 10 messages to avoid token limits)
            chatHistory.takeLast(10).forEach { msg ->
                messages.put(JSONObject().apply {
                    put("role", if (msg.isFromUser) "user" else "assistant")
                    put("content", msg.content)
                })
            }

            // Add current question
            messages.put(JSONObject().apply {
                put("role", "user")
                put("content", question)
            })

            val requestBody = JSONObject().apply {
                put("model", "gpt-4o-mini")
                put("messages", messages)
                put("max_tokens", 500)
                put("temperature", 0.7)
            }.toString()

            val request = Request.Builder()
                .url("https://api.openai.com/v1/chat/completions")
                .addHeader("Authorization", "Bearer $apiKey")
                .addHeader("Content-Type", "application/json")
                .post(requestBody.toRequestBody("application/json".toMediaType()))
                .build()

            val response = client.newCall(request).execute()
            val responseBody = response.body?.string() ?: throw Exception("Empty response")

            if (!response.isSuccessful) {
                val errorJson = JSONObject(responseBody)
                val errorMessage = errorJson.optJSONObject("error")?.optString("message") ?: "Unknown error"
                return@withContext "😿 Oops! API error: $errorMessage"
            }

            val jsonResponse = JSONObject(responseBody)
            jsonResponse
                .getJSONArray("choices")
                .getJSONObject(0)
                .getJSONObject("message")
                .getString("content")

        } catch (e: Exception) {
            "😿 Sorry, I couldn't connect to the AI service. Please check your internet connection and API key. Error: ${e.message}"
        }
    }
}
