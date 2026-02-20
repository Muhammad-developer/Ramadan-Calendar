package com.example.ramadan_calendar.data.models

data class RamadanDay(
    val day: Int,
    val date: String,
    val weekday: String,
    val suhur: String,
    val iftar: String
)
