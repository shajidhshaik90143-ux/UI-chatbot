package com.example.uichatbot.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.uichatbot.R
import com.example.uichatbot.model.ChatMessage

class ChatAdapter(private var chatMessages: List<ChatMessage>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val TYPE_USER = 1
    private val TYPE_BOT = 2

    fun setMessages(newMessages: List<ChatMessage>) {
        this.chatMessages = newMessages
        notifyDataSetChanged()
    }

    override fun getItemViewType(position: Int): Int {
        return if (chatMessages[position].isUser) TYPE_USER else TYPE_BOT
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == TYPE_USER) {
            val view = LayoutInflater.from(parent.context).inflate(R.layout.item_user, parent, false)
            UserViewHolder(view)
        } else {
            val view = LayoutInflater.from(parent.context).inflate(R.layout.item_bot, parent, false)
            BotViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val message = chatMessages[position]
        if (holder is UserViewHolder) {
            holder.bind(message)
        } else if (holder is BotViewHolder) {
            holder.bind(message)
        }
    }

    override fun getItemCount(): Int = chatMessages.size

    class UserViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val userMessage: TextView = itemView.findViewById(R.id.userMessage)
        fun bind(chatMessage: ChatMessage) {
            userMessage.text = chatMessage.message
        }
    }

    class BotViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val botMessage: TextView = itemView.findViewById(R.id.botMessage)
        fun bind(chatMessage: ChatMessage) {
            botMessage.text = chatMessage.message
        }
    }
}
