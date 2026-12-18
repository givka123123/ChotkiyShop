package com.chotkiy.shop

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object UserManager {

    private const val PREFS_NAME = "chetkiy_shop_prefs"
    private const val KEY_USERS = "users"
    private const val KEY_CURRENT_USER = "current_user"

    private var prefs: SharedPreferences? = null

    fun init(context: Context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    private fun getPrefs(): SharedPreferences {
        if (prefs == null) throw IllegalStateException("UserManager not initialized. Call init() first.")
        return prefs!!
    }

    // Получить всех пользователей
    fun getAllUsers(): List<User> {
        val json = getPrefs().getString(KEY_USERS, "[]")
        val type = object : TypeToken<List<User>>() {}.type
        return Gson().fromJson(json, type) ?: emptyList()
    }

    // Регистрация
    fun register(name: String, email: String, phone: String, password: String): Result<User> {
        val users = getAllUsers().toMutableList()

        // Проверка уникальности email
        if (users.any { it.email.equals(email, ignoreCase = true) }) {
            return Result.failure(Exception("Пользователь с таким email уже существует"))
        }

        val newUser = User(
            id = "user_${System.currentTimeMillis()}",
            name = name,
            email = email,
            phone = phone,
            password = password,
            registeredAt = java.text.SimpleDateFormat("dd.MM.yyyy", java.util.Locale("ru"))
                .format(java.util.Date())
        )

        users.add(newUser)
        saveUsers(users)
        return Result.success(newUser)
    }

    // Вход
    fun login(email: String, password: String): Result<User> {
        val users = getAllUsers()
        val user = users.find {
            it.email.equals(email, ignoreCase = true) && it.password == password
        }

        return if (user != null) {
            saveCurrentUser(user)
            Result.success(user)
        } else {
            Result.failure(Exception("Неверный email или пароль"))
        }
    }

    // Выход
    fun logout() {
        getPrefs().edit().remove(KEY_CURRENT_USER).apply()
    }

    // Текущий пользователь
    fun getCurrentUser(): User? {
        val json = getPrefs().getString(KEY_CURRENT_USER, null)
        return if (json != null) Gson().fromJson(json, User::class.java) else null
    }

    // Проверка авторизации
    fun isLoggedIn(): Boolean = getCurrentUser() != null

    // Сохранить всех пользователей
    private fun saveUsers(users: List<User>) {
        val json = Gson().toJson(users)
        getPrefs().edit().putString(KEY_USERS, json).apply()
    }

    // Сохранить текущего пользователя
    private fun saveCurrentUser(user: User) {
        val json = Gson().toJson(user)
        getPrefs().edit().putString(KEY_CURRENT_USER, json).apply()
    }
}