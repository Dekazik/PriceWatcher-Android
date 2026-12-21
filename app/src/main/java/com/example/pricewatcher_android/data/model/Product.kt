package com.example.pricewatcher_android.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Product(
    @PrimaryKey
    val id: Int,
    val name: String,
    val price: Double,
    val targetPrice: Double
)