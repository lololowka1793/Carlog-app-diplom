package com.example.logbook.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navigation
import com.example.logbook.feature.ai.AIPomoshnikScreen
import com.example.logbook.feature.documents.DokumentiScreen
import com.example.logbook.feature.fuel.ZapravkiScreen
import com.example.logbook.feature.service.TOScreen
import com.example.logbook.feature.fuel.home.CarEditScreen
import com.example.logbook.feature.fuel.home.VasheAvtoScreen // если у тебя файл лежит в feature/home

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
        bottomBar = { BottomBar(navController) } // <-- ВСЕГДА показываем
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
                VasheAvtoScreen(
                    onAddClick = { navController.navigate(Routes.CAR_EDIT) },
                    onEditClick = { /* позже: navController.navigate("${Routes.CAR_EDIT}?id=${car.id}") */ }
                )
            }
            composable(Routes.CAR_EDIT) {
                CarEditScreen(
                    isEdit = false,
                    onBack = { navController.popBackStack() },
                    onSave = { /* TODO: сохраним потом в Room/Firestore */ navController.popBackStack() }
                )
            }

        }
    }
}
