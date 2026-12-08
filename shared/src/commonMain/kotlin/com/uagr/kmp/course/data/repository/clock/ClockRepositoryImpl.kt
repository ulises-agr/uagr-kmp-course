
package com.uagr.kmp.course.data.repository.clock

import com.uagr.kmp.course.data.network.datasource.clock.ClockNetworkDataSource
import com.uagr.kmp.course.domain.mapper.clock.toDomain
import com.uagr.kmp.course.domain.model.clock.ClockWeatherModel
import com.uagr.kmp.course.domain.repository.clock.ClockRepository
import com.uagr.kmp.course.utils.network.NetworkResult
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import org.koin.core.annotation.Factory

@Factory
class ClockRepositoryImpl(
    private val clockNetworkDataSource: ClockNetworkDataSource,
    private val dispatcher: CoroutineDispatcher
) : ClockRepository {

    override fun getWeather(
        latitude: Double,
        longitude: Double,
        timezone: String
    ): Flow<NetworkResult<ClockWeatherModel>> = flow {

        val result = clockNetworkDataSource.getWeather(
            latitude = latitude,
            longitude = longitude,
            timezone = timezone
        )

        when (result) {
            is NetworkResult.Success -> {
                emit(
                    NetworkResult.Success(
                        response = result.response.toDomain()
                    )
                )
            }

            is NetworkResult.Error -> {
                emit(result)
            }
        }

    }.flowOn(dispatcher)
}
