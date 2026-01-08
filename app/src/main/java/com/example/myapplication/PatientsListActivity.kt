package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.adapter.PatientAdapter
import com.example.myapplication.network.Patient
import com.example.myapplication.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PatientsListActivity : AppCompatActivity() {

    private lateinit var adapter: PatientAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_patients_list)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        btnBack.setOnClickListener { finish() }

        val rvPatients = findViewById<RecyclerView>(R.id.rvPatients)
        rvPatients.layoutManager = LinearLayoutManager(this)

        adapter = PatientAdapter(emptyList()) { patient ->
            // On Item Click -> Go to Patient Details
            val intent = Intent(this, PatientDetailsActivity::class.java)
            intent.putExtra("patient", patient) // Pass the object
            startActivity(intent)
        }
        rvPatients.adapter = adapter
        
        findViewById<android.widget.Button>(R.id.btnAddPatient).setOnClickListener {
            startActivity(Intent(this, AddPatientActivity::class.java))
        }

        fetchPatients()
    }

    override fun onResume() {
        super.onResume()
        fetchPatients() // Refresh list when coming back from Add or Detail screen
    }

    private fun fetchPatients() {
        RetrofitClient.instance.getPatients().enqueue(object : Callback<List<Patient>> {
            override fun onResponse(call: Call<List<Patient>>, response: Response<List<Patient>>) {
                if (response.isSuccessful) {
                    val patients = response.body() ?: emptyList()
                    adapter.updateData(patients)
                } else {
                    Toast.makeText(this@PatientsListActivity, "Failed to load patients", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<List<Patient>>, t: Throwable) {
                Toast.makeText(this@PatientsListActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
