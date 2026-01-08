package com.example.myapplication

import android.os.Bundle
import android.widget.ImageView
import android.app.DatePickerDialog
import java.util.Calendar
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity

import com.example.myapplication.network.Patient

class PatientDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            setContentView(R.layout.activity_patient_details)

            val patient = intent.getSerializableExtra("patient") as? Patient
            
            val tvName = findViewById<android.widget.TextView>(R.id.tvName)
            val tvId = findViewById<android.widget.TextView>(R.id.tvId)
            val tvAge = findViewById<android.widget.TextView>(R.id.tvAge)
            val tvSex = findViewById<android.widget.TextView>(R.id.tvSex)
            val tvBed = findViewById<android.widget.TextView>(R.id.tvBed)
            val tvAddress = findViewById<android.widget.TextView>(R.id.tvAddress)
            val tvPhone = findViewById<android.widget.TextView>(R.id.tvPhone)

            if (tvName == null || tvId == null) {
                // Formatting issue or ID mismatch
                android.widget.Toast.makeText(this, "Error: Views not found!", android.widget.Toast.LENGTH_LONG).show()
                return
            }

            if (patient != null) {
                tvName.text = "Name: ${patient.name}"
                tvId.text = patient.patientId
                tvAge.text = "Age: ${patient.age}"
                tvSex.text = "Sex: ${patient.sex}"
                tvBed.text = "Bed: N/A"
                tvAddress.text = patient.address
                tvPhone.text = patient.phoneNumber
            } else {
                 android.widget.Toast.makeText(this, "Error: Patient data is missing", android.widget.Toast.LENGTH_LONG).show()
            }
            
            val btnBack = findViewById<ImageView>(R.id.btnBack)
            btnBack.setOnClickListener {
                finish()
            }

            findViewById<android.widget.Button>(R.id.btnIsbar).setOnClickListener {
                val intent = Intent(this, IsbarIdentityActivity::class.java)
                if (patient != null) {
                    intent.putExtra("patient_id", patient.patientId)
                    intent.putExtra("patient_name", patient.name)
                    intent.putExtra("patient_age", patient.age)
                    intent.putExtra("patient_sex", patient.sex)
                }
                startActivity(intent)
            }

            // Date Picker Logic for Calendar Icon - Opens Custom Calendar Screen
            val iconCalendar = findViewById<ImageView>(R.id.iconCalendar)
            iconCalendar?.setOnClickListener {
                val intent = Intent(this, CalendarActivity::class.java)
                startActivity(intent)
            }

            findViewById<android.widget.Button>(R.id.btnVitals).setOnClickListener {
                val intent = Intent(this, VitalsActivity::class.java)
                if (patient != null) {
                    intent.putExtra("patient_id", patient.patientId)
                }
                startActivity(intent)
            }

            findViewById<android.widget.Button>(R.id.btnRecords).setOnClickListener {
                val intent = Intent(this, PatientRecordsActivity::class.java)
                if (patient != null) {
                    intent.putExtra("patient_id", patient.patientId)
                }
                startActivity(intent)
            }

            findViewById<android.widget.Button>(R.id.btnHandover)?.setOnClickListener {
                val intent = Intent(this, HandoverActivity::class.java)
                if (patient != null) {
                    intent.putExtra("patient_id", patient.patientId)
                    intent.putExtra("patient_name", patient.name)
                }
                startActivity(intent)
            }

            findViewById<android.widget.Button>(R.id.btnDoctors)?.setOnClickListener {
                val intent = Intent(this, DoctorDetailsActivity::class.java)
                startActivity(intent)
            }
        } catch (e: Exception) {
             e.printStackTrace()
             android.widget.Toast.makeText(this, "Crash: ${e.message}", android.widget.Toast.LENGTH_LONG).show()
        }
    }
}
