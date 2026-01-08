package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.data.IsbarDataManager
import com.example.myapplication.network.RetrofitClient
import com.example.myapplication.network.UserResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class IsbarRecommendationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_isbar_recommendation)

        findViewById<ImageView>(R.id.btnBack).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnSubmit).setOnClickListener {
            // Save Data
            IsbarDataManager.data.opinion_needed = findViewById<EditText>(R.id.etOpinion).text.toString()
            IsbarDataManager.data.procedures_todo = findViewById<EditText>(R.id.etProceduresTodo).text.toString()
            IsbarDataManager.data.investigations = findViewById<EditText>(R.id.etInvestigations).text.toString()
            IsbarDataManager.data.monitoring = findViewById<EditText>(R.id.etMonitoring).text.toString()
            IsbarDataManager.data.opinion_pending = findViewById<EditText>(R.id.etOpinionPending).text.toString()
            IsbarDataManager.data.orders_pending = findViewById<EditText>(R.id.etOrdersPending).text.toString()
            IsbarDataManager.data.counselling_done = findViewById<EditText>(R.id.etCounselling).text.toString()
            IsbarDataManager.data.outcome = findViewById<EditText>(R.id.etOutcome).text.toString()
            IsbarDataManager.data.handed_over_to = findViewById<EditText>(R.id.etHandedOver).text.toString()

            // Submit to Backend
            submitToBackend()
        }
    }

    private fun submitToBackend() {
        RetrofitClient.instance.saveIsbar(IsbarDataManager.data).enqueue(object : Callback<UserResponse> {
            override fun onResponse(call: Call<UserResponse>, response: Response<UserResponse>) {
                if (response.isSuccessful && response.body()?.status == "success") {
                    Toast.makeText(this@IsbarRecommendationActivity, "ISBAR Submitted Successfully!", Toast.LENGTH_SHORT).show()
                    
                    // Clear Data
                    IsbarDataManager.reset()

                    // Return to Dashboard
                    val intent = Intent(this@IsbarRecommendationActivity, DashboardActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(this@IsbarRecommendationActivity, "Failed: ${response.body()?.message}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<UserResponse>, t: Throwable) {
                Toast.makeText(this@IsbarRecommendationActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
