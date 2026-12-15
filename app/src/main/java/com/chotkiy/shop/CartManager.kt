package com.chotkiy.shop

object CartManager {
    val items = mutableListOf<CartItem>()

    fun add(product: Product) {
        val existing = items.find { it.product.id == product.id }
        if (existing != null) existing.quantity++
        else items.add(CartItem(product))
    }

    fun removeAt(position: Int) {
        if (position in items.indices) {
            items.removeAt(position)
        }
    }

    fun remove(product: Product) {
        items.removeAll { it.product.id == product.id }
    }

    fun decreaseQuantity(position: Int) {
        if (position in items.indices) {
            val item = items[position]
            if (item.quantity > 1) item.quantity--
            else items.removeAt(position)
        }
    }

    fun total(): Double = items.sumOf { it.product.price * it.quantity }

    fun count(): Int = items.sumOf { it.quantity }

    fun clear() = items.clear()
}