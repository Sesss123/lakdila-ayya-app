package com.example.printxpress.repositories

import com.example.printxpress.dao.ProductDao
import com.example.printxpress.entities.ProductEntity

class ProductRepository(private val productDao: ProductDao) {
    suspend fun getAll(): List<ProductEntity> = productDao.getAll()
    suspend fun getByCategory(category: String): List<ProductEntity> = productDao.getByCategory(category)
    suspend fun getById(id: Int): ProductEntity? = productDao.getById(id)
}
