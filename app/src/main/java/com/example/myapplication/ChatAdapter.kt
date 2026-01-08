package com.example.myapplication

import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ChatAdapter(private val messages: List<ChatMessage>) : RecyclerView.Adapter<ChatAdapter.ChatViewHolder>() {

    class ChatViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvMessage: TextView = view.findViewById(R.id.tvChatMessage)
        val llMessageContainer: LinearLayout = view.findViewById(R.id.llMessageContainer)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_chat_message, parent, false)
        return ChatViewHolder(view)
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        val chatMessage = messages[position]
        holder.tvMessage.text = chatMessage.message

        val params = holder.llMessageContainer.layoutParams as ViewGroup.MarginLayoutParams
        if (chatMessage.isUser) {
            holder.llMessageContainer.gravity = Gravity.END
            holder.tvMessage.setBackgroundResource(R.drawable.bg_field_value_container) // Using existing grey one for user
            params.setMargins(64, 8, 8, 8)
        } else {
            holder.llMessageContainer.gravity = Gravity.START
            holder.tvMessage.setBackgroundResource(R.drawable.bg_teal_button) // Using existing teal one for bot
            holder.tvMessage.setTextColor(android.graphics.Color.WHITE)
            params.setMargins(8, 8, 64, 8)
        }
        holder.llMessageContainer.layoutParams = params
    }

    override fun getItemCount() = messages.size
}
