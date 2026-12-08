package com.uagr.kmp.course.data.network.model.response.clock

import kotlinx.serialization.Serializable

@Serializable
data class WeatherErrorResponse(
    val error: Boolean,
    val reason: String
)