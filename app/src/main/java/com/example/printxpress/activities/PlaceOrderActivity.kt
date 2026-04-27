package com.example.printxpress.activities

import android.app.DatePickerDialog
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.printxpress.database.AppDatabase
import com.example.printxpress.databinding.ActivityPlaceOrderBinding
import com.example.printxpress.entities.OrderEntity
import com.example.printxpress.repositories.OrderRepository
import com.example.printxpress.repositories.ProductRepository
import com.example.printxpress.utils.NotificationHelper
import com.example.printxpress.utils.SessionManager
import kotlinx.coroutines.launch
import java.util.Calendar

class PlaceOrderActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPlaceOrderBinding
    private var selectedArtworkUri: Uri? = null

    private val artworkPicker = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        selectedArtworkUri = uri
        binding.tvArtworkSelected.text = uri?.toString() ?: "No file selected"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPlaceOrderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val db = AppDatabase.getInstance(this)
        val productRepo = ProductRepository(db.productDao())
        val orderRepo = OrderRepository(db.orderDao())
        val userId = SessionManager(this).getLoggedInUserId()
        val productId = intent.getIntExtra("product_id", -1)

        lifecycleScope.launch {
            val product = productRepo.getById(productId)
            if (product == null) {
                toast("Invalid product")
                finish()
                return@launch
            }

            binding.tvProductSummary.text = "${product.name} - LKR ${product.startingPrice}"
            val sizeList = product.sizeOptions.split(",")
            val materialList = product.materialOptions.split(",")

            binding.spSize.adapter = ArrayAdapter(this@PlaceOrderActivity, android.R.layout.simple_spinner_dropdown_item, sizeList)
            binding.spMaterial.adapter = ArrayAdapter(this@PlaceOrderActivity, android.R.layout.simple_spinner_dropdown_item, materialList)

            binding.btnUploadArtwork.setOnClickListener { artworkPicker.launch("image/*") }

            binding.etPreferredDate.setOnClickListener { showDatePicker() }

            binding.rgDeliveryType.setOnCheckedChangeListener { _, checkedId ->
                binding.etDeliveryAddress.visibility = if (checkedId == binding.rbDelivery.id) View.VISIBLE else View.GONE
            }

            binding.btnSubmitOrder.setOnClickListener {
                val qty = binding.etQuantity.text.toString().toIntOrNull() ?: 0
                val size = binding.spSize.selectedItem?.toString().orEmpty()
                val material = binding.spMaterial.selectedItem?.toString().orEmpty()
                val instructions = binding.etInstructions.text.toString().trim()
                val isDelivery = binding.rbDelivery.isChecked
                val address = binding.etDeliveryAddress.text.toString().trim()
                val preferredDate = binding.etPreferredDate.text.toString().trim()

                val fileName = selectedArtworkUri?.lastPathSegment?.lowercase().orEmpty()
                val isValidFile = fileName.endsWith(".pdf") || fileName.endsWith(".jpg") || fileName.endsWith(".jpeg") || fileName.endsWith(".png")

                when {
                    qty <= 0 -> toast("Quantity must be greater than 0")
                    size.isEmpty() -> toast("Size must be selected")
                    material.isEmpty() -> toast("Material must be selected")
                    selectedArtworkUri != null && !isValidFile -> toast("Please select a PDF, JPG, or PNG file")
                    selectedArtworkUri == null && instructions.isEmpty() -> toast("Provide artwork upload or custom instruction")
                    isDelivery && address.isEmpty() -> toast("Delivery address required")
                    preferredDate.isEmpty() -> toast("Preferred date cannot be empty")
                    else -> lifecycleScope.launch {
                        val order = OrderEntity(
                            userId = userId,
                            productId = product.id,
                            productName = product.name,
                            quantity = qty,
                            size = size,
                            material = material,
                            artworkPath = selectedArtworkUri?.toString(),
                            customInstructions = instructions.ifEmpty { null },
                            deliveryType = if (isDelivery) "Delivery" else "Pickup",
                            deliveryAddress = if (isDelivery) address else null,
                            preferredDate = preferredDate
                        )
                        orderRepo.createOrder(order)
                        NotificationHelper.showNotification(this@PlaceOrderActivity, "Order Submitted", "Your print order for ${product.name} is now Pending")
                        toast("Order submitted successfully")
                        finish()
                    }
                }
            }
        }
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        DatePickerDialog(
            this,
            { _, year, month, dayOfMonth ->
                val dateString = "%04d-%02d-%02d".format(year, month + 1, dayOfMonth)
                binding.etPreferredDate.setText(dateString)
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun toast(msg: String) = Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
}
