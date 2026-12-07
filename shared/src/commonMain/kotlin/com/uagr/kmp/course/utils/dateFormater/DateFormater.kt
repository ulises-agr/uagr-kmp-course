package com.uagr.kmp.course.utils.dateFormater

object DateFormater {
    fun formatTime(
        hour: Int,
        minute: Int,
        second: Int
    ): String {
        return "${hour.toString().padStart(2, '0')}:" +
                "${minute.toString().padStart(2, '0')}:" +
                second.toString().padStart(2, '0')
    }
}