package com.kreggscode.danishalphabets.data.api

import com.kreggscode.danishalphabets.data.model.AIResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface PollinationsApi {
    @POST("openai")
    suspend fun generateText(@Body request: AIRequest): AIResponse
}

data class AIRequest(
    val model: String = "openai",
    val messages: List<AIMessage>,
    val temperature: Double = 1.0,  // CRITICAL: Always 1.0
    val max_tokens: Int = 1000
)

data class AIMessage(
    val role: String,
    val content: String
)
