package com.example.printxpress.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.printxpress.databinding.ItemCartBinding
import com.example.printxpress.entities.CartEntity

class CartAdapter(private val items: List<CartEntity>, private val onRemove: (CartEntity) -> Unit) :
    RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(val binding: ItemCartBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = ItemCartBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CartViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvName.text = item.productName
        holder.binding.tvDetails.text = "Size: ${item.size} | Qty: ${item.quantity}"
        holder.binding.tvPrice.text = "LKR ${item.price * item.quantity}"
        holder.binding.btnRemove.setOnClickListener { onRemove(item) }
    }

    override fun getItemCount() = items.size
}
