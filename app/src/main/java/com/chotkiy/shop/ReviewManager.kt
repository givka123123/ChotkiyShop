package com.chotkiy.shop

object ReviewManager {

    // Стартовые отзывы по id товара
    private val reviews = mutableMapOf<Int, MutableList<Review>>(
        1 to mutableListOf(
            Review(1, "Артём К.", 5, "12.11.2026", "Футболка огонь! Ткань плотная, не просвечивает. Размер в размер, взял L — сел идеально.", "L"),
            Review(2, "Даша М.", 4, "05.11.2026", "Хорошая футболка, но после первой стирки чуть села. В остальном топ.", "M"),
            Review(3, "Кирилл В.", 5, "28.10.2026", "Ношу каждый день, логотип не отстирался. Рекомендую!", "XL")
        ),
        2 to mutableListOf(
            Review(4, "Соня П.", 5, "10.11.2026", "Худи мягкое, начёс приятный. Оверсайз как на фото.", "M"),
            Review(5, "Максим Т.", 4, "02.11.2026", "Качество супер, но рукава чуть длинноваты для меня.", "L")
        ),
        3 to mutableListOf(
            Review(6, "Лиза Р.", 5, "08.11.2026", "Кепка классная, вышивка аккуратная. Размер регулируется.", "ONE SIZE")
        ),
        4 to mutableListOf(
            Review(7, "Гоша Д.", 5, "01.11.2026", "Джоггеры удобные, манжеты не растягиваются.", "L"),
            Review(8, "Вера Н.", 4, "25.10.2026", "Хорошие штаны, но карманы мелкие.", "M")
        ),
        5 to mutableListOf(
            Review(9, "Тимур А.", 5, "09.11.2026", "Кроссовки лёгкие, подошва мягкая. Ношу на работу.", "42")
        ),
        6 to mutableListOf(
            Review(10, "Настя Ф.", 5, "04.11.2026", "Рюкзак вместительный, ноут 15\" влез. Ткань плотная.", "ONE SIZE"),
            Review(11, "Егор С.", 4, "29.10.2026", "Хороший рюкзак за свои деньги.", "ONE SIZE")
        )
    )

    fun getReviews(productId: Int): List<Review> =
        reviews[productId]?.sortedByDescending { it.id } ?: emptyList()

    fun addReview(productId: Int, author: String, rating: Int, text: String, size: String) {
        val list = reviews.getOrPut(productId) { mutableListOf() }
        val newId = (list.maxOfOrNull { it.id } ?: 0) + 1
        val today = java.text.SimpleDateFormat("dd.MM.yyyy", java.util.Locale("ru"))
            .format(java.util.Date())
        list.add(Review(newId, author, rating, today, text, size))
    }

    fun averageRating(productId: Int): Float {
        val list = reviews[productId] ?: return 0f
        if (list.isEmpty()) return 0f
        return list.sumOf { it.rating }.toFloat() / list.size
    }

    fun count(productId: Int): Int = reviews[productId]?.size ?: 0
}