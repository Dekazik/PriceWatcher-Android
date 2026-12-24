package com.example.pricewatcher_android.data.database

import android.content.Context
import androidx.room.Room

object DatabaseProvider{
    fun getDatabase(context: Context): ProductsDatabase{
        return Room.databaseBuilder(
            context.applicationContext,
            ProductsDatabase::class.java,
            "price_watcher_database"
        ).build()
    }
}