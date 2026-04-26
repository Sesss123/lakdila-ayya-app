package com.example.printxpress.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.printxpress.entities.ProductEntity

@Dao
interface ProductDao {
    @Insert
    suspend fun insertAll(products: List<ProductEntity>)

    @Query("SELECT * FROM products")
    suspend fun getAll(): List<ProductEntity>

    @Query("SELECT * FROM products WHERE category = :category")
    suspend fun getByCategory(category: String): List<ProductEntity>

    @Query("SELECT * FROM products WHERE id = :id LIMIT 1")
    suspend fun getById(id: Int): ProductEntity?

    @Query("SELECT COUNT(*) FROM products")
    suspend fun count(): Int
}
