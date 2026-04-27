package com.example.printxpress.repositories

import com.example.printxpress.dao.CartDao
import com.example.printxpress.entities.CartEntity

class CartRepository(private val cartDao: CartDao) {
    suspend fun getByUser(userId: Int) = cartDao.getByUser(userId)
    suspend fun addToCart(item: CartEntity) = cartDao.addToCart(item)
    suspend fun removeItem(item: CartEntity) = cartDao.removeItem(item)
    suspend fun clearCart(userId: Int) = cartDao.clearCart(userId)
}
