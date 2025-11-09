package com.example.logbook.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cars")
data class CarEntity(
    @PrimaryKey val id: String,          // генерируй как UUID
    val name: String,
    val brand: String,
    val model: String,
    val plate: String,
    val year: String,
    val twoTanks: Boolean,
    val fuelType: String,                // GASOLINE/DIESEL/... (enum.name)
    val tankCapacity: String,
    val units: String,                   // KM/MI (enum.name)
    val drivetrain: String,              // FWD/RWD/AWD/FOUR_X_FOUR
    val registrationDoc: String,
    val vin: String,
    val active: Boolean,
    val note: String,
    val updatedAt: Long                  // пригодится для будущей синхры
)
