package com.example.printxpress.repositories

import com.example.printxpress.dao.UserDao
import com.example.printxpress.entities.UserEntity

class UserRepository(private val userDao: UserDao) {
    suspend fun register(userEntity: UserEntity): Long = userDao.insertUser(userEntity)

    suspend fun login(emailOrPhone: String, password: String): UserEntity? = userDao.login(emailOrPhone, password)

    suspend fun getById(id: Int): UserEntity? = userDao.getById(id)

    suspend fun getByEmail(email: String): UserEntity? = userDao.getByEmail(email)
}
