package com.chotkiy.shop

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val description: String,
    val imageRes: Int,
    val sizes: List<String> = listOf("S", "M", "L", "XL"),
    val material: String = "100% хлопок",
    val composition: String = "Верх: 100% хлопок. Подкладка: 95% полиэстер, 5% эластан",
    val deliveryDays: String = "3–5 дней",
    val care: String = "Стирка при 30°C. Не отбеливать. Гладить при низкой температуре",
    val country: String = "Сделано в России",
    val article: String = "CHT-${1000 + id}"
)