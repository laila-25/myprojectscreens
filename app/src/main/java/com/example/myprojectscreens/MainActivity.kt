
package com.example.myprojectscreens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.myprojectscreens.navigation.AppNavigation
import com.example.myprojectscreens.ui.theme.MyprojectscreensTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyprojectscreensTheme {

                AppNavigation()
            }
        }
    }
}
