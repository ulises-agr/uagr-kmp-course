package com.uagr.kmp.course.data.network.model.response.clock

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WeatherResponse(
    val latitude: Double,
    val longitude: Double,
    val timezone: String,
    val current: CurrentWeatherResponse
)

@Serializable
data class CurrentWeatherResponse(
    @SerialName("temperature_2m")
    val temperature: Double,

    @SerialName("relative_humidity_2m")
    val humidity: Int,

    @SerialName("apparent_temperature")
    val apparentTemperature: Double,

    @SerialName("weather_code")
    val weatherCode: Int,

    @SerialName("wind_speed_10m")
    val windSpeed: Double
)