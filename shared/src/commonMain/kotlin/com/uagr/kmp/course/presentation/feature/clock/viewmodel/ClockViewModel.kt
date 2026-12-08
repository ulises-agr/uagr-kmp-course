
package com.uagr.kmp.course.presentation.feature.clock.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.uagr.kmp.course.domain.model.base.ErrorDialogModel
import com.uagr.kmp.course.domain.usecase.clock.GetClockWeatherUseCase
import com.uagr.kmp.course.utils.dateformatte.DateFormatterUtils
import com.uagr.kmp.course.utils.network.NetworkResult
import com.uagr.kmp.course.utils.operators.StatusLoading
import course.shared.generated.resources.Res
import course.shared.generated.resources.accept
import course.shared.generated.resources.error
import course.shared.generated.resources.please_try_again_later
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import org.jetbrains.compose.resources.getString
import kotlin.time.Clock
import org.koin.core.annotation.KoinViewModel

@KoinViewModel
class ClockViewModel(
    private val getClockWeatherUseCase: GetClockWeatherUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ClockUiState())
    val uiState: StateFlow<ClockUiState> = _uiState.asStateFlow()

    init {
        startClock()
        startWeatherUpdates()
    }

    // Actualiza el reloj cada segundo
    private fun startClock() {
        viewModelScope.launch {
            while (true) {
                updateClock()
                delay(1000L)
            }
        }
    }

    private fun updateClock() {
        val currentInstant = Clock.System.now()

        val mexicoDateTime = currentInstant.toLocalDateTime(
            TimeZone.of("America/Mexico_City")
        )

        val tokyoDateTime = currentInstant.toLocalDateTime(
            TimeZone.of("Asia/Tokyo")
        )

        val difference =
            DateFormatterUtils.calculateDifference(currentInstant)

        _uiState.update { currentState ->
            currentState.copy(
                mexicoTime = DateFormatterUtils.formatTime(
                    mexicoDateTime.hour,
                    mexicoDateTime.minute,
                    mexicoDateTime.second
                ),
                mexicoDate = mexicoDateTime.date.toString(),

                tokyoTime = DateFormatterUtils.formatTime(
                    tokyoDateTime.hour,
                    tokyoDateTime.minute,
                    tokyoDateTime.second
                ),
                tokyoDate = tokyoDateTime.date.toString(),

                timeDifference = difference
            )
        }
    }

    // Consulta el clima cada 15 minutos
    private fun startWeatherUpdates() {
        viewModelScope.launch {
            while (true) {
                updateMexicoWeather()
                delay(15 * 60 * 1000L)
            }
        }
    }

    private suspend fun updateMexicoWeather() {

        _uiState.update {
            it.copy(
                isWeatherLoading = true,
                weatherError = null
            )
        }

        // Ciudad de México
        getClockWeatherUseCase(
            latitude = 19.4326,
            longitude = -99.1332,
            timezone = "America/Mexico_City"
        ).onStart {
            _uiState.update { state -> state.copy(isLoading = StatusLoading.SHOW_LOADING) }
        }.catch {
            _uiState.update { state ->
                state.copy(
                    isLoading = StatusLoading.DISMISS_LOADING,
                    errorDialog = setErrorDialog(),
                )
            }
        }.collect { mexicoResult ->
            val mexicoWeather = when (mexicoResult) {
                is NetworkResult.Success -> mexicoResult.response
                is NetworkResult.Error -> null
            }
            _uiState.update { currentState ->
                currentState.copy(

                    mexicoTemperature = mexicoWeather?.let {
                        "${it.temperature} °C"
                    } ?: currentState.mexicoTemperature,

                    mexicoHumidity = mexicoWeather?.let {
                        "${it.humidity}%"
                    } ?: currentState.mexicoHumidity,

                    mexicoWeatherCode = mexicoWeather?.weatherCode
                        ?: currentState.mexicoWeatherCode,

                    mexicoWindSpeed = mexicoWeather?.let {
                        "${it.windSpeed} km/h"
                    } ?: currentState.mexicoWindSpeed,
                )
            }
            updateTokioWeather()
        }
    }


    private suspend fun updateTokioWeather() {
        // Tokio
        getClockWeatherUseCase(
            latitude = 35.6762,
            longitude = 139.6503,
            timezone = "Asia/Tokyo"
        ).onStart {
            _uiState.update { state -> state.copy(isLoading = StatusLoading.SHOW_LOADING) }
        }.catch {
            _uiState.update { state ->
                state.copy(
                    isLoading = StatusLoading.DISMISS_LOADING,
                    errorDialog = setErrorDialog(),
                )
            }
        }.collect { tokioResult ->

            val tokyoWeather = when (tokioResult) {
                is NetworkResult.Success -> tokioResult.response
                is NetworkResult.Error -> null
            }
            _uiState.update { currentState ->
                currentState.copy(
                    tokyoTemperature = tokyoWeather?.let {
                        "${it.temperature} °C"
                    } ?: currentState.tokyoTemperature,

                    tokyoHumidity = tokyoWeather?.let {
                        "${it.humidity}%"
                    } ?: currentState.tokyoHumidity,

                    tokyoWeatherCode = tokyoWeather?.weatherCode
                        ?: currentState.tokyoWeatherCode,

                    tokyoWindSpeed = tokyoWeather?.let {
                        "${it.windSpeed} km/h"
                    } ?: currentState.tokyoWindSpeed,

                    isWeatherLoading = false,
                    isLoading = StatusLoading.DISMISS_LOADING
                )
            }
        }
    }
    private suspend fun setErrorDialog(message: String? = null): ErrorDialogModel =
        ErrorDialogModel(
            title = getString(resource = Res.string.error),
            message = message ?: getString(resource = Res.string.please_try_again_later),
            primaryButtonText = getString(resource = Res.string.accept),
        )

    fun dismissErrorDialog() = viewModelScope.launch {
        _uiState.update { state -> state.copy(errorDialog = null) }
    }
}
