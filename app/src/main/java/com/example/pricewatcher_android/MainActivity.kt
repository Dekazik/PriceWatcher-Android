package com.example.pricewatcher_android

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pricewatcher_android.data.database.DatabaseProvider
import com.example.pricewatcher_android.data.repository.ProductsRepository
import com.example.pricewatcher_android.ui.products.ProductsScreen
import com.example.pricewatcher_android.ui.products.ProductsViewModel
import com.example.pricewatcher_android.ui.products.ProductsViewModelFactory
import com.example.pricewatcher_android.ui.theme.PriceWatcherAndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = DatabaseProvider.getDatabase(applicationContext)
        val repository = ProductsRepository(database.productDao())
        val factory = ProductsViewModelFactory(repository)

        setContent {
            PriceWatcherAndroidTheme {
                val productsViewModel: ProductsViewModel = viewModel(
                    factory = factory
                )

                ProductsScreen(productsViewModel)
            }
        }
    }
}
