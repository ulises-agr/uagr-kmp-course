package com.uagr.kmp.course.presentation.feature.clock.viewmodel

import com.uagr.kmp.course.domain.model.base.ErrorDialogModel
import com.uagr.kmp.course.utils.operators.StatusLoading

data class ClockUiState(
    val isLoading: StatusLoading = StatusLoading.DISMISS_LOADING,
    val mexicoTime: String = "--:--:--",
    val mexicoDate: String = "",
    val tokyoTime: String = "--:--:--",
    val tokyoDate: String = "",
    val timeDifference: String = "",

    val mexicoTemperature: String = "--",
    val mexicoHumidity: String = "--",
    val mexicoWeatherCode: Int? = null,
    val mexicoWindSpeed: String = "--",

    val tokyoTemperature: String = "--",
    val tokyoHumidity: String = "--",
    val tokyoWeatherCode: Int? = null,
    val tokyoWindSpeed: String = "--",

    val isWeatherLoading: Boolean = false,
    val weatherError: String? = null,
    val errorDialog: ErrorDialogModel? = null,
)
