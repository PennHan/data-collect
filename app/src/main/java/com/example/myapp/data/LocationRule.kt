package com.example.myapp.data

import androidx.compose.ui.graphics.vector.ImageVector

data class LocationRule(
    val icon: ImageVector,
    val title: String,
    val subtitle: String,
    val enabled: Boolean
)