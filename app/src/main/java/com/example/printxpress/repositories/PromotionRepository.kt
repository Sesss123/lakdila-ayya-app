package com.example.printxpress.repositories

import com.example.printxpress.dao.PromotionDao
import com.example.printxpress.entities.PromotionEntity

class PromotionRepository(private val promotionDao: PromotionDao) {
    suspend fun getAll(): List<PromotionEntity> = promotionDao.getAll()
}
