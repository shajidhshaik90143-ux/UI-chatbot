package com.example.uichatbot.repository

import com.example.uichatbot.model.ChatRequest
import com.example.uichatbot.model.ChatResponse
import com.example.uichatbot.network.ApiService
import retrofit2.Call

class ChatRepository(private val apiService: ApiService) {
    fun getChatResponse(message: String): Call<ChatResponse> {
        // Updated to match the local Python server's expected request format
        return apiService.getChatResponse(ChatRequest(message))
    }
}
