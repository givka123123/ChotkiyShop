package com.chotkiy.shop

data class Review(
    val id: Int,
    val author: String,
    val rating: Int,          // 1–5 звёзд
    val date: String,
    val text: String,
    val size: String = "",    // купленный размер
    val verified: Boolean = true  // проверенная покупка
)