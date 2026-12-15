package com.example.pricewatcher_android.data.model

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val targetPrice: Double
)