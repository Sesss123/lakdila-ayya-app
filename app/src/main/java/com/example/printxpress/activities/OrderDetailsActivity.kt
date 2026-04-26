package com.example.printxpress.activities

import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.printxpress.R
import com.example.printxpress.database.AppDatabase
import com.example.printxpress.databinding.ActivityOrderDetailsBinding
import com.example.printxpress.models.OrderStatus
import com.example.printxpress.repositories.OrderRepository
import kotlinx.coroutines.launch

class OrderDetailsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityOrderDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val orderId = intent.getIntExtra("order_id", -1)
        val repo = OrderRepository(AppDatabase.getInstance(this).orderDao())

        lifecycleScope.launch {
            val order = repo.getById(orderId) ?: return@launch
            binding.tvOrderId.text = "Order #${order.id}"
            binding.tvProduct.text = order.productName
            binding.tvStatus.text = order.status
            binding.tvDetails.text = "Qty ${order.quantity}, ${order.size}, ${order.material}"

            paintTimeline(order.status)

            binding.btnCancel.isEnabled = OrderStatus.canCancel(order.status)
            binding.btnReschedule.isEnabled = OrderStatus.canReschedule(order.status)

            binding.btnCancel.setOnClickListener {
                lifecycleScope.launch {
                    repo.updateOrder(order.copy(status = OrderStatus.CANCELLED))
                    binding.tvStatus.text = OrderStatus.CANCELLED
                    paintTimeline(OrderStatus.CANCELLED)
                    toast("Order cancelled")
                    binding.btnCancel.isEnabled = false
                    binding.btnReschedule.isEnabled = false
                }
            }

            binding.btnReschedule.setOnClickListener {
                toast("Reschedule request recorded")
            }
        }
    }

    private fun paintTimeline(currentStatus: String) {
        val activeColor = getColor(R.color.deep_blue)
        val inactiveColor = Color.parseColor("#B0BEC5")

        val statusOrder = listOf(
            OrderStatus.PENDING,
            OrderStatus.PROCESSING,
            OrderStatus.PRINTING,
            OrderStatus.READY,
            OrderStatus.DELIVERED
        )

        val currentIndex = statusOrder.indexOf(currentStatus)

        val chips = listOf(binding.chipPending, binding.chipProcessing, binding.chipPrinting, binding.chipReady, binding.chipDelivered)

        chips.forEachIndexed { index, chip ->
            chip.setChipBackgroundColorResource(if (index <= currentIndex && currentIndex >= 0) R.color.deep_blue else R.color.light_grey)
            chip.setTextColor(if (index <= currentIndex && currentIndex >= 0) Color.WHITE else inactiveColor)
        }

        if (currentStatus == OrderStatus.CANCELLED) {
            chips.forEach { it.setChipBackgroundColorResource(R.color.light_grey); it.setTextColor(inactiveColor) }
            binding.chipCancelled.visibility = android.view.View.VISIBLE
            binding.chipCancelled.setChipBackgroundColorResource(R.color.status_cancelled)
            binding.chipCancelled.setTextColor(Color.WHITE)
        } else {
            binding.chipCancelled.visibility = android.view.View.GONE
        }
    }

    private fun toast(msg: String) = Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
}
