package com.example.printxpress.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.printxpress.database.AppDatabase
import com.example.printxpress.databinding.ActivityProductDetailsBinding
import com.example.printxpress.repositories.ProductRepository
import kotlinx.coroutines.launch

class ProductDetailsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProductDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val productId = intent.getIntExtra("product_id", -1)
        val repo = ProductRepository(AppDatabase.getInstance(this).productDao())

        lifecycleScope.launch {
            val product = repo.getById(productId)
            binding.tvName.text = product?.name
            binding.tvDescription.text = product?.description
            binding.tvPrice.text = "LKR ${product?.startingPrice ?: 0.0}"
            binding.tvSizeOptions.text = "Sizes: ${product?.sizeOptions}"
            binding.tvMaterialOptions.text = "Materials: ${product?.materialOptions}"

            binding.btnOrderNow.setOnClickListener {
                startActivity(Intent(this@ProductDetailsActivity, PlaceOrderActivity::class.java).apply {
                    putExtra("product_id", productId)
                })
            }
        }
    }
}
