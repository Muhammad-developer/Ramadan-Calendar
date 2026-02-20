package com.example.ramadan_calendar.data.models

data class City(
    val name: String,
    val offset: Int // Разница в минутах: отрицательное = раньше, положительное = позже
)
