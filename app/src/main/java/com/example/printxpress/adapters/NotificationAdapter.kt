package com.example.printxpress.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.printxpress.databinding.ItemNotificationBinding
import com.example.printxpress.entities.NotificationEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class NotificationAdapter(private val notifications: List<NotificationEntity>) :
    RecyclerView.Adapter<NotificationAdapter.NotificationViewHolder>() {

    class NotificationViewHolder(val binding: ItemNotificationBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotificationViewHolder {
        val binding = ItemNotificationBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NotificationViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NotificationViewHolder, position: Int) {
        val notification = notifications[position]
        holder.binding.tvTitle.text = notification.title
        holder.binding.tvMessage.text = notification.message
        val sdf = SimpleDateFormat("MMM dd, HH:mm", Locale.getDefault())
        holder.binding.tvDate.text = sdf.format(Date(notification.createdAt))
    }

    override fun getItemCount() = notifications.size
}
