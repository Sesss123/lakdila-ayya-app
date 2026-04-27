package com.example.printxpress.activities

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.printxpress.adapters.CartAdapter
import com.example.printxpress.database.AppDatabase
import com.example.printxpress.databinding.ActivityCartBinding
import com.example.printxpress.repositories.CartRepository
import com.example.printxpress.utils.SessionManager
import kotlinx.coroutines.launch

class CartActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCartBinding
    private lateinit var cartRepo: CartRepository
    private var userId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { finish() }

        userId = SessionManager(this).getLoggedInUserId()
        cartRepo = CartRepository(AppDatabase.getInstance(this).cartDao())

        binding.rvCart.layoutManager = LinearLayoutManager(this)
        loadCart()

        binding.btnCheckout.setOnClickListener {
            Toast.makeText(this, "Checkout feature coming soon!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadCart() {
        lifecycleScope.launch {
            val items = cartRepo.getByUser(userId)
            binding.rvCart.adapter = CartAdapter(items) { item ->
                lifecycleScope.launch {
                    cartRepo.removeItem(item)
                    loadCart()
                }
            }
            val total = items.sumOf { it.price * it.quantity }
            binding.tvTotal.text = "LKR $total"
        }
    }
}
