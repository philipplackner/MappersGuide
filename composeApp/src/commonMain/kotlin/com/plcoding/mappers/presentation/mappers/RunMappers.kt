package com.plcoding.mappers.presentation.mappers

import com.plcoding.mappers.domain.model.Run
import com.plcoding.mappers.presentation.model.RunUi
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.format
import kotlinx.datetime.format.char
import kotlin.math.round

fun Run.toRunUi(): RunUi {
    val distanceKm = round((distanceMeters / 1000f) / 100f) * 100f

    val totalSeconds = duration.inWholeSeconds
    val minutes = (totalSeconds / 60).toString().padStart(2, '0')
    val seconds = (totalSeconds % 60).toString().padStart(2, '0')

    return RunUi(
        id = id,
        formattedDistance = "$distanceKm km",
        formattedDuration = "$minutes:$seconds",
        location = location,
        formattedCreatedAt = createdAt.format(
            LocalDateTime.Format {
                hour()
                char(':')
                minute()
                chars(", ")
                day()
                char(' ')
                monthNumber()
                char(' ')
                year()
            }
        )
    )
}