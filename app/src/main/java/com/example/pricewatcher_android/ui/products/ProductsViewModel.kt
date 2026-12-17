package com.example.pricewatcher_android.ui.products

import androidx.lifecycle.ViewModel
import com.example.pricewatcher_android.data.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow


class ProductsViewModel: ViewModel() {
    private val _products: MutableStateFlow<List<Product>> = MutableStateFlow<List<Product>>(value = listOf(
        Product(
            id = 0,
            name = "iPhone 15",
            price = 699.0,
            targetPrice = 599.0
        ),
        Product(
            id = 1,
            name = "Samsung S24",
            price = 649.0,
            targetPrice = 549.0
        ),
        Product(
            id = 2,
            name = "Xiaomi 14",
            price = 599.0,
            targetPrice = 499.0
        )
    ) )

    val products: StateFlow<List<Product>> = _products

    fun updatePrice(id: Int, newPrice: Double) {
        val updatedProducts = _products.value.map { product ->
            if (product.id == id){
                product.copy(price = newPrice)
            }else{
                product
            }
        }
        _products.value = updatedProducts
    }

    fun deleteProduct(id: Int){
        val updatedProducts = _products.value.filter { it.id != id }
        _products.value = updatedProducts
    }

    fun addProduct(
        productName: String,
        productPrice: Double,
        productTargetPrice: Double,
        ){
        val nextId = (_products.value.maxOfOrNull { it.id } ?: -1) + 1

        val product = Product(
            id = nextId,
            name = productName,
            price = productPrice,
            targetPrice = productTargetPrice
        )

        _products.value += product
    }
}


