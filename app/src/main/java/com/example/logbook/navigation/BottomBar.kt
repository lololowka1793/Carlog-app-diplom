package com.example.logbook.navigation

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
@Composable
fun BottomBar(navController: NavController) {
    NavigationBar {
        val backEntry by navController.currentBackStackEntryAsState()
        val currentRoute = backEntry?.destination?.route

        BottomTabs.forEach { tab ->
            NavigationBarItem(
                // selected через сравнение маршрутов (без иерархии — у нас простые rutas)
                selected = currentRoute == tab.route,
                onClick = {
                    // 1) гарантированно выходим из «внешних» экранов (например, Ваше авто)
                    navController.popBackStack(route = Routes.ROOT, inclusive = false)

                    // 2) навигируем во вкладку и восстанавливаем её состояние
                    navController.navigate(tab.route) {
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = { NavIcon(requireNotNull(tab.iconRes), stringResource(tab.titleRes)) },
                label = {
                    Text(
                        text = stringResource(tab.titleRes),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            )
        }
    }
}

@Composable
private fun NavIcon(@DrawableRes id: Int, contentDescription: String) {
    Box(Modifier.size(28.dp), contentAlignment = Alignment.Center) {
        Icon(
            painter = painterResource(id),
            contentDescription = contentDescription,
            modifier = Modifier.size(20.dp)
        )
    }
}
