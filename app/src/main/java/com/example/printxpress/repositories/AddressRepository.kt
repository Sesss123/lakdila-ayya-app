package com.example.printxpress.repositories

import com.example.printxpress.dao.AddressDao
import com.example.printxpress.entities.AddressEntity

class AddressRepository(private val addressDao: AddressDao) {
    suspend fun createAddress(addressEntity: AddressEntity): Long = addressDao.insert(addressEntity)
    suspend fun getByUser(userId: Int): List<AddressEntity> = addressDao.getAddressesByUser(userId)
}
