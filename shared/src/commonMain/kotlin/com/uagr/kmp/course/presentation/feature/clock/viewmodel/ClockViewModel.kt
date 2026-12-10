package com.uagr.kmp.course.presentation.feature.clock.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.uagr.kmp.course.domain.model.base.ErrorDialogModel
import com.uagr.kmp.course.domain.model.clock.ClockWeatherModel
import com.uagr.kmp.course.domain.usecase.clock.GetClockWeatherUseCase
import com.uagr.kmp.course.utils.dateformatte.DateFormatterUtils
import com.uagr.kmp.course.utils.network.NetworkResult
import com.uagr.kmp.course.utils.operators.StatusLoading
import course.shared.generated.resources.Res
import course.shared.generated.resources.accept
import course.shared.generated.resources.error
import course.shared.generated.resources.please_try_again_later
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import org.jetbrains.compose.resources.getString
import org.koin.core.annotation.KoinViewModel
import kotlin.time.Clock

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
                updateWeather()
                delay(15 * 60 * 1000L)
            }
        }
    }

    private suspend fun updateWeather() {

        _uiState.update {
            it.copy(
                isWeatherLoading = true,
                weatherError = null,
                isLoading = StatusLoading.SHOW_LOADING
            )
        }

        try {
            coroutineScope {
                val mexicoDeferred = async {
                    updateCityWeather(
                        latitude = 19.4326,
                        longitude = -99.1332,
                        timezone = "America/Mexico_City",
                        isMexico = true
                    )
                }
                val tokyoDeferred = async {
                    updateCityWeather(
                        latitude = 35.6762,
                        longitude = 139.6503,
                        timezone = "Asia/Tokyo",
                        isMexico = false
                    )
                }
                mexicoDeferred.await()
                tokyoDeferred.await()
            }

        } finally {
            _uiState.update { state ->
                state.copy(
                    isWeatherLoading = false,
                    isLoading = StatusLoading.DISMISS_LOADING
                )
            }
        }
    }

    private suspend fun updateCityWeather(
        latitude: Double,
        longitude: Double,
        timezone: String,
        isMexico: Boolean
    ) {
        try {
            getClockWeatherUseCase(
                latitude = latitude,
                longitude = longitude,
                timezone = timezone
            ).catch {
                val dialog = setErrorDialog()
                _uiState.update { state ->
                    state.copy(errorDialog = dialog)
                }
            }.collect { result ->
                when (result) {

                    is NetworkResult.Success -> {
                        updateWeatherState(
                            weather = result.response,
                            isMexico = isMexico
                        )
                    }

                    is NetworkResult.Error -> {
                        updateWeatherState(null, isMexico = isMexico)
                        val dialog = setErrorDialog()

                        _uiState.update {
                            it.copy(errorDialog = dialog)
                        }
                    }
                }
            }

        } catch (exception: CancellationException) {
            throw exception
        }
    }

    private fun updateWeatherState(
        weather: ClockWeatherModel?,
        isMexico: Boolean
    ) {
        _uiState.update { currentState ->

            if (isMexico) {
                currentState.copy(
                    mexicoTemperature = weather?.let {
                        "${it.temperature} °C"
                    } ?: currentState.mexicoTemperature,
                    mexicoHumidity = weather?.let {
                        "${it.humidity}%"
                    } ?: currentState.mexicoHumidity,
                    mexicoWeatherCode = weather?.weatherCode
                        ?: currentState.mexicoWeatherCode,
                    mexicoWindSpeed = weather?.let {
                        "${it.windSpeed} km/h"
                    } ?: currentState.mexicoWindSpeed
                )
            } else {
                currentState.copy(
                    tokyoTemperature = weather?.let {
                        "${it.temperature} °C"
                    } ?: currentState.tokyoTemperature,
                    tokyoHumidity = weather?.let {
                        "${it.humidity}%"
                    } ?: currentState.tokyoHumidity,
                    tokyoWeatherCode = weather?.weatherCode
                        ?: currentState.tokyoWeatherCode,
                    tokyoWindSpeed = weather?.let {
                        "${it.windSpeed} km/h"
                    } ?: currentState.tokyoWindSpeed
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
