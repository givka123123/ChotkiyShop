package com.chotkiy.shop

import android.app.AlertDialog
import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CartActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        val emptyLayout = findViewById<LinearLayout>(R.id.emptyCartLayout)
        val totalLayout = findViewById<LinearLayout>(R.id.cartTotalLayout)
        val recyclerCart = findViewById<RecyclerView>(R.id.recyclerCart)
        val txtTotal = findViewById<TextView>(R.id.txtTotal)

        if (CartManager.items.isEmpty()) {
            emptyLayout.visibility = View.VISIBLE
            totalLayout.visibility = View.GONE
            recyclerCart.visibility = View.GONE
        } else {
            emptyLayout.visibility = View.GONE
            totalLayout.visibility = View.VISIBLE
            recyclerCart.visibility = View.VISIBLE
            recyclerCart.layoutManager = LinearLayoutManager(this)
            recyclerCart.adapter = CartAdapter(CartManager.items) { position ->
                CartManager.removeAt(position)
                recreate()
                Toast.makeText(this, "Товар удалён", Toast.LENGTH_SHORT).show()
            }
            txtTotal.text = "${String.format("%.0f", CartManager.total())} ₽"
        }

        findViewById<Button>(R.id.btnCheckout).setOnClickListener {
            if (CartManager.items.isEmpty()) {
                Toast.makeText(this, "Корзина пуста", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (!UserManager.isLoggedIn()) {
                showLoginRequiredDialog()
                return@setOnClickListener
            }
            startActivity(Intent(this, CheckoutActivity::class.java))
        }

        findViewById<Button>(R.id.btnGoToCatalogEmpty).setOnClickListener {
            startActivity(Intent(this, CatalogActivity::class.java))
        }

        findViewById<TextView>(R.id.navHome).setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }
        findViewById<TextView>(R.id.navCatalog).setOnClickListener {
            startActivity(Intent(this, CatalogActivity::class.java))
        }
        findViewById<TextView>(R.id.footerCatalog).setOnClickListener {
            startActivity(Intent(this, CatalogActivity::class.java))
        }


        // Кнопка профиля/входа
        findViewById<Button>(R.id.btnProfile).setOnClickListener {
            if (UserManager.isLoggedIn()) {
                showProfileMenu()
            } else {
                startActivity(Intent(this, LoginActivity::class.java))
            }
        }
    }

    override fun onResume() {
        super.onResume()
        updateProfileButton()
    }

    private fun updateProfileButton() {
        val btnProfile = findViewById<Button>(R.id.btnProfile)
        if (UserManager.isLoggedIn()) {
            btnProfile.text = "Профиль"
        } else {
            btnProfile.text = "Вход"
        }
        // ✅ Всегда чёрный фон + белый текст
        btnProfile.setBackgroundResource(R.drawable.profile_button_bg)
        btnProfile.setTextColor(0xFFFFFFFF.toInt())
    }

    private fun showLoginRequiredDialog() {
        AlertDialog.Builder(this)
            .setTitle("Войдите в аккаунт")
            .setMessage("Для добавления товаров в корзину необходимо войти или зарегистрироваться")
            .setPositiveButton("Войти", DialogInterface.OnClickListener { _, _ ->
                startActivity(Intent(this, LoginActivity::class.java))
            })
            .setNegativeButton("Позже", null)
            .show()
    }

    private fun showProfileMenu() {
        val user = UserManager.getCurrentUser() ?: return
        val options = arrayOf("Мой профиль", "Выйти из аккаунта")

        AlertDialog.Builder(this)
            .setTitle(user.name)
            .setItems(options, DialogInterface.OnClickListener { _, which ->
                when (which) {
                    0 -> {
                        AlertDialog.Builder(this)
                            .setTitle("Профиль")
                            .setMessage(
                                "Имя: ${user.name}\n" +
                                        "Email: ${user.email}\n" +
                                        "Телефон: ${user.phone}\n" +
                                        "Дата регистрации: ${user.registeredAt}"
                            )
                            .setPositiveButton("OK", null)
                            .show()
                    }
                    1 -> {
                        UserManager.logout()
                        Toast.makeText(this, "Вы вышли из аккаунта", Toast.LENGTH_SHORT).show()
                        updateProfileButton()
                    }
                }
            })
            .show()
    }
}