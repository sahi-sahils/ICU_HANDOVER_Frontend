package com.example.myapplication.network

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    val email: String,
    val password: String
)

data class LoginResponse(
    val status: String,
    val message: String,
    val data: UserData?
)

data class UserData(
    val user_id: Int,
    val full_name: String,
    val email: String,
    val role: String
)

data class SignUpRequest(
    @SerializedName("full_name") val name: String,
    val email: String,
    val password: String,
    val role: String,
    @SerializedName("phone_number") val phone: String = "" // Added as it is in PHP query
)

data class UserResponse(
    val status: String,
    val message: String
)
