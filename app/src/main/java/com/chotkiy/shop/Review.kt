package com.chotkiy.shop

data class Review(
    val id: Int,
    val author: String,
    val rating: Int,
    val date: String,
    val text: String,
    val size: String = "",
    val verified: Boolean = true
)