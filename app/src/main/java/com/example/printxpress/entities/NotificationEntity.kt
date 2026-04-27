package com.example.printxpress.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notifications")
data class NotificationEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,
    val title: String,
    val message: String,
    val type: String, // "Order", "Promotion"
    val isRead: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
