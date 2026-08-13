package com.example.uichatbot.network

import com.example.uichatbot.model.ChatRequest
import com.example.uichatbot.model.ChatResponse
import com.example.uichatbot.utils.Constants
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST(Constants.CHAT_ENDPOINT)
    fun getChatResponse(@Body request: ChatRequest): Call<ChatResponse>
}
