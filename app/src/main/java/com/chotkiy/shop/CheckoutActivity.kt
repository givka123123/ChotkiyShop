package com.chotkiy.shop

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CheckoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (!UserManager.isLoggedIn()) {
            Toast.makeText(this, "Войдите в аккаунт для оформления заказа", Toast.LENGTH_LONG).show()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }
        setContentView(R.layout.activity_checkout)

        // Проверяем, что корзина не пуста
        if (CartManager.items.isEmpty()) {
            Toast.makeText(this, "Корзина пуста", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        setupUI()
        setupButtons()
    }

    private fun setupUI() {
        val total = CartManager.total()
        findViewById<TextView>(R.id.txtTotal).text = "${String.format("%.0f", total)} ₽"
    }

    private fun setupButtons() {
        findViewById<ImageButton>(R.id.btnBack).setOnClickListener { finish() }


        findViewById<Button>(R.id.btnPlaceOrder).setOnClickListener {
            if (validateForm()) {
                placeOrder()
            }
        }
    }

    private fun validateForm(): Boolean {
        val name = findViewById<EditText>(R.id.etName).text.toString().trim()
        val phone = findViewById<EditText>(R.id.etPhone).text.toString().trim()
        val city = findViewById<EditText>(R.id.etCity).text.toString().trim()
        val address = findViewById<EditText>(R.id.etAddress).text.toString().trim()

        if (name.isEmpty()) {
            showToast("Введите имя")
            return false
        }
        if (phone.isEmpty() || phone.length < 10) {
            showToast("Введите корректный телефон")
            return false
        }
        if (city.isEmpty()) {
            showToast("Введите город")
            return false
        }
        if (address.isEmpty()) {
            showToast("Введите адрес")
            return false
        }
        return true
    }

    private fun placeOrder() {
        val name = findViewById<EditText>(R.id.etName).text.toString().trim()
        val phone = findViewById<EditText>(R.id.etPhone).text.toString().trim()
        val email = findViewById<EditText>(R.id.etEmail).text.toString().trim()
        val city = findViewById<EditText>(R.id.etCity).text.toString().trim()
        val address = findViewById<EditText>(R.id.etAddress).text.toString().trim()
        val apartment = findViewById<EditText>(R.id.etApartment).text.toString().trim()
        val zip = findViewById<EditText>(R.id.etZip).text.toString().trim()
        val comment = findViewById<EditText>(R.id.etComment).text.toString().trim()

        val deliveryId = findViewById<RadioGroup>(R.id.rgDelivery).checkedRadioButtonId
        val deliveryMethod = when (deliveryId) {
            R.id.rbCourier -> "Курьер (3–5 дней)"
            R.id.rbPickup -> "Пункт выдачи (2–4 дня)"
            R.id.rbPost -> "Почта России (7–14 дней)"
            else -> "Курьер"
        }

        val paymentId = findViewById<RadioGroup>(R.id.rgPayment).checkedRadioButtonId
        val paymentMethod = when (paymentId) {
            R.id.rbCard -> "Картой онлайн"
            R.id.rbCash -> "Наличными при получении"
            else -> "Картой онлайн"
        }

        val order = OrderManager.createOrder(
            customerName = name,
            phone = phone,
            email = email,
            city = city,
            address = address,
            apartment = apartment,
            zipCode = zip,
            deliveryMethod = deliveryMethod,
            paymentMethod = paymentMethod,
            comment = comment
        )

        // Переход на экран подтверждения
        OrderSuccessActivity.start(this, order.id)
        finish()
    }

    private fun showToast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}