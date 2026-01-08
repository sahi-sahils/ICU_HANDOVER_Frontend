package com.example.myapplication.network

data class DashboardResponse(
    val message: String,
    val stats: Stats
)

data class Stats(
    val patients: Int,
    val tasks: Int,
    val risk_alerts: Int
)
