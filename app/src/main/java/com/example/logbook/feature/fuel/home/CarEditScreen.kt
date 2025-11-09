package com.example.logbook.feature.fuel.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import java.util.Calendar

/* ------------------------------- Экран ------------------------------------ */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarEditScreen(
    isEdit: Boolean = false,
    initial: CarForm = CarForm(),
    onBack: () -> Unit = {},
    onSave: (CarForm) -> Unit = {}
) {
    var form by rememberSaveableForm(initial)
    val saveEnabled = form.name.isNotBlank() && form.brand.isNotBlank()

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад")
                    }
                },
                title = { Text(if (isEdit) "Автомобиль" else "Новый автомобиль") },
                actions = {
                    IconButton(onClick = { onSave(form) }, enabled = saveEnabled) {
                        Icon(Icons.Filled.Check, contentDescription = "Сохранить")
                    }
                }
            )
        }
    ) { inner ->
        // совместимый padding без оператора "+"
        val mergedPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = inner.calculateTopPadding() + 16.dp,
            bottom = inner.calculateBottomPadding() + 16.dp
        )

        LazyColumn(
            contentPadding = mergedPadding,
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            /* Имя авто */
            item {
                OutlinedTextField(
                    value = form.name,
                    onValueChange = { form = form.copy(name = it) },
                    label = { Text("Имя автомобиля") },
                    placeholder = { Text("Например, Toyota Camry") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            /* Марка (список) + Модель (ручной ввод) */
            item {
                BrandAndModelRow(
                    brand = form.brand,
                    onBrand = { form = form.copy(brand = it) },
                    model = form.model,
                    onModel = { form = form.copy(model = it) }
                )
            }

            /* Госномер (необяз.) + Год (список) */
            item {
                TwoFieldsRow(
                    left = {
                        OutlinedTextField(
                            value = form.plate,
                            onValueChange = { form = form.copy(plate = it.uppercase()) },
                            label = { Text("Рег. номер (необязательно)") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                    },
                    right = {
                        YearDropdown(
                            value = form.year,
                            onValue = { form = form.copy(year = it) }
                        )
                    }
                )
            }

            /* Один бак / Два бака */
            item {
                SegmentedChips(
                    label = "Топливные баки",
                    options = listOf("Один бак", "Два бака"),
                    selectedIndex = if (form.twoTanks) 1 else 0,
                    onSelected = { form = form.copy(twoTanks = it == 1) }
                )
            }

            /* Тип топлива + Объём бака */
            item {
                TwoFieldsRow(
                    left = {
                        FuelTypeDropdown(
                            value = form.fuelType,
                            onValue = { form = form.copy(fuelType = it) }
                        )
                    },
                    right = {
                        OutlinedTextField(
                            value = form.tankCapacity,
                            onValueChange = { v ->
                                val cleaned = v.filter { ch -> ch.isDigit() || ch == '.' }
                                form = form.copy(tankCapacity = cleaned)
                            },
                            label = { Text("Объём бака (L)") },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                )
            }

            /* Километры / Мили */
            item {
                SegmentedChips(
                    label = "Единицы пробега",
                    options = listOf("Километры (км)", "Мили (mi)"),
                    selectedIndex = if (form.units == DistanceUnit.KM) 0 else 1,
                    onSelected = { index ->
                        form = form.copy(units = if (index == 0) DistanceUnit.KM else DistanceUnit.MI)
                    }
                )
            }

            /* Привод */
            item {
                DrivetrainDropdown(
                    value = form.drivetrain,
                    onValue = { form = form.copy(drivetrain = it) }
                )
            }

            /* Свидетельство о регистрации (необяз.) */
            item {
                OutlinedTextField(
                    value = form.registrationDoc,
                    onValueChange = { form = form.copy(registrationDoc = it) },
                    label = { Text("Свидетельство о регистрации ТС (необязательно)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            /* VIN (необяз.) */
            item {
                OutlinedTextField(
                    value = form.vin,
                    onValueChange = { form = form.copy(vin = it.uppercase()) },
                    label = { Text("VIN (необязательно)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            /* Активный */
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Активный", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.weight(1f))
                    Switch(
                        checked = form.active,
                        onCheckedChange = { form = form.copy(active = it) }
                    )
                }
            }

            /* Примечание (необяз.) */
            item {
                OutlinedTextField(
                    value = form.note,
                    onValueChange = { form = form.copy(note = it) },
                    label = { Text("Примечание (необязательно)") },
                    minLines = 3,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            item { Spacer(Modifier.height(8.dp)) }
        }
    }
}

/* ------------------------- Малые компоненты/выпадашки ---------------------- */

@Composable
private fun TwoFieldsRow(
    left: @Composable () -> Unit,
    right: @Composable () -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(Modifier.weight(1f)) { left() }
        Box(Modifier.weight(1f)) { right() }
    }
}

@Composable
private fun SegmentedChips(
    label: String,
    options: List<String>,
    selectedIndex: Int,
    onSelected: (Int) -> Unit
) {
    Column {
        Text(label, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            options.forEachIndexed { i, t ->
                FilterChip(
                    selected = i == selectedIndex,
                    onClick = { onSelected(i) },
                    label = { Text(t) }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BrandAndModelRow(
    brand: String,
    onBrand: (String) -> Unit,
    model: String,
    onModel: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        var expanded by remember { mutableStateOf(false) }
        val brands = remember {
            listOf(
                "Toyota","Honda","Mazda","Nissan","Mitsubishi",
                "BMW","Mercedes-Benz","Audi","Volkswagen","Skoda",
                "Hyundai","Kia","Renault","Peugeot","Citroën",
                "Ford","Chevrolet","Opel","Volvo","Subaru"
            )
        }

        ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
            OutlinedTextField(
                value = brand,
                onValueChange = onBrand,
                label = { Text("Марка") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth(),
                singleLine = true
            )
            ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                brands.forEach { b ->
                    DropdownMenuItem(
                        text = { Text(b) },
                        onClick = { onBrand(b); expanded = false }
                    )
                }
            }
        }

        OutlinedTextField(
            value = model,
            onValueChange = onModel,
            label = { Text("Модель") },
            placeholder = { Text("Например, Camry") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun YearDropdown(
    value: String,
    onValue: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val years = remember {
        val current = Calendar.getInstance().get(Calendar.YEAR)
        (current downTo current - 40).map { it.toString() }
    }

    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
        OutlinedTextField(
            value = value,
            onValueChange = onValue,
            label = { Text("Год (необязательно)") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
            singleLine = true,
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
        )
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            years.forEach { y ->
                DropdownMenuItem(text = { Text(y) }, onClick = { onValue(y); expanded = false })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FuelTypeDropdown(
    value: FuelType,
    onValue: (FuelType) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val all = FuelType.values().toList()

    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
        OutlinedTextField(
            value = value.label,
            onValueChange = {},
            readOnly = true,
            label = { Text("Тип топлива") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
            singleLine = true,
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
        )
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            all.forEach { t ->
                DropdownMenuItem(text = { Text(t.label) }, onClick = { onValue(t); expanded = false })
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DrivetrainDropdown(
    value: Drivetrain,
    onValue: (Drivetrain) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val all = Drivetrain.values().toList()

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Привод", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
            OutlinedTextField(
                value = value.label,
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
                singleLine = true,
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )
            ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                all.forEach { d ->
                    DropdownMenuItem(text = { Text(d.label) }, onClick = { onValue(d); expanded = false })
                }
            }
        }
    }
}

/* ------------------------------ Модель формы ------------------------------- */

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

// ---------- Saver для состояния с CarForm ----------
private val CarFormStateSaver = listSaver<MutableState<CarForm>, Any>(
    save = { state ->
        val f = state.value
        listOf(
            f.name, f.brand, f.model, f.plate, f.year,
            f.twoTanks, f.fuelType.name, f.tankCapacity,
            f.units.name, f.drivetrain.name,
            f.registrationDoc, f.vin, f.active, f.note
        )
    },
    restore = { l ->
        mutableStateOf(
            CarForm(
                name = l[0] as String,
                brand = l[1] as String,
                model = l[2] as String,
                plate = l[3] as String,
                year = l[4] as String,
                twoTanks = l[5] as Boolean,
                fuelType = FuelType.valueOf(l[6] as String),
                tankCapacity = l[7] as String,
                units = DistanceUnit.valueOf(l[8] as String),
                drivetrain = Drivetrain.valueOf(l[9] as String),
                registrationDoc = l[10] as String,
                vin = l[11] as String,
                active = l[12] as Boolean,
                note = l[13] as String
            )
        )
    }
)

/** rememberSaveable для всей формы */
@Composable
private fun rememberSaveableForm(initial: CarForm): MutableState<CarForm> =
    rememberSaveable(saver = CarFormStateSaver) { mutableStateOf(initial) }


@Composable
fun OpenCarEditor() {
    val context = androidx.compose.ui.platform.LocalContext.current
    val repo = remember { com.example.logbook.repo.LogbookRepository(context) }
    val scope = rememberCoroutineScope()

    CarEditScreen(
        isEdit = false,
        onSave = { form ->
            scope.launch {
                val entity = form.toEntity()
                repo.upsertCar(entity)
                // тут можешь показывать Snackbar/навигацию назад
            }
        }
    )
}