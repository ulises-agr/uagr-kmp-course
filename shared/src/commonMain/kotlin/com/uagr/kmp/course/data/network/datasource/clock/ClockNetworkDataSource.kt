
package com.uagr.kmp.course.data.network.datasource.clock

import com.uagr.kmp.course.data.network.model.response.clock.WeatherResponse
import com.uagr.kmp.course.utils.network.NetworkResult

interface ClockNetworkDataSource {

    suspend fun getWeather(
        latitude: Double,
        longitude: Double,
        timezone: String
    ): NetworkResult<WeatherResponse>
}
