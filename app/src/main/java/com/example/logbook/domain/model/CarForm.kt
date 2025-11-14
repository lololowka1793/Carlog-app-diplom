package com.example.logbook.domain.model

enum class DistanceUnit { KM, MI }

enum class FuelType(val label: String) {
    GASOLINE("Бензин"),
    DIESEL("Дизель"),
    LPG("Газ (LPG)"),
    ELECTRIC("Электро"),
    HYBRID("Гибрид")
}

enum class Drivetrain(val label: String) {
    FWD("Передний"),
    RWD("Задний"),
    AWD("Полный"),
    FOUR_X_FOUR("4x4")
}

data class CarForm(
    val name: String = "",
    val brand: String = "",
    val model: String = "",
    val plate: String = "",
    val year: String = "",
    val twoTanks: Boolean = false,
    val fuelType: FuelType = FuelType.GASOLINE,
    val tankCapacity: String = "",
    val units: DistanceUnit = DistanceUnit.KM,
    val drivetrain: Drivetrain = Drivetrain.FWD,
    val registrationDoc: String = "",
    val vin: String = "",
    val active: Boolean = true,
    val note: String = ""
)
