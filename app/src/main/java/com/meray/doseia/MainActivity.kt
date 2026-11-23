package com.meray.doseia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.meray.doseia.navigation.DoseiaNavDisplay
import com.meray.doseia.ui.theme.DoseiaTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DoseiaTheme {
                DoseiaNavDisplay()
            }
        }
    }
}
