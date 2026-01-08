package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.data.IsbarDataManager

class IsbarIdentityActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_isbar_identity)

        val etName = findViewById<EditText>(R.id.etName)
        val etAge = findViewById<EditText>(R.id.etAge)
        val etSex = findViewById<EditText>(R.id.etSex)
        val etBedNo = findViewById<EditText>(R.id.etBedNo)
        val etLocation = findViewById<EditText>(R.id.etLocation)
        val etShift = findViewById<EditText>(R.id.etShift)
        
        // 1. Get Patient ID from Intent
        val patientId = intent.getStringExtra("patient_id")
        val patientName = intent.getStringExtra("patient_name")
        val patientAge = intent.getStringExtra("patient_age")
        val patientSex = intent.getStringExtra("patient_sex")

        // 2. Immediate Pre-fill (Fixes "Slow" perception)
        if (!patientName.isNullOrEmpty()) etName.setText(patientName)
        if (!patientAge.isNullOrEmpty()) etAge.setText(patientAge)
        if (!patientSex.isNullOrEmpty()) etSex.setText(patientSex)

        // 3. Fetch Data from Backend (Background Update)
        if (patientId != null) {
            IsbarDataManager.data.patient_id = patientId
            
             com.example.myapplication.network.RetrofitClient.instance.getIsbar(patientId).enqueue(object : retrofit2.Callback<com.example.myapplication.data.IsbarData> {
                override fun onResponse(call: retrofit2.Call<com.example.myapplication.data.IsbarData>, response: retrofit2.Response<com.example.myapplication.data.IsbarData>) {
                    if (response.isSuccessful && response.body() != null) {
                         val fetchedData = response.body()!!
                         updateDataManager(fetchedData)
                         
                         // Update UI only if server has data, otherwise keep Intent data
                         if (!fetchedData.name.isNullOrEmpty()) etName.setText(fetchedData.name)
                         if (!fetchedData.age.isNullOrEmpty()) etAge.setText(fetchedData.age)
                         if (!fetchedData.sex.isNullOrEmpty()) etSex.setText(fetchedData.sex)
                         
                         // Fill other fields that don't have defaults
                         if (!fetchedData.bed_no.isNullOrEmpty()) etBedNo.setText(fetchedData.bed_no)
                         if (!fetchedData.location.isNullOrEmpty()) etLocation.setText(fetchedData.location)
                         if (!fetchedData.shift.isNullOrEmpty()) etShift.setText(fetchedData.shift)
                         
                         // Only show toast if we actually loaded something different/new to avoid annoyance
                         // or just a subtle one
                         // android.widget.Toast.makeText(this@IsbarIdentityActivity, "Loaded saved ISBAR", android.widget.Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: retrofit2.Call<com.example.myapplication.data.IsbarData>, t: Throwable) {
                     // Silently fail or log, since we already pre-filled the basic info.
                     // android.widget.Toast.makeText(this@IsbarIdentityActivity, "New ISBAR entry", android.widget.Toast.LENGTH_SHORT).show()
                }
            })
        }

        findViewById<ImageView>(R.id.btnBack).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnNext).setOnClickListener {
            // Save Data to Manager before moving
            IsbarDataManager.data.name = etName.text.toString()
            IsbarDataManager.data.age = etAge.text.toString()
            IsbarDataManager.data.sex = etSex.text.toString()
            IsbarDataManager.data.bed_no = etBedNo.text.toString()
            IsbarDataManager.data.location = etLocation.text.toString()
            IsbarDataManager.data.shift = etShift.text.toString()
            IsbarDataManager.data.patient_id = patientId ?: ""

            // Navigate
            startActivity(Intent(this, IsbarSituationActivity::class.java))
        }
    }

    private fun updateDataManager(newData: com.example.myapplication.data.IsbarData) {
        with(IsbarDataManager.data) {
            patient_id = newData.patient_id
            name = newData.name
            age = newData.age
            sex = newData.sex
            bed_no = newData.bed_no
            location = newData.location
            shift = newData.shift
            condition_desc = newData.condition_desc
            comorbidities = newData.comorbidities
            history = newData.history
            medications = newData.medications
            test_results = newData.test_results
            management = newData.management
            reason_for_shifting = newData.reason_for_shifting
            airway = newData.airway
            breathing = newData.breathing
            circulation = newData.circulation
            disability = newData.disability
            vitals = newData.vitals
            complaints_last_shift = newData.complaints_last_shift
            events_last_shift = newData.events_last_shift
            current_issues = newData.current_issues
            procedure_done = newData.procedure_done
            events_current_shift = newData.events_current_shift
            meds_changed = newData.meds_changed
            interpretation = newData.interpretation
            diagnosis = newData.diagnosis
            opinion_needed = newData.opinion_needed
            procedures_todo = newData.procedures_todo
            investigations = newData.investigations
            monitoring = newData.monitoring
            opinion_pending = newData.opinion_pending
            orders_pending = newData.orders_pending
            counselling_done = newData.counselling_done
            outcome = newData.outcome
            handed_over_to = newData.handed_over_to
        }
    }
}
