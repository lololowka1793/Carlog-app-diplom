package com.example.logbook.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable
import com.example.logbook.R

object Routes {
    const val ROOT = "root"      // корневой граф для bottom bar
    const val FUEL = "fuel"
    const val SERVICE = "service"
    const val DOCS = "docs"
    const val AI = "ai"
    const val CAR = "car"        // отдельный экран (вне ROOT)

    const val CAR_EDIT = "car_edit"
}

@Immutable
sealed class Screen(
    val route: String,
    @StringRes val titleRes: Int,
    @DrawableRes val iconRes: Int? = null // у не-вкладок иконки нет
) {
    // Вкладки (внутри ROOT):
    data object Fuel    : Screen(Routes.FUEL,    R.string.tab_zapravki, R.drawable.ic_gas)
    data object Service : Screen(Routes.SERVICE, R.string.tab_to,       R.drawable.ic_service)
    data object Docs    : Screen(Routes.DOCS,    R.string.tab_docs,     R.drawable.ic_doc)
    data object AI      : Screen(Routes.AI,      R.string.tab_ai,       R.drawable.ic_ai)

    // Отдельные экраны (вне ROOT):
    data object Car     : Screen(Routes.CAR,     R.string.tab_vashe_avto)
}

val BottomTabs = listOf(Screen.Fuel, Screen.Service, Screen.Docs, Screen.AI)

fun isBottomRoute(route: String?): Boolean =
    BottomTabs.any { it.route == route }
