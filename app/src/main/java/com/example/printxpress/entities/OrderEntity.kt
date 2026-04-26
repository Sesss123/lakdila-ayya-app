package com.example.printxpress.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,
    val productId: Int,
    val productName: String,
    val quantity: Int,
    val size: String,
    val material: String,
    val artworkPath: String?,
    val customInstructions: String?,
    val deliveryType: String,
    val deliveryAddress: String?,
    val preferredDate: String,
    val status: String = "Pending",
    val createdAt: Long = System.currentTimeMillis()
)
