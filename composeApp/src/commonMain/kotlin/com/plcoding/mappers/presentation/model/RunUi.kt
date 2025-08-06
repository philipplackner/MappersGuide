package com.plcoding.mappers.presentation.model

import com.plcoding.mappers.domain.model.Location

data class RunUi(
    val id: Long,
    val formattedDistance: String,
    val formattedDuration: String,
    val location: Location,
    val formattedCreatedAt: String
)
