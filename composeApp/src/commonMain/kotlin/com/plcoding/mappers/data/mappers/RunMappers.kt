@file:OptIn(ExperimentalTime::class)

package com.plcoding.mappers.data.mappers

import com.plcoding.mappers.data.database.RunEntity
import com.plcoding.mappers.data.network.RunDto
import com.plcoding.mappers.domain.model.Location
import com.plcoding.mappers.domain.model.Run
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.ExperimentalTime
import kotlin.time.Instant

fun RunEntity.toRun(): Run {
    return Run(
        id = id,
        distanceMeters = distanceMeters,
        duration = durationMillis.milliseconds,
        location = Location(
            latitude = latitude,
            longitude = longitude
        ),
        createdAt = Instant
            .fromEpochMilliseconds(createdAt)
            .toLocalDateTime(TimeZone.currentSystemDefault())
    )
}

fun RunDto.toRun(): Run {
    return Run(
        id = id,
        distanceMeters = distanceMeters,
        duration = durationMillis.milliseconds,
        location = Location(
            latitude = latitude,
            longitude = longitude
        ),
        createdAt = Instant
            .fromEpochMilliseconds(createdAt)
            .toLocalDateTime(TimeZone.currentSystemDefault())
    )
}