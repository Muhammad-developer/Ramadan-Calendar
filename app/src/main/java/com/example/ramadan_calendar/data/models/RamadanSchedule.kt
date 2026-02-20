package com.example.ramadan_calendar.data.models

data class RamadanSchedule(
    val ramadanYear: Int,
    val startDate: String,
    val baseCity: String,
    val days: List<RamadanDay>,
    val cities: Map<String, City>
)
