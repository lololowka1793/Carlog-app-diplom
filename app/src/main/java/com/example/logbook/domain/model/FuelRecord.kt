package com.example.logbook.domain.model

data class FuelRecord(
    val id: String,
    val dateMillis: Long,
    val liters: Double,
    val pricePerLiter: Double,
    val odo: Int
)
