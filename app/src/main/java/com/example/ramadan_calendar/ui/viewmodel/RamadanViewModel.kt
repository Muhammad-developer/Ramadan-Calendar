package com.example.ramadan_calendar.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ramadan_calendar.data.models.RamadanDay
import com.example.ramadan_calendar.data.repository.RamadanRepository
import com.example.ramadan_calendar.utils.PreferencesManager
import com.example.ramadan_calendar.utils.TimeUtils
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class RamadanUiState(
    val selectedCity: String = "Душанбе",
    val currentDay: RamadanDay? = null,
    val currentDayNumber: Int? = null,
    val cities: List<String> = emptyList(),
    val countdownToIftar: String = "00:00:00",
    val isLoading: Boolean = true,
    val error: String? = null
)

class RamadanViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = RamadanRepository(application)
    private val preferencesManager = PreferencesManager(application)

    private val _uiState = MutableStateFlow(RamadanUiState())
    val uiState: StateFlow<RamadanUiState> = _uiState.asStateFlow()

    private var countdownJob: Job? = null

    init {
        loadInitialData()
    }

    private fun loadInitialData() {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true)

                // Загружаем список городов
                val cities = repository.getCities()

                // Получаем сохраненный город
                val savedCity = preferencesManager.getSelectedCity()

                // Получаем текущий день Рамадана ТОЛЬКО по календарной дате
                val currentDayNumber = repository.getCurrentDay()

                // Получаем данные для выбранного города
                val currentDay = if (currentDayNumber != null) {
                    repository.getDayForCity(currentDayNumber, savedCity)
                } else null

                _uiState.value = _uiState.value.copy(
                    cities = cities,
                    selectedCity = savedCity,
                    currentDayNumber = currentDayNumber,
                    currentDay = currentDay,
                    isLoading = false
                )

                // Запускаем countdown таймер
                if (currentDay != null && currentDayNumber != null) {
                    startCountdownForDay(currentDayNumber, savedCity)
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Ошибка загрузки данных: ${e.message}"
                )
            }
        }
    }

    fun selectCity(cityName: String) {
        viewModelScope.launch {
            try {
                // Сохраняем выбор
                preferencesManager.saveSelectedCity(cityName)

                // Обновляем данные для нового города
                val currentDayNumber = _uiState.value.currentDayNumber
                val currentDay = if (currentDayNumber != null) {
                    repository.getDayForCity(currentDayNumber, cityName)
                } else null

                _uiState.value = _uiState.value.copy(
                    selectedCity = cityName,
                    currentDay = currentDay
                )

                // Перезапускаем countdown для нового города
                countdownJob?.cancel()
                if (currentDayNumber != null) {
                    startCountdownForDay(currentDayNumber, cityName)
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = "Ошибка смены города: ${e.message}"
                )
            }
        }
    }

    private fun startCountdownForDay(dayNumber: Int, cityName: String) {
        countdownJob?.cancel()
        countdownJob = viewModelScope.launch {
            var secondsCounter = 0

            while (true) {
                // Каждые 60 секунд проверяем не изменился ли день по календарю
                if (secondsCounter >= 60) {
                    val newDayNumber = repository.getCurrentDay()
                    if (newDayNumber != null && newDayNumber != dayNumber) {
                        // Наступил новый день по календарю
                        startCountdownForDay(newDayNumber, cityName)
                        return@launch
                    }
                    secondsCounter = 0
                }

                // Получаем данные текущего дня
                val currentDayData = repository.getDayForCity(dayNumber, cityName)

                if (currentDayData != null) {
                    val timeUntilCurrentIftar = TimeUtils.getTimeUntil(currentDayData.iftar)

                    if (timeUntilCurrentIftar > 0) {
                        // Ифтар текущего дня еще не наступил
                        val formattedTime = TimeUtils.formatMillisToTime(timeUntilCurrentIftar)
                        _uiState.value = _uiState.value.copy(countdownToIftar = formattedTime)
                    } else {
                        // Ифтар текущего дня уже прошел
                        // Показываем countdown до Ифтара СЛЕДУЮЩЕГО дня
                        val nextDay = dayNumber + 1

                        if (nextDay <= 30) {
                            val nextDayData = repository.getDayForCity(nextDay, cityName)
                            if (nextDayData != null) {
                                // Вычисляем время до Ифтара следующего дня
                                val timeUntilNextIftar = TimeUtils.getTimeUntilNextDay(nextDayData.iftar)
                                val formattedTime = TimeUtils.formatMillisToTime(timeUntilNextIftar)
                                _uiState.value = _uiState.value.copy(countdownToIftar = formattedTime)
                            }
                        } else {
                            // Рамадан закончился
                            _uiState.value = _uiState.value.copy(countdownToIftar = "00:00:00")
                        }
                    }
                }

                delay(1000)
                secondsCounter++
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        countdownJob?.cancel()
    }
}
