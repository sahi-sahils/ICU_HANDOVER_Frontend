package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HandoverActivity : AppCompatActivity() {

    private var patientId: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_handover)

        patientId = intent.getStringExtra("patient_id") ?: ""

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val btnTreatmentProgress = findViewById<Button>(R.id.btnTreatmentProgress)
        val etGiven = findViewById<android.widget.EditText>(R.id.etHandoverGiven)
        val etTaken1 = findViewById<android.widget.EditText>(R.id.etHandoverTaken1)

        btnBack.setOnClickListener {
            finish()
        }

        btnSubmit.setOnClickListener {
            val given = etGiven.text.toString().trim()
            val taken = etTaken1.text.toString().trim()
            
            if (given.isEmpty() || taken.isEmpty()) {
                Toast.makeText(this, "Please fill in details", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            saveHandover(given, taken)
        }

        btnTreatmentProgress.setOnClickListener {
            Toast.makeText(this, "Opening Treatment Progress...", Toast.LENGTH_SHORT).show()
        }
    }

    private fun saveHandover(given: String, taken: String) {
        val request = com.example.myapplication.network.HandoverRequest(
            patientId = patientId,
            givenBy = "Junior Resident",
            takenBy = "Junior Resident",
            details = "Given: $given\nTaken: $taken"
        )

        com.example.myapplication.network.RetrofitClient.instance.saveHandover(request).enqueue(object : retrofit2.Callback<com.example.myapplication.network.UserResponse> {
            override fun onResponse(call: retrofit2.Call<com.example.myapplication.network.UserResponse>, response: retrofit2.Response<com.example.myapplication.network.UserResponse>) {
                if (response.isSuccessful) {
                    Toast.makeText(this@HandoverActivity, "Handover submitted successfully", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this@HandoverActivity, "Failed to save handover", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: retrofit2.Call<com.example.myapplication.network.UserResponse>, t: Throwable) {
                Toast.makeText(this@HandoverActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
