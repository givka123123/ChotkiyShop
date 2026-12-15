package com.chotkiy.shop

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val description: String,
    val imageRes: Int  // ID ресурса картинки
)