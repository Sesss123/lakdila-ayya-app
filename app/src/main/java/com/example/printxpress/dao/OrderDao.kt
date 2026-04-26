package com.example.printxpress.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.printxpress.entities.OrderEntity

@Dao
interface OrderDao {
    @Insert
    suspend fun insert(orderEntity: OrderEntity): Long

    @Update
    suspend fun update(orderEntity: OrderEntity)

    @Query("SELECT * FROM orders WHERE userId = :userId ORDER BY createdAt DESC")
    suspend fun getOrdersByUser(userId: Int): List<OrderEntity>

    @Query("SELECT * FROM orders WHERE id = :orderId LIMIT 1")
    suspend fun getById(orderId: Int): OrderEntity?
}
