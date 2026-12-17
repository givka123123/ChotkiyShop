package com.chotkiy.shop

object OrderManager {
    private val orders = mutableListOf<Order>()

    fun createOrder(
        customerName: String,
        phone: String,
        email: String,
        city: String,
        address: String,
        apartment: String,
        zipCode: String,
        deliveryMethod: String,
        paymentMethod: String,
        comment: String
    ): Order {
        val items = CartManager.items.toList()
        val total = CartManager.total()
        val today = java.text.SimpleDateFormat("dd.MM.yyyy HH:mm", java.util.Locale("ru"))
            .format(java.util.Date())

        val order = Order(
            id = Order.generateId(),
            items = items,
            customerName = customerName,
            phone = phone,
            email = email,
            city = city,
            address = address,
            apartment = apartment,
            zipCode = zipCode,
            deliveryMethod = deliveryMethod,
            paymentMethod = paymentMethod,
            comment = comment,
            total = total,
            date = today
        )

        orders.add(order)
        CartManager.clear()
        return order
    }

    fun getLastOrder(): Order? = orders.lastOrNull()
    fun getAllOrders(): List<Order> = orders
}