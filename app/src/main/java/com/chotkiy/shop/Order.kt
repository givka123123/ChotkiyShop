package com.chotkiy.shop

data class Order(
    val id: String,
    val items: List<CartItem>,
    val customerName: String,
    val phone: String,
    val email: String,
    val city: String,
    val address: String,
    val apartment: String,
    val zipCode: String,
    val deliveryMethod: String,
    val paymentMethod: String,
    val comment: String,
    val total: Double,
    val date: String
) {
    companion object {
        fun generateId(): String {
            val now = java.util.Date()
            val sdf = java.text.SimpleDateFormat("yyyyMMdd-HHmmss", java.util.Locale.getDefault())
            return "ORD-${sdf.format(now)}"
        }
    }
}