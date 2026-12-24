package com.example.pricewatcher_android.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.pricewatcher_android.data.dao.ProductDao
import com.example.pricewatcher_android.data.model.Product

@Database(
    entities = [Product::class],
    version = 1
)
abstract class ProductsDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
}