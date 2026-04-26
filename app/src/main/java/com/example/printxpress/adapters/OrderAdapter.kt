package com.example.printxpress.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.printxpress.databinding.ItemOrderBinding
import com.example.printxpress.entities.OrderEntity

class OrderAdapter(
    private val items: List<OrderEntity>,
    private val onClick: (OrderEntity) -> Unit
) : RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {

    inner class OrderViewHolder(val binding: ItemOrderBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        return OrderViewHolder(ItemOrderBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val order = items[position]
        holder.binding.tvOrderTitle.text = "Order #${order.id} - ${order.productName}"
        holder.binding.tvOrderStatus.text = order.status
        holder.binding.root.setOnClickListener { onClick(order) }
    }
}
