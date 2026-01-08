package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.data.IsbarDataManager

class IsbarAssessmentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_isbar_assessment)

        findViewById<ImageView>(R.id.btnBack).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnNext).setOnClickListener {
            // Save Data
            IsbarDataManager.data.airway = findViewById<EditText>(R.id.etAirway).text.toString()
            IsbarDataManager.data.breathing = findViewById<EditText>(R.id.etBreathing).text.toString()
            IsbarDataManager.data.circulation = findViewById<EditText>(R.id.etCirculation).text.toString()
            IsbarDataManager.data.disability = findViewById<EditText>(R.id.etDisability).text.toString()
            IsbarDataManager.data.vitals = findViewById<EditText>(R.id.etVitals).text.toString()
            IsbarDataManager.data.complaints_last_shift = findViewById<EditText>(R.id.etComplaintsLastShift).text.toString()
            IsbarDataManager.data.events_last_shift = findViewById<EditText>(R.id.etEventsLastShift).text.toString()
            IsbarDataManager.data.current_issues = findViewById<EditText>(R.id.etCurrentIssues).text.toString()
            IsbarDataManager.data.procedure_done = findViewById<EditText>(R.id.etProceduresDone).text.toString()
            IsbarDataManager.data.events_current_shift = findViewById<EditText>(R.id.etEventsCurrentShift).text.toString()
            IsbarDataManager.data.meds_changed = findViewById<EditText>(R.id.etMedsChanged).text.toString()
            IsbarDataManager.data.interpretation = findViewById<EditText>(R.id.etInterpretation).text.toString()
            IsbarDataManager.data.diagnosis = findViewById<EditText>(R.id.etDiagnosis).text.toString()

            // Navigate
            startActivity(Intent(this, IsbarRecommendationActivity::class.java))
        }
    }
}
