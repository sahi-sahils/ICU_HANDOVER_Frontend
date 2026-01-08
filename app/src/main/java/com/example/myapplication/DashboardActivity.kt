package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.network.DashboardResponse
import com.example.myapplication.network.RetrofitClient
import com.google.android.material.bottomnavigation.BottomNavigationView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        // Navigation
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.navigation_home

        bottomNav.setOnItemSelectedListener { item ->
             when (item.itemId) {
                 R.id.navigation_home -> true
                 else -> {
                     Toast.makeText(this, "Navigation item clicked", Toast.LENGTH_SHORT).show()
                     true
                 }
             }
        }

        // Buttons
        setupButton(R.id.btnPatients, "Patients")
        setupButton(R.id.btnTasks, "Tasks")
        setupButton(R.id.btnRiskPredictor, "Risk Predictor")
        setupButton(R.id.btnDoctorDetails, "Doctor Details")
        setupButton(R.id.btnOnDutyStaff, "On-Duty Staff")

        // Fetch Dashboard Data from Backend to verify connectivity
        fetchDashboardData()
    }

    private fun setupButton(buttonId: Int, name: String) {
        findViewById<Button>(buttonId).setOnClickListener {
            if (name == "Patients") {
                 startActivity(Intent(this, PatientsListActivity::class.java))
            } else if (name == "Tasks") {
                 startActivity(Intent(this, TaskReminderActivity::class.java))
            } else if (name == "Risk Predictor") {
                 startActivity(Intent(this, RiskPredictorActivity::class.java))
            } else if (name == "On-Duty Staff") {
                 startActivity(Intent(this, DutyRosterActivity::class.java))
            } else {
                Toast.makeText(this, "Clicked: $name", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun fetchDashboardData() {
        RetrofitClient.instance.getDashboardData().enqueue(object : Callback<DashboardResponse> {
            override fun onResponse(call: Call<DashboardResponse>, response: Response<DashboardResponse>) {
                if (response.isSuccessful) {
                    val data = response.body()
                    val msg = data?.message ?: "Success"
                    val patients = data?.stats?.patients ?: 0
                    Toast.makeText(this@DashboardActivity, "$msg. Active Patients: $patients", Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(this@DashboardActivity, "Failed to load dashboard data", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<DashboardResponse>, t: Throwable) {
                Toast.makeText(this@DashboardActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}