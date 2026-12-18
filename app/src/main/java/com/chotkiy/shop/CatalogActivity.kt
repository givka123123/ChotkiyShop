package com.chotkiy.shop

import android.app.AlertDialog
import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CatalogActivity : AppCompatActivity() {

    companion object {
        val products = listOf(
            Product(1, "Футболка Chotkiy", 1990.0, "Стильная футболка с логотипом бренда. Свободный крой, плотный хлопок.", R.drawable.chetkiyshop,
                sizes = listOf("S", "M", "L", "XL", "XXL"),
                material = "100% хлопок, плотность 220 г/м²",
                composition = "Основная ткань: 100% органический хлопок",
                deliveryDays = "3–5 рабочих дней по России",
                care = "Машинная стирка при 30°C. Не отбеливать. Сушить в расправленном виде.",
                country = "Сделано в России",
                article = "CHT-1001"),
            Product(2, "Худи Chotkiy", 3490.0, "Тёплое худи премиум качества с начёсом. Оверсайз посадка.", R.drawable.chetkiyshop,
                sizes = listOf("S", "M", "L", "XL"),
                material = "80% хлопок, 20% полиэстер",
                composition = "Верх: футер с начёсом. Манжеты: рибана",
                deliveryDays = "3–5 рабочих дней",
                care = "Стирка при 30°C. Не гладить принт.",
                country = "Сделано в России",
                article = "CHT-1002"),
            Product(3, "Кепка Chotkiy", 990.0, "Бейсболка с вышитым логотипом. Регулируемый размер.", R.drawable.chetkiyshop,
                sizes = listOf("ONE SIZE"),
                material = "100% хлопок",
                composition = "Основная ткань: хлопок. Застёжка: металл",
                deliveryDays = "2–4 рабочих дня",
                care = "Ручная стирка. Не мять.",
                country = "Сделано в России",
                article = "CHT-1003"),
            Product(4, "Штаны Chotkiy", 2990.0, "Джоггеры из плотного хлопка. Эластичные манжеты.", R.drawable.chetkiyshop,
                sizes = listOf("S", "M", "L", "XL"),
                material = "95% хлопок, 5% эластан",
                composition = "Основная ткань: футер. Пояс: эластичная резинка",
                deliveryDays = "3–5 рабочих дней",
                care = "Стирка при 30°C. Не отбеливать.",
                country = "Сделано в России",
                article = "CHT-1004"),
            Product(5, "Кроссовки Chotkiy", 5990.0, "Удобные кроссовки для города. Амортизирующая подошва.", R.drawable.chetkiyshop,
                sizes = listOf("39", "40", "41", "42", "43", "44"),
                material = "Текстиль + резина",
                composition = "Верх: текстиль. Подошва: резина. Стелька: EVA",
                deliveryDays = "5–7 рабочих дней",
                care = "Протирать влажной тканью. Не стирать в машине.",
                country = "Сделано в России",
                article = "CHT-1005"),
            Product(6, "Рюкзак Chotkiy", 2490.0, "Вместительный городской рюкзак с отделением для ноутбука.", R.drawable.chetkiyshop,
                sizes = listOf("ONE SIZE"),
                material = "Полиэстер 600D",
                composition = "Основная ткань: полиэстер. Фурнитура: металл",
                deliveryDays = "3–5 рабочих дней",
                care = "Протирать влажной тканью.",
                country = "Сделано в России",
                article = "CHT-1006")
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_catalog)

        findViewById<RecyclerView>(R.id.recyclerProducts).apply {
            layoutManager = LinearLayoutManager(this@CatalogActivity)
            adapter = ProductAdapter(products,
                onAddToCart = { product ->
                    if (!UserManager.isLoggedIn()) {
                        showLoginRequiredDialog()
                        return@ProductAdapter
                    }
                    CartManager.add(product)
                    Toast.makeText(this@CatalogActivity, "${product.name} в корзине", Toast.LENGTH_SHORT).show()
                },
                onItemClick = { product ->
                    ProductDetailActivity.start(this@CatalogActivity, product.id)
                }
            )
        }

        findViewById<TextView>(R.id.navHome).setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }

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

        // ✅ iconCartTop УДАЛЁН — его больше нет в XML и в коде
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