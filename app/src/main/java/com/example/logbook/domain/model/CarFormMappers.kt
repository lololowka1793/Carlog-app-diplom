package com.example.logbook.domain.model

import com.example.logbook.data.local.entity.CarEntity
import com.example.logbook.feature.home.CarForm
import com.example.logbook.feature.home.DistanceUnit
import com.example.logbook.feature.home.Drivetrain
import com.example.logbook.feature.home.FuelType
import java.util.UUID

fun CarForm.toEntity(existingId: String? = null): CarEntity {
    return CarEntity(
        id = existingId ?: UUID.randomUUID().toString(),
        name = name,
        brand = brand,
        model = model,
        plate = plate,
        year = year,
        twoTanks = twoTanks,
        fuelType = fuelType.name,
        tankCapacity = tankCapacity,
        units = units.name,
        drivetrain = drivetrain.name,
        registrationDoc = registrationDoc,
        vin = vin,
        active = active,
        note = note,
        updatedAt = System.currentTimeMillis()
    )
}

fun CarEntity.toForm(): CarForm {
    return CarForm(
        name = name,
        brand = brand,
        model = model,
        plate = plate,
        year = year,
        twoTanks = twoTanks,
        fuelType = FuelType.valueOf(fuelType),
        tankCapacity = tankCapacity,
        units = DistanceUnit.valueOf(units),
        drivetrain = Drivetrain.valueOf(drivetrain),
        registrationDoc = registrationDoc,
        vin = vin,
        active = active,
        note = note
    )
}
