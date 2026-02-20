package com.example.ramadan_calendar.utils

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

object TimeUtils {
    /**
     * Применяет offset к времени
     * @param time время в формате "HH:mm"
     * @param offsetMinutes смещение в минутах (- для раньше, + для позже)
     * @return новое время в формате "HH:mm"
     */
    fun applyOffset(time: String, offsetMinutes: Int): String {
        val parts = time.split(":")
        if (parts.size != 2) return time

        val calendar = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, parts[0].toInt())
            set(Calendar.MINUTE, parts[1].toInt())
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
            add(Calendar.MINUTE, offsetMinutes)
        }

        return String.format("%02d:%02d", calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE))
    }

    /**
     * Вычисляет разницу в миллисекундах между текущим временем и целевым временем сегодня
     * @param targetTime время в формате "HH:mm"
     * @return разница в миллисекундах (0 если время уже прошло)
     */
    fun getTimeUntil(targetTime: String): Long {
        val parts = targetTime.split(":")
        if (parts.size != 2) return 0

        val now = Calendar.getInstance()
        val target = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, parts[0].toInt())
            set(Calendar.MINUTE, parts[1].toInt())
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }

        val diff = target.timeInMillis - now.timeInMillis

        // Если время уже прошло сегодня, возвращаем 0
        return if (diff < 0) 0 else diff
    }

    /**
     * Вычисляет разницу в миллисекундах между текущим временем и целевым временем ЗАВТРАШНЕГО дня
     * @param targetTime время в формате "HH:mm"
     * @return разница в миллисекундах
     */
    fun getTimeUntilNextDay(targetTime: String): Long {
        val parts = targetTime.split(":")
        if (parts.size != 2) return 0

        val now = Calendar.getInstance()
        val target = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, parts[0].toInt())
            set(Calendar.MINUTE, parts[1].toInt())
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
            // Добавляем 1 день
            add(Calendar.DAY_OF_MONTH, 1)
        }

        return target.timeInMillis - now.timeInMillis
    }

    /**
     * Форматирует миллисекунды в строку формата "HH:MM:SS"
     */
    fun formatMillisToTime(millis: Long): String {
        val seconds = (millis / 1000) % 60
        val minutes = (millis / (1000 * 60)) % 60
        val hours = (millis / (1000 * 60 * 60)) % 24

        return String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, seconds)
    }

    /**
     * Получает текущий день Рамадана на основе стартовой даты
     * @param startDate дата начала в формате "yyyy-MM-dd"
     * @return номер дня (1-30) или null если не в период Рамадана
     */
    fun getCurrentRamadanDay(startDate: String): Int? {
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val start = dateFormat.parse(startDate) ?: return null
        val now = Date()

        val diffMillis = now.time - start.time
        val diffDays = (diffMillis / (1000 * 60 * 60 * 24)).toInt() + 1

        return if (diffDays in 1..30) diffDays else null
    }

    /**
     * Парсит время в миллисекунды с начала дня
     */
    fun parseTimeToMillis(time: String): Long {
        val parts = time.split(":")
        if (parts.size != 2) return 0
        val hours = parts[0].toLongOrNull() ?: 0
        val minutes = parts[1].toLongOrNull() ?: 0
        return (hours * 60 + minutes) * 60 * 1000
    }
}
