package com.example.printxpress.adapters

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.printxpress.activities.ProductDetailsActivity
import com.example.printxpress.databinding.ItemProductBinding
import com.example.printxpress.entities.ProductEntity

class ProductAdapter(private val items: List<ProductEntity>) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    inner class ProductViewHolder(val binding: ItemProductBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        return ProductViewHolder(ItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvProductName.text = item.name
        holder.binding.tvProductCategory.text = item.category
        holder.binding.tvProductPrice.text = "LKR ${item.startingPrice}"
        holder.binding.root.setOnClickListener {
            val context = holder.binding.root.context
            context.startActivity(Intent(context, ProductDetailsActivity::class.java).apply {
                putExtra("product_id", item.id)
            })
        }
    }
}
