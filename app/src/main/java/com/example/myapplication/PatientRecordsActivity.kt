package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.adapter.RecordAdapter
import com.example.myapplication.network.Record
import com.example.myapplication.network.RetrofitClient
import com.google.android.material.floatingactionbutton.FloatingActionButton
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import okhttp3.MediaType.Companion.toMediaTypeOrNull

class PatientRecordsActivity : AppCompatActivity() {

    private lateinit var adapter: RecordAdapter
    private var patientId: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_patient_records)

        patientId = intent.getStringExtra("patient_id") ?: ""

        if (patientId.isEmpty()) {
            Toast.makeText(this, "Error: Patient ID missing", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        findViewById<android.view.View>(R.id.btnBack).setOnClickListener { finish() }

        val rvRecords = findViewById<RecyclerView>(R.id.rvRecords)
        rvRecords.layoutManager = LinearLayoutManager(this)
        adapter = RecordAdapter(emptyList()) { record ->
            // Open full image?
             Toast.makeText(this, "Clicked: ${record.filePath}", Toast.LENGTH_SHORT).show()
        }
        rvRecords.adapter = adapter

        findViewById<FloatingActionButton>(R.id.fabAddRecord).setOnClickListener {
             // Open Image Picker
             val intent = Intent(Intent.ACTION_PICK)
             intent.type = "image/*"
             startActivityForResult(intent, 1001)
        }

        fetchRecords()
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 1001 && resultCode == RESULT_OK && data != null) {
            val imageUri = data.data
            if (imageUri != null) {
                uploadImage(imageUri)
            }
        }
    }

    private fun uploadImage(uri: android.net.Uri) {
        val file = getFileFromUri(uri)
        if (file == null) {
            Toast.makeText(this, "Failed to get file", Toast.LENGTH_SHORT).show()
            return
        }

        // Use extension function toMediaTypeOrNull()
        val requestFile = okhttp3.RequestBody.create("image/*".toMediaTypeOrNull(), file)
        val body = okhttp3.MultipartBody.Part.createFormData("file", file.name, requestFile)
        val patientIdBody = okhttp3.RequestBody.create("text/plain".toMediaTypeOrNull(), patientId)

        Toast.makeText(this, "Uploading...", Toast.LENGTH_SHORT).show()

        RetrofitClient.instance.uploadRecord(patientIdBody, body).enqueue(object : Callback<Any> {
            override fun onResponse(call: Call<Any>, response: Response<Any>) {
                if (response.isSuccessful) {
                    Toast.makeText(this@PatientRecordsActivity, "Upload Successful", Toast.LENGTH_SHORT).show()
                    fetchRecords() // Refresh list
                } else {
                    Toast.makeText(this@PatientRecordsActivity, "Upload Failed: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<Any>, t: Throwable) {
                Toast.makeText(this@PatientRecordsActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun getFileFromUri(uri: android.net.Uri): java.io.File? {
        try {
            val inputStream = contentResolver.openInputStream(uri) ?: return null
            val file = java.io.File(cacheDir, "temp_upload_${System.currentTimeMillis()}.jpg")
            val outputStream = java.io.FileOutputStream(file)
            inputStream.copyTo(outputStream)
            inputStream.close()
            outputStream.close()
            return file
        } catch (e: Exception) {
            e.printStackTrace()
            return null
        }
    }

    private fun fetchRecords() {
        RetrofitClient.instance.getRecords(patientId).enqueue(object : Callback<List<Record>> {
            override fun onResponse(call: Call<List<Record>>, response: Response<List<Record>>) {
                if (response.isSuccessful && response.body() != null) {
                    adapter.updateData(response.body()!!)
                }
            }

            override fun onFailure(call: Call<List<Record>>, t: Throwable) {
                Toast.makeText(this@PatientRecordsActivity, "Failed to load records", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
