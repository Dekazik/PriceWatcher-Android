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
                val product1 = Product(
                    id = 0,
                    name = "iPhone 15",
                    price = 699.0,
                    targetPrice = 599.0
                )

                val product2 = Product(
                    id = 1,
                    name = "Samsung S24",
                    price = 649.0,
                    targetPrice = 549.0
                )

                val product3 = Product(
                    id = 2,
                    name = "Xiaomi 14",
                    price = 599.0,
                    targetPrice = 499.0
                )

                val products = listOf<Product>(product1, product2, product3)
            }
        }
    }
}
