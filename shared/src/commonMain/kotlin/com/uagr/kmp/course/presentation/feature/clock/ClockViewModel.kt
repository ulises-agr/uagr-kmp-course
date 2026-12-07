package com.uagr.kmp.course.presentation.feature.clock

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.uagr.kmp.course.utils.dateFormater.DateFormater
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.time.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import org.koin.core.annotation.KoinViewModel

@KoinViewModel
class ClockViewModel : ViewModel() {
    private val _mexicoTime = MutableStateFlow("")
    val mexicoTime = _mexicoTime.asStateFlow()

    private val _tokyoTime = MutableStateFlow("")
    val tokyoTime = _tokyoTime.asStateFlow()

    init {
        viewModelScope.launch {
            while (isActive) {
                updateClocks()
                delay(1000L)
            }
        }
    }

    private fun updateClocks() {
        val now = Clock.System.now()
        val mexico = now.toLocalDateTime(TimeZone.of("America/Mexico_City"))
        val tokyo = now.toLocalDateTime(TimeZone.of("Asia/Tokyo"))

        _mexicoTime.value = DateFormater.formatTime(
            mexico.hour,
            mexico.minute,
            mexico.second
        )

        _tokyoTime.value = DateFormater.formatTime(
            tokyo.hour,
            tokyo.minute,
            tokyo.second
        )
    }
}