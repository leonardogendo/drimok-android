package io.github.leonardogendo.drimok

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import io.github.leonardogendo.drimok.core.designsystem.theme.DrimokTheme
import io.github.leonardogendo.drimok.navigation.AppNavHost

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            DrimokTheme {
                AppNavHost()
            }
        }
    }
}