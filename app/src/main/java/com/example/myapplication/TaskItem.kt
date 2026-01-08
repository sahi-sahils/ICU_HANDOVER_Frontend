package com.example.myapplication

import com.google.gson.annotations.SerializedName

data class TaskItem(
    var id: Int = 0,
    @SerializedName("patient_id") var patientId: String = "",
    var description: String,
    @SerializedName("is_completed") var isCompleted: Boolean = false
)
