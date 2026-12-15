package com.chotkiy.shop

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val goToCatalog = { startActivity(Intent(this, CatalogActivity::class.java)) }
        val goToCart = { startActivity(Intent(this, CartActivity::class.java)) }

        findViewById<Button>(R.id.btnGoToCatalog).setOnClickListener { goToCatalog() }
        findViewById<TextView>(R.id.navCatalog).setOnClickListener { goToCatalog() }
        findViewById<TextView>(R.id.footerCatalog).setOnClickListener { goToCatalog() }
        findViewById<ImageView>(R.id.iconCartTop).setOnClickListener { goToCart() }
        findViewById<TextView>(R.id.navCart).setOnClickListener { goToCart() }
    }
}