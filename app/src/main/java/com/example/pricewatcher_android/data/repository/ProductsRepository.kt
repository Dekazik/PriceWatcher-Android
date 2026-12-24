package com.example.pricewatcher_android.data.repository

import com.example.pricewatcher_android.data.dao.ProductDao
import com.example.pricewatcher_android.data.model.Product
import kotlinx.coroutines.flow.Flow

class ProductsRepository (
    private val productDao: ProductDao
){
    fun getProducts(): Flow<List<Product>> = productDao.getAllProducts()
    suspend fun insertProduct(product: Product) = productDao.insertProduct(product)
    suspend fun deleteProduct(id: Int) = productDao.deleteProduct(id)
    suspend fun updatePrice(id: Int, newPrice: Double) = productDao.updatePrice(id, newPrice)
}