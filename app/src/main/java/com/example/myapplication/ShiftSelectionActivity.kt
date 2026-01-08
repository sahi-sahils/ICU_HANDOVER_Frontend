package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class ShiftSelectionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shift_selection)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnMorning = findViewById<Button>(R.id.btnMorning)
        val btnEvening = findViewById<Button>(R.id.btnEvening)
        val btnNight = findViewById<Button>(R.id.btnNight)

        btnBack.setOnClickListener {
            finish()
        }

        val onShiftSelected = { shift: String ->
            val resultIntent = Intent()
            resultIntent.putExtra("selected_shift", shift)
            setResult(RESULT_OK, resultIntent)
            finish()
        }

        btnMorning.setOnClickListener { onShiftSelected("MORNING") }
        btnEvening.setOnClickListener { onShiftSelected("EVENING") }
        btnNight.setOnClickListener { onShiftSelected("NIGHT") }
    }
}
