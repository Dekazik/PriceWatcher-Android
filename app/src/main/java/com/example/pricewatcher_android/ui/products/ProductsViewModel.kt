package com.example.pricewatcher_android.ui.products

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pricewatcher_android.data.model.Product
import com.example.pricewatcher_android.data.repository.ProductsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProductsViewModel(
    private val repository: ProductsRepository
): ViewModel() {

    val products: StateFlow<List<Product>> = repository
        .getProducts()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )


    fun updatePrice(id: Int, newPrice: Double) {
        viewModelScope.launch {
            repository.updatePrice(id,newPrice)
        }
    }

    fun deleteProduct(id: Int){
        viewModelScope.launch {
            repository.deleteProduct(id)
        }
    }

    fun addProduct(
        productName: String,
        productPrice: Double,
        productTargetPrice: Double,
        ){
        val newProduct: Product = Product(
            id = 0,
            name = productName,
            price = productPrice,
            targetPrice = productTargetPrice
        )


        viewModelScope.launch {
            repository.insertProduct(newProduct)
        }
    }
}


