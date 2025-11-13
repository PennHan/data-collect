package com.example.myapp.data

data class NetworkRequest(
    val method: String,
    val status: Int,
    val url: String,
    val time: String,
    val duration: String,
    val size: String
)