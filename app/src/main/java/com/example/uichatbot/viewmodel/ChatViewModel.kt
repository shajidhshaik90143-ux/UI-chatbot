package com.example.uichatbot.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.uichatbot.model.ChatMessage
import com.example.uichatbot.model.ChatResponse
import com.example.uichatbot.network.RetrofitClient
import com.example.uichatbot.repository.ChatRepository
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ChatViewModel : ViewModel() {
    private val repository = ChatRepository(RetrofitClient.getClient())
    val messages = MutableLiveData<List<ChatMessage>>(listOf())

    fun sendMessage(message: String) {
        // 1. Add User Message
        val currentList = messages.value?.toMutableList() ?: mutableListOf()
        currentList.add(ChatMessage(message, true))
        messages.value = currentList // Immediate update for the UI

        // 2. Fetch Bot Response
        repository.getChatResponse(message).enqueue(object : Callback<ChatResponse> {
            override fun onResponse(call: Call<ChatResponse>, response: Response<ChatResponse>) {
                val updatedList = messages.value?.toMutableList() ?: mutableListOf()
                
                if (response.isSuccessful) {
                    val botMessage = response.body()?.response ?: "No response from bot"
                    updatedList.add(ChatMessage(botMessage, false))
                } else {
                    val errorMsg = "Error: ${response.code()} ${response.message()}"
                    updatedList.add(ChatMessage(errorMsg, false))
                }
                messages.postValue(updatedList)
            }

            override fun onFailure(call: Call<ChatResponse>, t: Throwable) {
                val updatedList = messages.value?.toMutableList() ?: mutableListOf()
                updatedList.add(ChatMessage("Failure: ${t.localizedMessage}", false))
                messages.postValue(updatedList)
            }
        })
    }
}
