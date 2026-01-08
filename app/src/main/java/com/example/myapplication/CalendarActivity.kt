package com.example.myapplication

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.CalendarView
import androidx.appcompat.app.AppCompatActivity
import android.view.View
import android.content.Intent
import android.widget.Button
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class CalendarActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calendar)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val tvSelectedDate = findViewById<TextView>(R.id.tvSelectedDate)
        val calendarView = findViewById<CalendarView>(R.id.calendarView)

        btnBack.setOnClickListener {
            finish()
        }

        // Set initial date
        val sdf = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
        tvSelectedDate.text = sdf.format(Calendar.getInstance().time)

        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            val calendar = Calendar.getInstance()
            calendar.set(year, month, dayOfMonth)
            val dateStr = sdf.format(calendar.time)
            tvSelectedDate.text = dateStr

            // Navigate to Duty Roster on date click
            val intent = Intent(this, DutyRosterActivity::class.java)
            intent.putExtra("selected_date", dateStr)
            startActivity(intent)
        }
    }
}
