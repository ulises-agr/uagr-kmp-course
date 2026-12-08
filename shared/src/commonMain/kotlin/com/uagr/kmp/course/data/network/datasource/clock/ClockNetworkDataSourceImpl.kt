package com.uagr.kmp.course.data.network.datasource.clock

import com.uagr.kmp.course.data.network.model.response.clock.WeatherErrorResponse
import com.uagr.kmp.course.data.network.model.response.clock.WeatherResponse
import com.uagr.kmp.course.utils.network.NetworkResult
import com.uagr.kmp.course.utils.network.safeExternalApiCall
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import org.koin.core.annotation.Factory
import org.koin.core.annotation.Named

@Factory
class ClockNetworkDataSourceImpl(
    @Named("weather")
    private val httpClient: HttpClient
) : ClockNetworkDataSource {

    override suspend fun getWeather(
        latitude: Double,
        longitude: Double,
        timezone: String
    ): NetworkResult<WeatherResponse> =

        safeExternalApiCall(
            apiCall = {
                httpClient.get(
                    urlString = "https://api.open-meteo.com/v1/forecast"
                ) {
                    parameter("latitude", latitude)
                    parameter("longitude", longitude)
                    parameter(
                        "current",
                        "temperature_2m,relative_humidity_2m,apparent_temperature,weather_code,wind_speed_10m"
                    )
                    parameter("timezone", timezone)
                }
            },
            transform = { response: WeatherResponse ->
                response
            },
            getErrorMessage = { response ->
                try {
                    response.body<WeatherErrorResponse>().reason
                } catch (e: Exception) {
                    null
                }
            }
        )
}