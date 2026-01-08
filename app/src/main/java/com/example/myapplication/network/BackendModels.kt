package com.example.myapplication.network

import com.google.gson.annotations.SerializedName

data class DutyRosterRequest(
    val date: String,
    val shift: String,
    @SerializedName("staff_name") val staffName: String,
    val role: String
)

data class DutyRosterResponse(
    val status: String,
    val date: String,
    val roster: List<RosterItem>
)

data class RosterItem(
    @SerializedName("staff_name") val staffName: String,
    val role: String,
    val shift: String
)

data class TaskResponse(
    val status: String,
    val tasks: List<TaskItemBackend>
)

data class TaskItemBackend(
    val id: Int,
    @SerializedName("patient_id") val patientId: String,
    val description: String,
    @SerializedName("is_completed") val isCompleted: Boolean
)

data class HandoverRequest(
    @SerializedName("patient_id") val patientId: String,
    @SerializedName("given_by") val givenBy: String,
    @SerializedName("taken_by") val takenBy: String,
    val details: String
)

data class HandoverResponse(
    val status: String,
    @SerializedName("patient_id") val patientId: String,
    val handovers: List<HandoverItem>
)

data class HandoverItem(
    @SerializedName("given_by") val givenBy: String,
    @SerializedName("taken_by") val takenBy: String,
    val details: String,
    @SerializedName("created_at") val createdAt: String
)
