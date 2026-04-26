package com.example.printxpress.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.printxpress.database.AppDatabase
import com.example.printxpress.databinding.ActivityRegisterBinding
import com.example.printxpress.entities.UserEntity
import com.example.printxpress.repositories.UserRepository
import com.example.printxpress.utils.Validators
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val repo = UserRepository(AppDatabase.getInstance(this).userDao())

        binding.btnRegister.setOnClickListener {
            val fullName = binding.etFullName.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val phone = binding.etPhone.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()
            val confirm = binding.etConfirmPassword.text.toString().trim()

            when {
                fullName.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty() || confirm.isEmpty() -> toast("All fields are required")
                !Validators.isValidEmail(email) -> toast("Invalid email")
                !Validators.isValidPhone(phone) -> toast("Invalid Sri Lankan phone number")
                !Validators.isStrongPassword(password) -> toast("Weak password: use letters + numbers (min 6)")
                password != confirm -> toast("Password mismatch")
                else -> lifecycleScope.launch {
                    if (repo.getByEmail(email) != null) {
                        toast("Email already registered")
                    } else {
                        repo.register(UserEntity(fullName = fullName, email = email, phone = phone, password = password))
                        toast("Registration successful")
                        startActivity(Intent(this@RegisterActivity, LoginActivity::class.java))
                        finish()
                    }
                }
            }
        }
    }

    private fun toast(message: String) = Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}
