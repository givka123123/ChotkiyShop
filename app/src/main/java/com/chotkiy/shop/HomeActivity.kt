package com.chotkiy.shop

import android.app.AlertDialog
import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        findViewById<Button>(R.id.btnGoToCatalog).setOnClickListener {
            startActivity(Intent(this, CatalogActivity::class.java))
        }

        findViewById<TextView>(R.id.navCatalog).setOnClickListener {
            startActivity(Intent(this, CatalogActivity::class.java))
        }

        findViewById<TextView>(R.id.footerCatalog).setOnClickListener {
            startActivity(Intent(this, CatalogActivity::class.java))
        }

        // ✅ iconCartTop УДАЛЁН из XML — убираем и из кода
        // Навигация "Корзина" в меню уже ведёт в корзину

        findViewById<TextView>(R.id.navCart).setOnClickListener {
            if (!UserManager.isLoggedIn()) {
                showLoginRequiredDialog()
            } else {
                startActivity(Intent(this, CartActivity::class.java))
            }
        }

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