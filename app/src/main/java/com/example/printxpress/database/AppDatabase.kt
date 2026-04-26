package com.example.printxpress.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.printxpress.dao.AddressDao
import com.example.printxpress.dao.OrderDao
import com.example.printxpress.dao.ProductDao
import com.example.printxpress.dao.PromotionDao
import com.example.printxpress.dao.UserDao
import com.example.printxpress.entities.AddressEntity
import com.example.printxpress.entities.OrderEntity
import com.example.printxpress.entities.ProductEntity
import com.example.printxpress.entities.PromotionEntity
import com.example.printxpress.entities.UserEntity

@Database(
    entities = [UserEntity::class, ProductEntity::class, OrderEntity::class, AddressEntity::class, PromotionEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun productDao(): ProductDao
    abstract fun orderDao(): OrderDao
    abstract fun addressDao(): AddressDao
    abstract fun promotionDao(): PromotionDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "printxpress.db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
