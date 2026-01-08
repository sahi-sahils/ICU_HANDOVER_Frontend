package com.example.myapplication

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class DoctorDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_doctor_details)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnEditDoctor = findViewById<ImageView>(R.id.btnEditDoctor)
        val ivDoctorProfile = findViewById<ImageView>(R.id.ivDoctorProfile)

        // Using a sample resident resource if available, or keeping the default
        // ivDoctorProfile.setImageResource(R.drawable.doctor_profile_pic)

        btnBack.setOnClickListener {
            finish()
        }

        btnEditDoctor.setOnClickListener {
            // Handle edit action
        }
    }
}
