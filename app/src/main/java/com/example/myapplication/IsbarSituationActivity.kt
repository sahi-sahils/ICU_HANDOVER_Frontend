package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.data.IsbarDataManager

class IsbarSituationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_isbar_situation)

        findViewById<ImageView>(R.id.btnBack).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnNext).setOnClickListener {
            // Save Data
            IsbarDataManager.data.condition_desc = findViewById<EditText>(R.id.etCondition).text.toString()
            IsbarDataManager.data.comorbidities = findViewById<EditText>(R.id.etComorbidities).text.toString()

            // Navigate
            startActivity(Intent(this, IsbarBackgroundActivity::class.java))
        }
    }
}
