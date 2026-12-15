package com.chotkiy.shop

data class CartItem(
    val product: Product,
    var quantity: Int = 1
)