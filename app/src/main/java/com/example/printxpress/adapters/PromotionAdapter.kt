package com.example.printxpress.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.printxpress.databinding.ItemPromotionBinding
import com.example.printxpress.entities.PromotionEntity

class PromotionAdapter(private val items: List<PromotionEntity>) : RecyclerView.Adapter<PromotionAdapter.PromotionViewHolder>() {

    inner class PromotionViewHolder(val binding: ItemPromotionBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PromotionViewHolder {
        return PromotionViewHolder(ItemPromotionBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun getItemCount(): Int = items.size

    override fun onBindViewHolder(holder: PromotionViewHolder, position: Int) {
        val promo = items[position]
        holder.binding.tvTitle.text = promo.title
        holder.binding.tvDescription.text = promo.description
        holder.binding.tvValidity.text = "Valid until ${promo.validUntil}"
    }
}
