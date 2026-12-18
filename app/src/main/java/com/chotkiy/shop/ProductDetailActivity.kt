package com.chotkiy.shop

import android.app.AlertDialog
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ProductDetailActivity : AppCompatActivity() {

    companion object {
        private const val EXTRA_PRODUCT_ID = "product_id"

        fun start(context: Context, productId: Int) {
            val intent = Intent(context, ProductDetailActivity::class.java)
            intent.putExtra(EXTRA_PRODUCT_ID, productId)
            context.startActivity(intent)
        }
    }

    private var selectedSize: String? = null
    private lateinit var product: Product
    private lateinit var recyclerReviews: RecyclerView
    private var selectedRating = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)

        val productId = intent.getIntExtra(EXTRA_PRODUCT_ID, -1)
        product = CatalogActivity.products.find { it.id == productId }
            ?: run {
                Toast.makeText(this, "Товар не найден", Toast.LENGTH_SHORT).show()
                finish()
                return
            }

        setupUI()
        setupSizes()
        setupButtons()
        setupReviews()
    }

    override fun onResume() {
        super.onResume()
        updateProfileButton()
    }

    private fun setupUI() {
        findViewById<ImageView>(R.id.imgProduct).setImageResource(product.imageRes)
        findViewById<TextView>(R.id.txtName).text = product.name
        findViewById<TextView>(R.id.txtPrice).text = "${String.format("%.0f", product.price)} ₽"
        findViewById<TextView>(R.id.txtArticle).text = product.article
        findViewById<TextView>(R.id.txtDescription).text = product.description
        findViewById<TextView>(R.id.txtComposition).text = product.composition
        findViewById<TextView>(R.id.txtMaterial).text = product.material
        findViewById<TextView>(R.id.txtCountry).text = product.country
        findViewById<TextView>(R.id.txtDelivery).text = "Приблизительный срок: ${product.deliveryDays}"
        findViewById<TextView>(R.id.txtCare).text = product.care
    }

    private fun setupSizes() {
        val container = findViewById<LinearLayout>(R.id.sizesContainer)
        container.removeAllViews()
        val sizePx = (48 * resources.displayMetrics.density).toInt()
        val marginPx = (8 * resources.displayMetrics.density).toInt()

        product.sizes.forEach { size ->
            val btn = TextView(this).apply {
                text = size
                textSize = 14f
                setTypeface(null, Typeface.BOLD)
                gravity = Gravity.CENTER
                setTextColor(Color.BLACK)
                setBackgroundResource(R.drawable.size_button)
                layoutParams = LinearLayout.LayoutParams(sizePx, sizePx).apply { marginEnd = marginPx }
                setOnClickListener { selectSize(this, size) }
            }
            container.addView(btn)
        }
    }

    private fun selectSize(btn: TextView, size: String) {
        selectedSize = size
        findViewById<TextView>(R.id.txtSelectedSize).text = "Выбран размер: $size"
        val container = findViewById<LinearLayout>(R.id.sizesContainer)
        for (i in 0 until container.childCount) {
            (container.getChildAt(i) as TextView).setBackgroundResource(R.drawable.size_button)
            (container.getChildAt(i) as TextView).setTextColor(Color.BLACK)
        }
        btn.setBackgroundResource(R.drawable.size_button_active)
        btn.setTextColor(Color.WHITE)
    }

    private fun setupReviews() {
        recyclerReviews = findViewById(R.id.recyclerReviews)
        recyclerReviews.layoutManager = LinearLayoutManager(this)
        updateReviews()

        findViewById<Button>(R.id.btnWriteReview).setOnClickListener {
            showReviewDialog()
        }
    }

    private fun updateReviews() {
        val reviews = ReviewManager.getReviews(product.id)
        recyclerReviews.adapter = ReviewAdapter(reviews)

        val count = ReviewManager.count(product.id)
        val avg = ReviewManager.averageRating(product.id)

        findViewById<TextView>(R.id.txtReviewCount).text = "$count отзыв(ов)"
        findViewById<TextView>(R.id.txtAvgRating).text = String.format("%.1f", avg)
        findViewById<TextView>(R.id.txtAvgStars).text =
            "★".repeat(avg.toInt()) + "☆".repeat(5 - avg.toInt())
    }

    private fun showReviewDialog() {
        val context = this
        val layout = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 32, 48, 16)
        }
        val etName = EditText(context).apply { hint = "Ваше имя" }
        val etText = EditText(context).apply {
            hint = "Ваш отзыв..."
            minLines = 3
            gravity = Gravity.TOP
        }
        val starsRow = LinearLayout(context).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(0, 16, 0, 16)
        }
        val starViews = mutableListOf<TextView>()
        selectedRating = 0
        for (i in 1..5) {
            val star = TextView(context).apply {
                text = "☆"
                textSize = 32f
                setPadding(8, 0, 8, 0)
                setOnClickListener {
                    selectedRating = i
                    starViews.forEachIndexed { idx, s ->
                        s.text = if (idx < selectedRating) "★" else "☆"
                    }
                }
            }
            starViews.add(star)
            starsRow.addView(star)
        }
        layout.addView(etName)
        layout.addView(starsRow)
        layout.addView(etText)

        val onSendClick = DialogInterface.OnClickListener { dialog, _ ->
            val name = etName.text.toString().ifBlank { "Аноним" }
            val text = etText.text.toString()
            if (text.isBlank()) {
                Toast.makeText(context, "Введите текст отзыва", Toast.LENGTH_SHORT).show()
                return@OnClickListener
            }
            if (selectedRating == 0) {
                Toast.makeText(context, "Поставьте оценку", Toast.LENGTH_SHORT).show()
                return@OnClickListener
            }
            ReviewManager.addReview(product.id, name, selectedRating, text, selectedSize ?: "")
            updateReviews()
            Toast.makeText(context, "Спасибо за отзыв!", Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }

        AlertDialog.Builder(context)
            .setTitle("Отзыв о ${product.name}")
            .setView(layout)
            .setPositiveButton("Отправить", onSendClick)
            .setNegativeButton("Отмена", null)
            .show()
    }

    private fun setupButtons() {
        findViewById<ImageButton>(R.id.btnBack).setOnClickListener { finish() }

        findViewById<Button>(R.id.btnAddToCart).setOnClickListener {
            if (!UserManager.isLoggedIn()) {
                showLoginRequiredDialog()
                return@setOnClickListener
            }
            if (selectedSize == null) {
                Toast.makeText(this, "Выберите размер", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            CartManager.add(product)
            Toast.makeText(this, "${product.name} (размер $selectedSize) в корзине", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.btnProfile).setOnClickListener {
            if (UserManager.isLoggedIn()) {
                showProfileMenu()
            } else {
                startActivity(Intent(this, LoginActivity::class.java))
            }
        }
    }

    private fun updateProfileButton() {
        val btnProfile = findViewById<Button>(R.id.btnProfile)
        if (UserManager.isLoggedIn()) {
            btnProfile.text = "Профиль"
            btnProfile.setBackgroundResource(R.drawable.profile_button_active_bg)
            btnProfile.setTextColor(resources.getColor(R.color.primary_dark, null))
        } else {
            btnProfile.text = "Вход"
            btnProfile.setBackgroundResource(R.drawable.profile_button_bg)
            btnProfile.setTextColor(resources.getColor(R.color.white, null))
        }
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