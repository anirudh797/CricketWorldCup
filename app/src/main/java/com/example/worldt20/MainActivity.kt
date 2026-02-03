package com.example.worldt20

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.worldt20.ui.navigation.WorldT20NavHost
import com.example.worldt20.ui.theme.WorldT20Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WorldT20Theme {
                WorldT20NavHost()
            }
        }
    }
}
