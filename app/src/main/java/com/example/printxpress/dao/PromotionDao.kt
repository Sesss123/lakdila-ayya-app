package com.example.printxpress.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.printxpress.entities.PromotionEntity

@Dao
interface PromotionDao {
    @Insert
    suspend fun insertAll(promotions: List<PromotionEntity>)

    @Query("SELECT * FROM promotions")
    suspend fun getAll(): List<PromotionEntity>

    @Query("SELECT COUNT(*) FROM promotions")
    suspend fun count(): Int
}
