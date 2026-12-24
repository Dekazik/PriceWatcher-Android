package com.example.pricewatcher_android.ui.products

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.pricewatcher_android.data.repository.ProductsRepository

class ProductsViewModelFactory(
    private val repository: ProductsRepository
) : ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProductsViewModel::class.java)) {
            return ProductsViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}