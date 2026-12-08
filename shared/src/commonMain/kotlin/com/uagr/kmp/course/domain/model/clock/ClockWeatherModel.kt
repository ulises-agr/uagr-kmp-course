package com.uagr.kmp.course.domain.model.clock

data class ClockWeatherModel(
    val temperature: Double,
    val humidity: Int,
    val apparentTemperature: Double,
    val weatherCode: Int,
    val windSpeed: Double
)
