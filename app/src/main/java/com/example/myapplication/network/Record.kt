package com.example.myapplication.network

import com.google.gson.annotations.SerializedName

data class Record(
    val id: Int,
    @SerializedName("file_path") val filePath: String,
    val description: String?,
    @SerializedName("created_at") val createdAt: String
)
