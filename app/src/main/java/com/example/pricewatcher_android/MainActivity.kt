package com.example.pricewatcher_android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.pricewatcher_android.data.model.Product
import com.example.pricewatcher_android.ui.theme.PriceWatcherAndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PriceWatcherAndroidTheme {

            }
        }
    }
}
