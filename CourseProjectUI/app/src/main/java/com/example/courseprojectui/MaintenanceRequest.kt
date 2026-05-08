package com.example.courseprojectui

data class MaintenanceRequest(
    val title: String,
    val location: String,
    val description: String,
    val priority: String,
    var status: String
)