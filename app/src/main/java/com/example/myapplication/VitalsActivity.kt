package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.network.RetrofitClient
import com.google.gson.annotations.SerializedName
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

data class VitalsData(
    @SerializedName("patient_id") val patientId: String,
    @SerializedName("bpm") val bpm: String,
    @SerializedName("spo2") val spo2: String,
    @SerializedName("resp_rate") val respRate: String,
    @SerializedName("bp") val bp: String,
    @SerializedName("temp") val temp: String,
    @SerializedName("urine_output") val urineOutput: String
)

class VitalsActivity : AppCompatActivity() {

    private lateinit var etBpm: EditText
    private lateinit var etSpo2: EditText
    private lateinit var etRespRate: EditText
    private lateinit var etBp: EditText
    private lateinit var etTemp: EditText
    private lateinit var etUrine: EditText
    private var patientId: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vitals)

        patientId = intent.getStringExtra("patient_id") ?: ""
        if (patientId.isEmpty()) {
            Toast.makeText(this, "Error: missing Patient ID", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        etBpm = findViewById(R.id.etBpm)
        etSpo2 = findViewById(R.id.etSpo2)
        etRespRate = findViewById(R.id.etRespRate)
        etBp = findViewById(R.id.etBp)
        etTemp = findViewById(R.id.etTemp)
        etUrine = findViewById(R.id.etUrine)

        findViewById<Button>(R.id.btnSaveVitals).setOnClickListener {
            saveVitals()
        }

        findViewById<Button>(R.id.btnBack).setOnClickListener {
            finish()
        }
        
        loadLatestVitals()
    }

    private fun loadLatestVitals() {
         RetrofitClient.instance.getLatestVitals(patientId).enqueue(object : Callback<VitalsData?> {
            override fun onResponse(call: Call<VitalsData?>, response: Response<VitalsData?>) {
                if (response.isSuccessful) {
                    val data = response.body()
                    if (data != null) {
                        etBpm.setText(data.bpm)
                        etSpo2.setText(data.spo2)
                        etRespRate.setText(data.respRate)
                        etBp.setText(data.bp)
                        etTemp.setText(data.temp)
                        etUrine.setText(data.urineOutput)
                    }
                }
            }

            override fun onFailure(call: Call<VitalsData?>, t: Throwable) {
                // Ignore failure for loading, just means no data or network issue
            }
        })
    }

    private fun saveVitals() {
        val vitals = VitalsData(
            patientId = patientId,
            bpm = etBpm.text.toString(),
            spo2 = etSpo2.text.toString(),
            respRate = etRespRate.text.toString(),
            bp = etBp.text.toString(),
            temp = etTemp.text.toString(),
            urineOutput = etUrine.text.toString()
        )

        RetrofitClient.instance.saveVitals(vitals).enqueue(object : Callback<Any> {
            override fun onResponse(call: Call<Any>, response: Response<Any>) {
                if (response.isSuccessful) {
                    Toast.makeText(this@VitalsActivity, "Vitals Saved!", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this@VitalsActivity, "Failed to ave", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<Any>, t: Throwable) {
                 Toast.makeText(this@VitalsActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
