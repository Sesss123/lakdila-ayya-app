package com.example.printxpress.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart")
data class CartEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,
    val productId: Int,
    val productName: String,
    val price: Double,
    val quantity: Int,
    val size: String,
    val material: String,
    val artworkPath: String? = null
)
