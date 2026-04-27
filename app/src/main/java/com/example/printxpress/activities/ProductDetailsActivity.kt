package com.example.printxpress.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.printxpress.database.AppDatabase
import com.example.printxpress.databinding.ActivityProductDetailsBinding
import com.example.printxpress.repositories.ProductRepository
import kotlinx.coroutines.launch

import android.widget.Toast
import com.example.printxpress.entities.CartEntity
import com.example.printxpress.repositories.CartRepository
import com.example.printxpress.utils.SessionManager

class ProductDetailsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProductDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val db = AppDatabase.getInstance(this)
        val productRepo = ProductRepository(db.productDao())
        val cartRepo = CartRepository(db.cartDao())
        val session = SessionManager(this)

        val productId = intent.getIntExtra("product_id", -1)

        lifecycleScope.launch {
            val product = productRepo.getById(productId)
            if (product == null) {
                Toast.makeText(this@ProductDetailsActivity, "Product not found", Toast.LENGTH_SHORT).show()
                finish()
                return@launch
            }

            binding.tvName.text = product.name
            binding.tvDescription.text = product.description
            binding.tvPrice.text = "LKR ${product.startingPrice}"
            binding.tvSizeOptions.text = "Available Sizes: ${product.sizeOptions}"
            binding.tvMaterialOptions.text = "Materials: ${product.materialOptions}"

            // Handle Image (assuming drawable name matches or default)
            val resId = resources.getIdentifier(product.imageName, "drawable", packageName)
            if (resId != 0) binding.ivProduct.setImageResource(resId)

            binding.btnAddToCart.setOnClickListener {
                lifecycleScope.launch {
                    val cartItem = CartEntity(
                        userId = session.getLoggedInUserId(),
                        productId = product.id,
                        productName = product.name,
                        price = product.startingPrice,
                        quantity = 1,
                        size = product.sizeOptions.split(",")[0],
                        material = product.materialOptions.split(",")[0]
                    )
                    cartRepo.addToCart(cartItem)
                    Toast.makeText(this@ProductDetailsActivity, "Added to cart!", Toast.LENGTH_SHORT).show()
                }
            }

            binding.btnOrderNow.setOnClickListener {
                startActivity(Intent(this@ProductDetailsActivity, PlaceOrderActivity::class.java).apply {
                    putExtra("product_id", productId)
                })
            }
        }
    }
}
