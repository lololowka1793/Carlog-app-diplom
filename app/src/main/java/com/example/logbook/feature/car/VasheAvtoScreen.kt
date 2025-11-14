package com.example.logbook.feature.car

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.logbook.data.local.entity.CarEntity

// Простая модель для UI
data class CarProfileUi(
    val id: String,
    val title: String,      // "Toyota Camry"
    val subtitle: String    // "Sedan 2.0 Gasoline"
)

/**
 * Маппер из сущности БД в модель для UI
 */
fun CarEntity.toUi(): CarProfileUi {
    val title = "$brand $model".trim()
    val subtitle = if (plate.isNotBlank()) plate else "Без номера"
    return CarProfileUi(
        id = id,
        title = if (title.isNotBlank()) title else name,
        subtitle = subtitle
    )
}

/**
 * Route-обёртка: создаёт ViewModel и передаёт данные в экран
 */
@Composable
fun VasheAvtoRoute(
    onAddClick: () -> Unit = {},
    onEditClick: (CarProfileUi) -> Unit = {},
    onSelect: (CarProfileUi) -> Unit = {}
) {
    val context = LocalContext.current
    val vm: CarListViewModel = viewModel(factory = CarListViewModel.factory(context))
    val carsState = vm.cars.collectAsState()

    VasheAvtoScreen(
        cars = carsState.value,
        onAddClick = onAddClick,
        onEditClick = onEditClick,
        onSelect = onSelect
    )
}

/**
 * Чистый UI-экран. Ничего не знает о базе данных.
 */
@Composable
fun VasheAvtoScreen(
    cars: List<CarProfileUi>,
    onAddClick: () -> Unit = {},
    onEditClick: (CarProfileUi) -> Unit = {},
    onSelect: (CarProfileUi) -> Unit = {}
) {
    var selectedId by remember(cars) { mutableStateOf(cars.firstOrNull()?.id) }

    Box(Modifier.fillMaxSize()) {

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(cars, key = { it.id }) { car ->
                val selected = car.id == selectedId
                CarCard(
                    car = car,
                    selected = selected,
                    onClick = {
                        selectedId = car.id
                        onSelect(car)
                    },
                    onEditClick = { onEditClick(car) }
                )
            }
        }

        FloatingActionButton(
            onClick = onAddClick,
            containerColor = MaterialTheme.colorScheme.error,      // красная как на скрине
            contentColor = MaterialTheme.colorScheme.onError,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Text("+")
        }
    }
}

@Composable
private fun CarCard(
    car: CarProfileUi,
    selected: Boolean,
    onClick: () -> Unit,
    onEditClick: () -> Unit
) {
    val shape = RoundedCornerShape(12.dp)
    val border = if (selected) {
        BorderStroke(2.dp, MaterialTheme.colorScheme.error) // красная рамка для выбранного
    } else null

    Card(
        onClick = onClick,
        shape = shape,
        border = border,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                Modifier
                    .weight(1f)
                    .padding(end = 12.dp)
            ) {
                Text(
                    text = car.title,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = car.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            IconButton(onClick = onEditClick) {
                Icon(
                    imageVector = Icons.Filled.Edit,
                    contentDescription = "Edit car"
                )
            }
        }
    }
}
