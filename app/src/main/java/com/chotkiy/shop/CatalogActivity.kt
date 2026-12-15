package com.chotkiy.shop

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CatalogActivity : AppCompatActivity() {

    private val products = listOf(
        Product(1, "Футболка Chetkiy", 1990.0, "Стильная футболка с логотипом", R.drawable.chetkiyshop),
        Product(2, "Худи Chetkiy", 3490.0, "Тёплое худи премиум качества", R.drawable.chetkiyshop),
        Product(3, "Кепка Chetkiy", 990.0, "Бейсболка с вышивкой", R.drawable.chetkiyshop),
        Product(4, "Штаны Chetkiy", 2990.0, "Джоггеры из хлопка", R.drawable.chetkiyshop),
        Product(5, "Кроссовки Chetkiy", 5990.0, "Удобные кроссовки для города", R.drawable.chetkiyshop),
        Product(6, "Рюкзак Chetkiy", 2490.0, "Вместительный городской рюкзак", R.drawable.chetkiyshop)
        )




    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_catalog)

        findViewById<RecyclerView>(R.id.recyclerProducts).apply {
            layoutManager = LinearLayoutManager(this@CatalogActivity)
            adapter = ProductAdapter(products) { product ->
                CartManager.add(product)
                Toast.makeText(this@CatalogActivity, "${product.name} в корзине", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<TextView>(R.id.navHome).setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }
        findViewById<TextView>(R.id.navCart).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
        findViewById<ImageView>(R.id.iconCartTop).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
    }
}