package com.example.printxpress.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.printxpress.entities.UserEntity

@Dao
interface UserDao {
    @Insert
    suspend fun insertUser(userEntity: UserEntity): Long

    @Query("SELECT * FROM users WHERE (email = :emailOrPhone OR phone = :emailOrPhone) AND password = :password LIMIT 1")
    suspend fun login(emailOrPhone: String, password: String): UserEntity?

    @Query("SELECT * FROM users WHERE id = :id LIMIT 1")
    suspend fun getById(id: Int): UserEntity?

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getByEmail(email: String): UserEntity?
}
