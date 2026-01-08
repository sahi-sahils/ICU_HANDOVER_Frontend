package com.example.myapplication.network

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class Patient(
    @SerializedName("patient_id") val patientId: String,
    val name: String,
    val age: String,
    val sex: String,
    val address: String,
    @SerializedName("phone_number") val phoneNumber: String,
    @SerializedName("medical_history") val medicalHistory: String
) : Serializable