package com.example.ramadan_calendar.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ramadan_calendar.R
import com.example.ramadan_calendar.ui.viewmodel.RamadanViewModel

@Composable
fun MainScreen(
    viewModel: RamadanViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Box(
        modifier = modifier.fillMaxSize()
    ) {
        // Фоновое изображение
        Image(
            painter = painterResource(id = R.drawable.ramadan_background),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Темный градиент overlay для читаемости текста
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.6f),
                            Color.Black.copy(alpha = 0.5f),
                            Color.Black.copy(alpha = 0.7f)
                        )
                    )
                )
        )
        if (uiState.isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
                color = Color.White
            )
        } else if (uiState.error != null) {
            Text(
                text = uiState.error ?: "Ошибка",
                color = Color.White,
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(16.dp)
            )
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(40.dp))

                // Селектор города
                CitySelector(
                    selectedCity = uiState.selectedCity,
                    cities = uiState.cities,
                    onCitySelected = { viewModel.selectCity(it) }
                )

                Spacer(modifier = Modifier.height(32.dp))

                // Информация о дне Рамадана
                uiState.currentDayNumber?.let { dayNumber ->
                    Text(
                        text = "Рамазон - ${dayNumber} рўз",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White.copy(alpha = 0.9f),
                        fontWeight = FontWeight.SemiBold
                    )

                    uiState.currentDay?.let { day ->
                        Text(
                            text = "${day.weekday}, ${day.date}",
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color.White.copy(alpha = 0.7f)
                        )
                    }

                    Spacer(modifier = Modifier.height(32.dp))
                }

                // Countdown таймер
                uiState.currentDay?.let {
                    CountdownTimer(countdown = uiState.countdownToIftar)

                    Spacer(modifier = Modifier.height(40.dp))

                    // Карточки времени
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        SuhurCard(
                            time = it.suhur,
                            modifier = Modifier.weight(1f)
                        )

                        IftarCard(
                            time = it.iftar,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(40.dp))
                } ?: run {
                    // Если не в период Рамадана
                    Text(
                        text = "В настоящее время не период Рамадана",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White,
                        modifier = Modifier.padding(32.dp)
                    )
                }
            }
        }
    }
}
