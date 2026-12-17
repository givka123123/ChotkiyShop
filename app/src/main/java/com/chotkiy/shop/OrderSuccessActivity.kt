package com.chotkiy.shop

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class OrderSuccessActivity : AppCompatActivity() {

    companion object {
        private const val EXTRA_ORDER_ID = "order_id"

        fun start(context: Context, orderId: String) {
            val intent = Intent(context, OrderSuccessActivity::class.java)
            intent.putExtra(EXTRA_ORDER_ID, orderId)
            context.startActivity(intent)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_success)

        val orderId = intent.getStringExtra(EXTRA_ORDER_ID) ?: ""
        val order = OrderManager.getAllOrders().find { it.id == orderId }

        if (order != null) {
            findViewById<TextView>(R.id.txtOrderNumber).text = "Номер заказа: ${order.id}"

            val details = buildString {
                appendLine("📦 Товары:")
                order.items.forEach { item ->
                    appendLine("  • ${item.product.name} × ${item.quantity} — ${String.format("%.0f", item.product.price * item.quantity)} ₽")
                }
                appendLine()
                appendLine("👤 Получатель: ${order.customerName}")
                appendLine("📞 Телефон: ${order.phone}")
                if (order.email.isNotEmpty()) appendLine("✉️ Email: ${order.email}")
                appendLine()
                appendLine("📍 Адрес: ${order.city}, ${order.address}${if (order.apartment.isNotEmpty()) ", кв. ${order.apartment}" else ""}")
                appendLine()
                appendLine("🚚 Доставка: ${order.deliveryMethod}")
                appendLine("💳 Оплата: ${order.paymentMethod}")
                appendLine()
                appendLine("💰 Итого: ${String.format("%.0f", order.total)} ₽")
                if (order.comment.isNotEmpty()) {
                    appendLine()
                    appendLine("💬 Комментарий: ${order.comment}")
                }
            }

            findViewById<TextView>(R.id.txtDetails).text = details
        }

        findViewById<Button>(R.id.btnGoHome).setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            finishAffinity()
        }

        findViewById<Button>(R.id.btnContinueShopping).setOnClickListener {
            startActivity(Intent(this, CatalogActivity::class.java))
            finish()
        }
    }
}