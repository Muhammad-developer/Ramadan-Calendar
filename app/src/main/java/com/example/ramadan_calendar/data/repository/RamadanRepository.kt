package com.example.ramadan_calendar.data.repository

import android.content.Context
import com.example.ramadan_calendar.data.models.RamadanDay
import com.example.ramadan_calendar.data.models.RamadanSchedule
import com.example.ramadan_calendar.utils.TimeUtils
import com.google.gson.Gson
import java.io.InputStreamReader

class RamadanRepository(private val context: Context) {
    private var schedule: RamadanSchedule? = null

    /**
     * Загружает расписание из JSON файла
     */
    fun loadSchedule(): RamadanSchedule {
        if (schedule != null) return schedule!!

        val inputStream = context.assets.open("ramadan_schedule.json")
        val reader = InputStreamReader(inputStream)
        schedule = Gson().fromJson(reader, RamadanSchedule::class.java)
        reader.close()

        return schedule!!
    }

    /**
     * Получает список всех городов
     */
    fun getCities(): List<String> {
        val schedule = loadSchedule()
        return schedule.cities.keys.sorted()
    }

    /**
     * Получает день Рамадана для указанного города с учетом offset
     */
    fun getDayForCity(dayNumber: Int, cityName: String): RamadanDay? {
        val schedule = loadSchedule()
        val baseDay = schedule.days.find { it.day == dayNumber } ?: return null
        val city = schedule.cities[cityName] ?: return null

        // Применяем offset к временам
        val adjustedSuhur = TimeUtils.applyOffset(baseDay.suhur, city.offset)
        val adjustedIftar = TimeUtils.applyOffset(baseDay.iftar, city.offset)

        return baseDay.copy(
            suhur = adjustedSuhur,
            iftar = adjustedIftar
        )
    }

    /**
     * Получает текущий день Рамадана
     */
    fun getCurrentDay(): Int? {
        val schedule = loadSchedule()
        return TimeUtils.getCurrentRamadanDay(schedule.startDate)
    }

    /**
     * Получает данные текущего дня для города
     */
    fun getCurrentDayForCity(cityName: String): RamadanDay? {
        val currentDay = getCurrentDay() ?: return null
        return getDayForCity(currentDay, cityName)
    }
}
