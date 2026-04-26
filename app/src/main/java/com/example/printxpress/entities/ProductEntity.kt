package com.example.printxpress.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val category: String,
    val description: String,
    val startingPrice: Double,
    val sizeOptions: String,
    val materialOptions: String,
    val imageName: String = "ic_printxpress_logo"
)
