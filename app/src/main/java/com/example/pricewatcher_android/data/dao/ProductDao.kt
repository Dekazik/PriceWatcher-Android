package com.example.pricewatcher_android.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.pricewatcher_android.data.model.Product
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao{
    @Query("SELECT * FROM Product")
    fun getAllProducts(): Flow<List<Product>>

    @Insert
    suspend fun insertProduct(product: Product)

    @Query("DELETE FROM Product WHERE id = :id")
    suspend fun deleteProduct(id: Int)

    @Query("UPDATE Product SET price = :newPrice WHERE id = :id")
    suspend fun updatePrice(id: Int, newPrice: Double)
}