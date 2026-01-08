package com.example.myapplication

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class RiskPredictorActivity : AppCompatActivity() {

    private lateinit var adapter: ChatAdapter
    private val messages = mutableListOf<ChatMessage>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_risk_predictor)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnVoice = findViewById<ImageView>(R.id.btnVoice)
        val btnSend = findViewById<ImageView>(R.id.btnSend)
        val etMessage = findViewById<EditText>(R.id.etMessage)
        val rvChat = findViewById<RecyclerView>(R.id.rvChat)

        adapter = ChatAdapter(messages)
        rvChat.layoutManager = LinearLayoutManager(this)
        rvChat.adapter = adapter

        btnBack.setOnClickListener { finish() }

        btnSend.setOnClickListener {
            val text = etMessage.text.toString().trim()
            if (text.isNotEmpty()) {
                sendMessage(text)
                etMessage.text.clear()
            }
        }

        btnVoice.setOnClickListener {
            Toast.makeText(this, "Voice input not implemented yet", Toast.LENGTH_SHORT).show()
        }

        // Welcome message
        addBotMessage("Hello! I am your Risk Predictor assistant. How can I help you today?")
    }

    private fun sendMessage(text: String) {
        messages.add(ChatMessage(text, true))
        adapter.notifyItemInserted(messages.size - 1)
        findViewById<RecyclerView>(R.id.rvChat).scrollToPosition(messages.size - 1)

        // Mock bot response
        when {
            text.contains("risk", ignoreCase = true) -> addBotMessage("Based on the current patient vitals, the risk level is LOW. However, continuous monitoring is recommended.")
            text.contains("hello", ignoreCase = true) || text.contains("hi", ignoreCase = true) -> addBotMessage("Hi there! How can I assist with patient risk assessment?")
            else -> addBotMessage("I'm analyzing your request. Can you provide more details about the patient ID or specific vitals?")
        }
    }

    private fun addBotMessage(text: String) {
        // Add a small delay for realism
        window.decorView.postDelayed({
            messages.add(ChatMessage(text, false))
            adapter.notifyItemInserted(messages.size - 1)
            findViewById<RecyclerView>(R.id.rvChat).scrollToPosition(messages.size - 1)
        }, 500)
    }
}
