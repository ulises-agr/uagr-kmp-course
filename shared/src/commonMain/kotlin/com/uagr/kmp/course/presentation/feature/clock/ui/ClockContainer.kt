package com.uagr.kmp.course.presentation.feature.clock.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.uagr.kmp.course.presentation.feature.clock.viewmodel.ClockUiState

@Composable
fun ClockContainer(
    uiState: ClockUiState,
    onBackClick: () -> Unit = {}
) {
    Scaffold { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {

            Text(
                text = "← Regresar",
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        onBackClick()
                    },
                style = MaterialTheme.typography.bodyLarge
            )

            Text(
                text = "RELOJ MUNDIAL",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(32.dp))

            ClockCard(
                city = "Ciudad de México 🇲🇽",
                time = uiState.mexicoTime,
                date = uiState.mexicoDate,
                timeZone = "America/Mexico_City",
                temperature = uiState.mexicoTemperature,
                humidity = uiState.mexicoHumidity,
                windSpeed = uiState.mexicoWindSpeed
            )

            Spacer(modifier = Modifier.height(20.dp))

            ClockCard(
                city = "Tokio 🇯🇵",
                time = uiState.tokyoTime,
                date = uiState.tokyoDate,
                timeZone = "Asia/Tokyo",
                temperature = uiState.tokyoTemperature,
                humidity = uiState.tokyoHumidity,
                windSpeed = uiState.tokyoWindSpeed
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = uiState.timeDifference,
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (uiState.isWeatherLoading) {
                CircularProgressIndicator()

                Text(
                    text = "Actualizando clima...",
                    style = MaterialTheme.typography.bodySmall
                )
            }

            uiState.weatherError?.let { error ->
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
private fun ClockCard(
    city: String,
    time: String,
    date: String,
    timeZone: String,
    temperature: String,
    humidity: String,
    windSpeed: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = city,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = time,
                fontSize = 38.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = date,
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = timeZone,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "CLIMA ACTUAL",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "🌡 Temperatura: $temperature")
            Text(text = "💧 Humedad: $humidity")
            Text(text = "💨 Viento: $windSpeed")
        }
    }
}

@Preview
@Composable
fun ClockContainerPreview() {
    MaterialTheme {
        ClockContainer(
            uiState = ClockUiState(
                mexicoTime = "14:30:25",
                mexicoDate = "2026-11-30",
                tokyoTime = "05:30:25",
                tokyoDate = "2026-12-01",
                timeDifference = "Tokio está 15 horas adelante",
                mexicoTemperature = "22.5 °C",
                mexicoHumidity = "45%",
                mexicoWindSpeed = "12 km/h",
                tokyoTemperature = "12.0 °C",
                tokyoHumidity = "60%",
                tokyoWindSpeed = "8 km/h"
            )
        )
    }
}
