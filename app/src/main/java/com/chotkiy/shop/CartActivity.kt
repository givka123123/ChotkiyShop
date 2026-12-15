package com.chotkiy.shop

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CartActivity : AppCompatActivity() {

    private lateinit var emptyLayout: LinearLayout
    private lateinit var totalLayout: LinearLayout
    private lateinit var recyclerCart: RecyclerView
    private lateinit var txtTotal: TextView
    private lateinit var adapter: CartAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        emptyLayout = findViewById(R.id.emptyCartLayout)
        totalLayout = findViewById(R.id.cartTotalLayout)
        recyclerCart = findViewById(R.id.recyclerCart)
        txtTotal = findViewById(R.id.txtTotal)

        // Настройка RecyclerView
        recyclerCart.layoutManager = LinearLayoutManager(this)
        updateUI()

        // Кнопки навигации
        findViewById<Button>(R.id.btnGoToCatalogEmpty).setOnClickListener {
            startActivity(Intent(this, CatalogActivity::class.java))
        }

        findViewById<Button>(R.id.btnCheckout).setOnClickListener {
            if (CartManager.items.isEmpty()) {
                Toast.makeText(this, "Корзина пуста", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            Toast.makeText(this, "Заказ оформлен! Спасибо!", Toast.LENGTH_LONG).show()
            CartManager.clear()
            updateUI()
        }

        findViewById<TextView>(R.id.navHome).setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }

        findViewById<TextView>(R.id.navCatalog).setOnClickListener {
            startActivity(Intent(this, CatalogActivity::class.java))
        }
    }

    // Обновление UI после любого изменения корзины
    private fun updateUI() {
        if (CartManager.items.isEmpty()) {
            emptyLayout.visibility = View.VISIBLE
            totalLayout.visibility = View.GONE
            recyclerCart.visibility = View.GONE
        } else {
            emptyLayout.visibility = View.GONE
            totalLayout.visibility = View.VISIBLE
            recyclerCart.visibility = View.VISIBLE

            // Создаём адаптер с callback удаления
            adapter = CartAdapter(CartManager.items) { position ->
                CartManager.removeAt(position)
                updateUI()  // перерисовать после удаления
                Toast.makeText(this, "Товар удалён из корзины", Toast.LENGTH_SHORT).show()
            }
            recyclerCart.adapter = adapter

            txtTotal.text = "${String.format("%.0f", CartManager.total())} ₽"
        }
    }
}