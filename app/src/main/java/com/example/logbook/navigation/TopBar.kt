package com.example.logbook.navigation

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.logbook.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainTopBar(
    title: String,
    onCarClick: () -> Unit
) {
    TopAppBar(
        title = { Text(title) },
        actions = {
            IconButton(onClick = onCarClick) {
                Icon(
                    painter = painterResource(R.drawable.ic_car),
                    contentDescription = stringResource(R.string.cd_open_car_profile)
                )
            }
        }
    )
}
