package com.example.printxpress.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.printxpress.entities.AddressEntity

@Dao
interface AddressDao {
    @Insert
    suspend fun insert(addressEntity: AddressEntity): Long

    @Query("SELECT * FROM addresses WHERE userId = :userId")
    suspend fun getAddressesByUser(userId: Int): List<AddressEntity>
}
