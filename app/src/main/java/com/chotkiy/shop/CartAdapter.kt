package com.chotkiy.shop

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CartAdapter(
    private val items: List<CartItem>,
    private val onRemove: (Int) -> Unit  // callback удаления
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtName: TextView = view.findViewById(R.id.txtName)
        val txtPrice: TextView = view.findViewById(R.id.txtPrice)
        val txtQty: TextView = view.findViewById(R.id.txtQty)
        val btnRemove: ImageView = view.findViewById(R.id.btnRemove)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = items[position]
        holder.txtName.text = item.product.name
        holder.txtPrice.text = "${String.format("%.0f", item.product.price * item.quantity)} ₽"
        holder.txtQty.text = "× ${item.quantity}"

        // Обработка клика по крестику
        holder.btnRemove.setOnClickListener {
            onRemove(position)
        }
    }

    override fun getItemCount() = items.size
}