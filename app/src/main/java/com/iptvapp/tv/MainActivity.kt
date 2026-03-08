package com.iptvapp.tv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.iptvapp.tv.ui.screens.SetupScreen
import com.iptvapp.tv.ui.theme.IptvAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            IptvAppTheme {
                SetupScreen()
            }
        }
    }
}
