package com.plcoding.mappers.data.network

import kotlinx.serialization.Serializable

@Serializable
data class RunDto(
    val id: Long,
    val distanceMeters: Long,
    val durationMillis: Long,
    val latitude: Float,
    val longitude: Float,
    val createdAt: Long
)
