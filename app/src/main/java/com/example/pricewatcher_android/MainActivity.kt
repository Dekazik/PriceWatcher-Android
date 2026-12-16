package com.example.pricewatcher_android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pricewatcher_android.ui.products.ProductsScreen
import com.example.pricewatcher_android.ui.products.ProductsViewModel
import com.example.pricewatcher_android.ui.theme.PriceWatcherAndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PriceWatcherAndroidTheme {
                val productsViewModel: ProductsViewModel = viewModel()

                ProductsScreen(productsViewModel)
            }
        }
    }
}
