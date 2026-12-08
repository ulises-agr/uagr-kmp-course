package com.uagr.kmp.course.domain.repository.clock

import com.uagr.kmp.course.domain.model.clock.ClockWeatherModel
import com.uagr.kmp.course.utils.network.NetworkResult
import kotlinx.coroutines.flow.Flow

interface ClockRepository {

    fun getWeather(
        latitude: Double,
        longitude: Double,
        timezone: String
    ): Flow<NetworkResult<ClockWeatherModel>>
}
