package com.example.logbook

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.logbook.navigation.AppWithBottomBar
import com.example.logbook.ui.theme.LogBookTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LogBookTheme {
                AppWithBottomBar()
            }
        }
    }
}

