package com.plcoding.mappers.domain.model

import kotlinx.datetime.LocalDateTime
import kotlin.time.Duration

data class Run(
    val id: Long,
    val distanceMeters: Long,
    val duration: Duration,
    val location: Location,
    val createdAt: LocalDateTime
)

data class Location(
    val latitude: Float,
    val longitude: Float
)