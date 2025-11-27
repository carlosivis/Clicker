package dev.carlosivis.clicker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import dev.carlosivis.clicker.screens.clicker.ClickerScreen
import dev.carlosivis.clicker.utils.theme.ClickerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            ClickerTheme {
                ClickerScreen()
            }
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    ClickerTheme {
        ClickerScreen()
    }
}
