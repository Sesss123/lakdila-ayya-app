package com.example.printxpress.utils

import android.util.Patterns

object Validators {
    fun isValidEmail(email: String): Boolean = Patterns.EMAIL_ADDRESS.matcher(email).matches()

    fun isValidPhone(phone: String): Boolean = phone.matches(Regex("^(?:\\+94|0)?7\\d{8}$"))

    fun isStrongPassword(password: String): Boolean =
        password.length >= 6 && password.any { it.isDigit() } && password.any { it.isLetter() }
}
