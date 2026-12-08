package com.uagr.kmp.course.utils.dateformatte

import kotlinx.datetime.TimeZone
import kotlinx.datetime.offsetAt
import kotlin.time.Instant

object DateFormatterUtils {

     fun formatTime(
        hour: Int,
        minute: Int,
        second: Int
    ): String {
        return "${hour.toString().padStart(2, '0')}:" +
                "${minute.toString().padStart(2, '0')}:" +
                second.toString().padStart(2, '0')
    }

     fun calculateDifference(instant: Instant): String {
        val mexicoOffset = TimeZone.of("America/Mexico_City")
            .offsetAt(instant)
            .totalSeconds

        val tokyoOffset = TimeZone.of("Asia/Tokyo")
            .offsetAt(instant)
            .totalSeconds

        val difference = (tokyoOffset - mexicoOffset) / 3600

        return "Tokio está $difference horas adelante"
    }

}