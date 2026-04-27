package com.wachira.firebasebackend

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.wachira.firebasebackend.navigation.AppNavHost
import com.wachira.firebasebackend.ui.theme.FirebasebackendTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirebasebackendTheme {
                AppNavHost()
            }
        }
    }
}
