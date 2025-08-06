package com.plcoding.mappers.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.plcoding.mappers.domain.model.Run

@Entity
data class RunEntity(
    @PrimaryKey
    val id: Long = 0,
    val distanceMeters: Long,
    val durationMillis: Long,
    val latitude: Float,
    val longitude: Float,
    val createdAt: Long
)