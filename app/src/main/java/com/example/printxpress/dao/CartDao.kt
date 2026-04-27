package com.example.printxpress.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.printxpress.entities.CartEntity

@Dao
interface CartDao {
    @Query("SELECT * FROM cart WHERE userId = :userId")
    suspend fun getByUser(userId: Int): List<CartEntity>

    @Insert
    suspend fun addToCart(item: CartEntity)

    @Delete
    suspend fun removeItem(item: CartEntity)

    @Query("DELETE FROM cart WHERE userId = :userId")
    suspend fun clearCart(userId: Int)
}
