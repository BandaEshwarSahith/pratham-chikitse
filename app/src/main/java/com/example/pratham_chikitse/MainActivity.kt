package com.example.pratham_chikitse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.pratham_chikitse.navigation.AppNavGraph
import com.example.pratham_chikitse.ui.theme.PrathamChikitseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PrathamChikitseTheme {
                AppNavGraph()
            }
        }
    }
}