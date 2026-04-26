package com.example.printxpress.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.printxpress.database.AppDatabase
import com.example.printxpress.databinding.ActivityProfileBinding
import com.example.printxpress.repositories.UserRepository
import com.example.printxpress.utils.SessionManager
import kotlinx.coroutines.launch

class ProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val repo = UserRepository(AppDatabase.getInstance(this).userDao())
        val session = SessionManager(this)
        val userId = session.getLoggedInUserId()

        lifecycleScope.launch {
            val user = repo.getById(userId)
            binding.tvName.text = user?.fullName ?: "Guest"
            binding.tvEmail.text = user?.email ?: "-"
            binding.tvPhone.text = user?.phone ?: "-"
        }

        binding.btnLogout.setOnClickListener {
            session.logout()
            startActivity(Intent(this, LoginActivity::class.java))
            finishAffinity()
        }
    }
}
