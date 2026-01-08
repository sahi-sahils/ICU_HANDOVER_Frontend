package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.network.RetrofitClient
import com.example.myapplication.network.SignUpRequest
import com.example.myapplication.network.UserResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class SignUpActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_up)

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val etName = findViewById<EditText>(R.id.etName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        
        // Role Selection Views
        val layoutRole = findViewById<android.view.View>(R.id.layoutRole)
        val tvRole = findViewById<TextView>(R.id.tvRole)
        
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)
        val btnSignUp = findViewById<Button>(R.id.btnSignUp)
        val tvGoToLogin = findViewById<TextView>(R.id.tvGoToLogin)

        var selectedRole: String = ""

        layoutRole.setOnClickListener {
            val popup = android.widget.PopupMenu(this, layoutRole)
            popup.menu.add("Nurse")
            popup.menu.add("Senior Doctor")
            popup.menu.add("Junior Doctor")
            
            popup.setOnMenuItemClickListener { item ->
                selectedRole = item.title.toString()
                tvRole.text = selectedRole
                tvRole.setTextColor(android.graphics.Color.BLACK)
                true
            }
            popup.show()
        }

        btnBack.setOnClickListener { finish() }

        tvGoToLogin.setOnClickListener {
            finish() // Go back to Login
        }

        btnSignUp.setOnClickListener {
            val name = etName.text.toString()
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()
            val confirmPassword = etConfirmPassword.text.toString()

            if (name.isEmpty() || email.isEmpty() || selectedRole.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val request = SignUpRequest(name, email, password, selectedRole)
            RetrofitClient.instance.signUp(request).enqueue(object : Callback<UserResponse> {
                override fun onResponse(call: Call<UserResponse>, response: Response<UserResponse>) {
                    if (response.isSuccessful) {
                        val userResponse = response.body()
                        if (userResponse != null && userResponse.status == "success") {
                            Toast.makeText(this@SignUpActivity, "Registration Successful!", Toast.LENGTH_SHORT).show()
                            Toast.makeText(this@SignUpActivity, "Registration Successful! Please Login.", Toast.LENGTH_SHORT).show()
                            // Explicitly go to LoginActivity
                            val intent = Intent(this@SignUpActivity, LoginActivity::class.java)
                            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
                            startActivity(intent)
                            finish()
                        } else {
                             Toast.makeText(this@SignUpActivity, userResponse?.message ?: "Registration Failed", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        Toast.makeText(this@SignUpActivity, "Registration Failed: ${response.code()}", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<UserResponse>, t: Throwable) {
                    Toast.makeText(this@SignUpActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
        }
    }
}
