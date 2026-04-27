package com.example.printxpress.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.printxpress.entities.NotificationEntity

@Dao
interface NotificationDao {
    @Query("SELECT * FROM notifications WHERE userId = :userId ORDER BY createdAt DESC")
    suspend fun getByUser(userId: Int): List<NotificationEntity>

    @Insert
    suspend fun insert(notification: NotificationEntity)

    @Query("UPDATE notifications SET isRead = 1 WHERE userId = :userId")
    suspend fun markAllAsRead(userId: Int)
}
