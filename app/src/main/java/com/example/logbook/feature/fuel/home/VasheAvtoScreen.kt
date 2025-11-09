package com.example.logbook.feature.fuel.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp

// Простая модель для UI
data class CarProfileUi(
    val id: String,
    val title: String,      // "Toyota Camry"
    val subtitle: String    // "Sedan 2.0 Gasoline"
)

@Composable
fun VasheAvtoScreen(
    // потом сюда передадим реальные данные и колбэки из VM
    onAddClick: () -> Unit = {},
    onEditClick: (CarProfileUi) -> Unit = {},
    onSelect: (CarProfileUi) -> Unit = {}
) {
    // DEMO-данные (заменим позже на Room/VM)
    val demo = remember {
        listOf(
            CarProfileUi("1", "Toyota Camry", "Sedan 2.0 Gasoline"),
            CarProfileUi("2", "Honda Civic Type R", "Hatchback 1.6 Gasoline")
        )
    }

    // Выбранный профиль (пока локально)
    var selectedId by remember { mutableStateOf(demo.first().id) }

    Box(Modifier.fillMaxSize()) {

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(demo, key = { it.id }) { car ->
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
            Text("+") // можно заменить на иконку Add позже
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
