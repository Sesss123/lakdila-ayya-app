package com.example.printxpress.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.printxpress.database.AppDatabase
import com.example.printxpress.databinding.ActivityLoginBinding
import com.example.printxpress.repositories.UserRepository
import com.example.printxpress.utils.SessionManager
import com.example.printxpress.utils.Validators
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val repo = UserRepository(AppDatabase.getInstance(this).userDao())

        binding.btnLogin.setOnClickListener {
            val loginInput = binding.etEmailOrPhone.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            when {
                loginInput.isEmpty() || password.isEmpty() -> toast("Please fill all fields")
                loginInput.contains("@") && !Validators.isValidEmail(loginInput) -> toast("Invalid email format")
                !loginInput.contains("@") && !Validators.isValidPhone(loginInput) -> toast("Invalid phone format")
                else -> {
                    lifecycleScope.launch {
                        val user = repo.login(loginInput, password)
                        if (user != null) {
                            SessionManager(this@LoginActivity).saveLoggedInUser(user.id)
                            startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                            finish()
                        } else {
                            toast("Invalid credentials")
                        }
                    }
                }
            }
        }

        binding.tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    private fun toast(message: String) = Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}
