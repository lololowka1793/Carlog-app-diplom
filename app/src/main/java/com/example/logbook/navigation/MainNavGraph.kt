package com.example.logbook.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navigation
import com.example.logbook.feature.ai.AIPomoshnikScreen
import com.example.logbook.feature.car.CarEditScreen
import com.example.logbook.feature.car.VasheAvtoRoute
import com.example.logbook.feature.documents.DokumentiScreen
import com.example.logbook.feature.fuel.ZapravkiScreen
import com.example.logbook.feature.service.TOScreen
import com.example.logbook.repo.LogbookRepository
import com.example.logbook.domain.model.toEntity
import kotlinx.coroutines.launch

@Composable
fun AppWithBottomBar() {
    val navController = rememberNavController()
    val carName = "Toyota Camry"

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            MainTopBar(
                title = carName,
                onCarClick = {
                    navController.navigate(Screen.Car.route) {
                        launchSingleTop = true
                    }
                }
            )
        },
        bottomBar = { BottomBar(navController) }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.ROOT,
            modifier = Modifier.padding(innerPadding)
        ) {
            navigation(startDestination = Screen.Fuel.route, route = Routes.ROOT) {
                composable(Screen.Fuel.route)    { ZapravkiScreen() }
                composable(Screen.Service.route) { TOScreen() }
                composable(Screen.Docs.route)    { DokumentiScreen() }
                composable(Screen.AI.route)      { AIPomoshnikScreen() }
            }

            composable(Screen.Car.route) {
                VasheAvtoRoute(
                    onAddClick = { navController.navigate(Routes.CAR_EDIT) },
                    onEditClick = { _ -> /* пока можно оставить пустым */ },
                    onSelect = { _ -> /* тоже можно позже */ }
                )
            }

            composable(Routes.CAR_EDIT) {
                val context = LocalContext.current
                val repo = remember { LogbookRepository(context) }
                val scope = rememberCoroutineScope()

                CarEditScreen(
                    isEdit = false,
                    onBack = { navController.popBackStack() },
                    onSave = { form ->
                        scope.launch {
                            repo.upsertCar(form.toEntity())
                            navController.popBackStack()
                        }
                    }
                )
            }
        }
    }
}
