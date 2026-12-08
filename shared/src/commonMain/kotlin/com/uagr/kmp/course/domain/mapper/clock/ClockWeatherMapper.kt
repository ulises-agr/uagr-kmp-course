package com.uagr.kmp.course.domain.mapper.clock

import com.uagr.kmp.course.data.network.model.response.clock.WeatherResponse
import com.uagr.kmp.course.domain.model.clock.ClockWeatherModel

fun WeatherResponse.toDomain(): ClockWeatherModel {
    return ClockWeatherModel(
        temperature = current.temperature,
        humidity = current.humidity,
        apparentTemperature = current.apparentTemperature,
        weatherCode = current.weatherCode,
        windSpeed = current.windSpeed
    )
}
