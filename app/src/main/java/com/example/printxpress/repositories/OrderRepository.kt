package com.example.printxpress.repositories

import com.example.printxpress.dao.OrderDao
import com.example.printxpress.entities.OrderEntity

class OrderRepository(private val orderDao: OrderDao) {
    suspend fun createOrder(orderEntity: OrderEntity): Long = orderDao.insert(orderEntity)
    suspend fun updateOrder(orderEntity: OrderEntity) = orderDao.update(orderEntity)
    suspend fun getOrdersByUser(userId: Int): List<OrderEntity> = orderDao.getOrdersByUser(userId)
    suspend fun getById(orderId: Int): OrderEntity? = orderDao.getById(orderId)
}
