
package com.uagr.kmp.course.domain.usecase.clock

import com.uagr.kmp.course.domain.model.clock.ClockWeatherModel
import com.uagr.kmp.course.domain.repository.clock.ClockRepository
import com.uagr.kmp.course.utils.network.NetworkResult
import kotlinx.coroutines.flow.Flow
import org.koin.core.annotation.Factory

@Factory
class GetClockWeatherUseCase(
    private val clockRepository: ClockRepository
) {

    operator fun invoke(
        latitude: Double,
        longitude: Double,
        timezone: String
    ): Flow<NetworkResult<ClockWeatherModel>> {

        return clockRepository.getWeather(
            latitude = latitude,
            longitude = longitude,
            timezone = timezone
        )
    }
}
