package com.example.printxpress.utils

import android.content.Context

class SessionManager(context: Context) {
    private val prefs = context.getSharedPreferences("printxpress_prefs", Context.MODE_PRIVATE)

    fun saveLoggedInUser(userId: Int) {
        prefs.edit().putInt("logged_user_id", userId).apply()
    }

    fun getLoggedInUserId(): Int = prefs.getInt("logged_user_id", -1)

    fun isLoggedIn(): Boolean = getLoggedInUserId() != -1

    fun logout() {
        prefs.edit().remove("logged_user_id").apply()
    }
}
