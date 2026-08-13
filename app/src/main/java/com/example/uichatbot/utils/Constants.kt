package com.example.uichatbot.utils

object Constants {
    // 10.0.2.2 is the default IP to access your computer's localhost from the Android Emulator
    const val BASE_URL = "http://192.168.0.105:5000/"
    
    // API Endpoint for your local Flask server
    const val CHAT_ENDPOINT = "chat"

    // Timeouts
    const val CONNECT_TIMEOUT = 30L
    const val READ_TIMEOUT = 30L
    const val WRITE_TIMEOUT = 30L
}
