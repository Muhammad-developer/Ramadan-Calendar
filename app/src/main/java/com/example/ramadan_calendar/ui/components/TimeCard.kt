package com.example.ramadan_calendar.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TimeCard(
    title: String,
    time: String,
    icon: ImageVector,
    iconTint: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        color = Color.White.copy(alpha = 0.15f), // Прозрачный стеклянный эффект
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.3f)) // Тонкая белая обводка
    ) {
        Column(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = time,
                style = MaterialTheme.typography.displayMedium.copy(
                    fontSize = 44.sp,
                    fontWeight = FontWeight.Bold
                ),
                color = Color.White
            )

            Spacer(modifier = Modifier.height(12.dp))

            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(36.dp)
            )
        }
    }
}

@Composable
fun SuhurCard(time: String, modifier: Modifier = Modifier) {
    TimeCard(
        title = "Сухур",
        time = time,
        icon = Icons.Default.WbSunny,
        iconTint = Color(0xFFFFB74D), // Оранжевый оттенок для иконки солнца
        modifier = modifier
    )
}

@Composable
fun IftarCard(time: String, modifier: Modifier = Modifier) {
    TimeCard(
        title = "Ифтар",
        time = time,
        icon = Icons.Default.DarkMode,
        iconTint = Color(0xFFCE93D8), // Фиолетовый оттенок для иконки луны
        modifier = modifier
    )
}
