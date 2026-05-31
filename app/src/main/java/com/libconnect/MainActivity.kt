package com.libconnect

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.libconnect.ui.screens.HomeScreen
import com.libconnect.ui.theme.LibConnectTheme
import com.libconnect.ui.theme.LightSage

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LibConnectTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color    = LightSage
                ) {
                    HomeScreen()
                }
            }
        }
    }
}
