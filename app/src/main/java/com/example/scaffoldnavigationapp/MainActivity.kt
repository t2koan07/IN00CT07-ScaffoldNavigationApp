package com.example.scaffoldnavigationapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.scaffoldnavigationapp.ui.screens.ScaffoldApp
import com.example.scaffoldnavigationapp.ui.theme.ScaffoldNavigationAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ScaffoldNavigationAppTheme {
                ScaffoldApp()
            }
        }
    }
}
