package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class DutyRosterActivity : AppCompatActivity() {

    private var isEditMode = false

    private var currentShift: String = "Morning" // Default
    private var currentDate: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_duty_roster)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val tvRosterDate = findViewById<TextView>(R.id.tvRosterDate)
        val btnView = findViewById<Button>(R.id.btnView)
        val btnEdit = findViewById<Button>(R.id.btnEdit)

        // Get date from intent
        currentDate = intent.getStringExtra("selected_date") ?: "12-july-2025 Wednesday"
        tvRosterDate.text = currentDate

        val btnShift = findViewById<LinearLayout>(R.id.btnShift)

        // Result tracker for Shift Selection
        val shiftSelectionLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                val selectedShift = result.data?.getStringExtra("selected_shift")
                if (selectedShift != null) {
                    currentShift = selectedShift
                    tvRosterDate.text = "$currentDate ($currentShift)"
                    fetchRoster()
                }
            }
        }

        btnShift.setOnClickListener {
            val intent = Intent(this, ShiftSelectionActivity::class.java)
            shiftSelectionLauncher.launch(intent)
        }

        btnBack.setOnClickListener { finish() }

        btnView.setOnClickListener {
            isEditMode = false
            updateModeUI()
            Toast.makeText(this, "Switched to View Mode", Toast.LENGTH_SHORT).show()
        }

        btnEdit.setOnClickListener {
            isEditMode = true
            updateModeUI()
            Toast.makeText(this, "Switched to Edit Mode", Toast.LENGTH_SHORT).show()
        }

        // Setup staff click listeners for edit
        setupStaffClickListener(R.id.tvStaff1Name, "Super Resident")
        setupStaffClickListener(R.id.tvStaff2Name, "Junior Resident")
        setupStaffClickListener(R.id.tvStaff3Name, "Nurse")

        fetchRoster()
        updateModeUI()
    }

    private fun setupStaffClickListener(viewId: Int, role: String) {
        val tvName = findViewById<TextView>(viewId)
        tvName.setOnClickListener {
            if (isEditMode) {
                showStaffSelectionDialog(tvName, role)
            }
        }
    }

    private fun showStaffSelectionDialog(tvName: TextView, role: String) {
        val names = arrayOf("Dr. Sahil", "Dr. Amit", "Nurse Joy", "Nurse Kelly", "Dr. Priya")
        val builder = android.app.AlertDialog.Builder(this)
        builder.setTitle("Select Staff for $role")
        builder.setItems(names) { _, which ->
            val selectedName = names[which]
            tvName.text = selectedName
            saveRosterStaff(selectedName, role)
        }
        builder.show()
    }

    private fun fetchRoster() {
        com.example.myapplication.network.RetrofitClient.instance.getDutyRoster(currentDate).enqueue(object : retrofit2.Callback<com.example.myapplication.network.DutyRosterResponse> {
            override fun onResponse(call: retrofit2.Call<com.example.myapplication.network.DutyRosterResponse>, response: retrofit2.Response<com.example.myapplication.network.DutyRosterResponse>) {
                if (response.isSuccessful && response.body() != null) {
                    val roster = response.body()!!.roster.filter { it.shift == currentShift }
                    resetStaffNames()
                    roster.forEach { item ->
                        when (item.role) {
                            "Super Resident" -> findViewById<TextView>(R.id.tvStaff1Name).text = item.staffName
                            "Junior Resident" -> findViewById<TextView>(R.id.tvStaff2Name).text = item.staffName
                            "Nurse" -> findViewById<TextView>(R.id.tvStaff3Name).text = item.staffName
                        }
                    }
                }
            }
            override fun onFailure(call: retrofit2.Call<com.example.myapplication.network.DutyRosterResponse>, t: Throwable) {}
        })
    }

    private fun resetStaffNames() {
        findViewById<TextView>(R.id.tvStaff1Name).text = "Select Staff"
        findViewById<TextView>(R.id.tvStaff2Name).text = "Select Staff"
        findViewById<TextView>(R.id.tvStaff3Name).text = "Select Staff"
    }

    private fun saveRosterStaff(name: String, role: String) {
        val request = com.example.myapplication.network.DutyRosterRequest(currentDate, currentShift, name, role)
        com.example.myapplication.network.RetrofitClient.instance.saveDutyRoster(request).enqueue(object : retrofit2.Callback<com.example.myapplication.network.UserResponse> {
            override fun onResponse(call: retrofit2.Call<com.example.myapplication.network.UserResponse>, response: retrofit2.Response<com.example.myapplication.network.UserResponse>) {
                if (response.isSuccessful) {
                    Toast.makeText(this@DutyRosterActivity, "Roster updated", Toast.LENGTH_SHORT).show()
                }
            }
            override fun onFailure(call: retrofit2.Call<com.example.myapplication.network.UserResponse>, t: Throwable) {}
        })
    }

    private fun updateModeUI() {
        if (isEditMode) {
            // Logic for edit mode (e.g., show save button, allow selection)
            findViewById<Button>(R.id.btnEdit).isEnabled = false
            findViewById<Button>(R.id.btnView).isEnabled = true
        } else {
            // Logic for view mode
            findViewById<Button>(R.id.btnEdit).isEnabled = true
            findViewById<Button>(R.id.btnView).isEnabled = false
        }
    }
}
