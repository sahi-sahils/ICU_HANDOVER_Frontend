package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.data.IsbarDataManager

class IsbarBackgroundActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_isbar_background)

        findViewById<ImageView>(R.id.btnBack).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnNext).setOnClickListener {
            // Save Data
            IsbarDataManager.data.history = findViewById<EditText>(R.id.etHistory).text.toString()
            IsbarDataManager.data.medications = findViewById<EditText>(R.id.etMeds).text.toString()
            IsbarDataManager.data.test_results = findViewById<EditText>(R.id.etTestResults).text.toString()
            IsbarDataManager.data.management = findViewById<EditText>(R.id.etManagement).text.toString()
            IsbarDataManager.data.reason_for_shifting = findViewById<EditText>(R.id.etReason).text.toString()

            // Navigate
            startActivity(Intent(this, IsbarAssessmentActivity::class.java))
        }
    }
}
