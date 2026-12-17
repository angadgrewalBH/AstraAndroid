package com.astra.android.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.remember
import androidx.navigation.compose.rememberNavController
import com.astra.android.app.navigation.AstraNavHost
import com.astra.android.core.ui.theme.AstraTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val container = (application as AstraApplication).container

        setContent {
            AstraTheme {
                val navController = rememberNavController()
                AstraNavHost(navController = navController, container = container)
            }
        }
    }
}
