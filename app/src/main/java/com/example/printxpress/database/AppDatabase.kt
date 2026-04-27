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

import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

import com.example.printxpress.dao.CartDao
import com.example.printxpress.dao.CategoryDao
import com.example.printxpress.dao.NotificationDao
import com.example.printxpress.entities.CartEntity
import com.example.printxpress.entities.CategoryEntity
import com.example.printxpress.entities.NotificationEntity

@Database(
    entities = [
        UserEntity::class,
        ProductEntity::class,
        OrderEntity::class,
        AddressEntity::class,
        PromotionEntity::class,
        CategoryEntity::class,
        CartEntity::class,
        NotificationEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun productDao(): ProductDao
    abstract fun orderDao(): OrderDao
    abstract fun addressDao(): AddressDao
    abstract fun promotionDao(): PromotionDao
    abstract fun categoryDao(): CategoryDao
    abstract fun cartDao(): CartDao
    abstract fun notificationDao(): NotificationDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "printxpress.db"
                )
                .fallbackToDestructiveMigration()
                .addCallback(object : Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        INSTANCE?.let { database ->
                            CoroutineScope(Dispatchers.IO).launch {
                                populateInitialData(database)
                            }
                        }
                    }
                })
                .build()
                INSTANCE = instance
                instance
            }
        }

        private suspend fun populateInitialData(db: AppDatabase) {
            val categoryDao = db.categoryDao()
            if (categoryDao.getAll().isEmpty()) {
                val sampleCategories = listOf(
                    CategoryEntity(name = "Business Cards", iconName = "ic_menu_agenda"),
                    CategoryEntity(name = "Flyers & Posters", iconName = "ic_menu_gallery"),
                    CategoryEntity(name = "Stationery", iconName = "ic_menu_edit"),
                    CategoryEntity(name = "Invitations", iconName = "ic_menu_myplaces"),
                    CategoryEntity(name = "Labels & Stickers", iconName = "ic_menu_send"),
                    CategoryEntity(name = "Custom Apparel", iconName = "ic_menu_slideshow")
                )
                categoryDao.insertAll(sampleCategories)
            }

            val productDao = db.productDao()
            if (productDao.getAll().isEmpty()) {
                val sampleProducts = listOf(
                    ProductEntity(
                        name = "Business Cards",
                        category = "Stationery",
                        description = "Premium quality business cards with matte or glossy finish.",
                        startingPrice = 1500.0,
                        sizeOptions = "3.5x2 inch",
                        materialOptions = "300gsm Art Card"
                    ),
                    ProductEntity(
                        name = "Flyer Printing",
                        category = "Marketing",
                        description = "Colorful flyers to promote your business or event.",
                        startingPrice = 2500.0,
                        sizeOptions = "A5, A4",
                        materialOptions = "128gsm Glossy Paper"
                    ),
                    ProductEntity(
                        name = "Custom T-Shirts",
                        category = "Apparel",
                        description = "High-quality fabric with custom vinyl or screen printing.",
                        startingPrice = 1850.0,
                        sizeOptions = "S, M, L, XL, XXL",
                        materialOptions = "Cotton, Polyester"
                    ),
                    ProductEntity(
                        name = "Poster Printing",
                        category = "Marketing",
                        description = "Large scale posters for events and indoor decoration.",
                        startingPrice = 800.0,
                        sizeOptions = "A3, A2, A1",
                        materialOptions = "200gsm Photo Paper"
                    ),
                    ProductEntity(
                        name = "Personalized Mugs",
                        category = "Gifts",
                        description = "Ceramic mugs with your favorite photos or quotes.",
                        startingPrice = 950.0,
                        sizeOptions = "11oz Standard",
                        materialOptions = "Ceramic"
                    )
                )
                sampleProducts.let { productDao.insertAll(it) }
            }

            val promotionDao = db.promotionDao()
            if (promotionDao.getAll().isEmpty()) {
                val samplePromotions = listOf(
                    PromotionEntity(
                        title = "New Year Special",
                        description = "Get 20% off on all business card orders this month!",
                        validUntil = "2024-12-31"
                    ),
                    PromotionEntity(
                        title = "Bulk Discount",
                        description = "Order more than 1000 flyers and get 15% off.",
                        validUntil = "2024-11-15"
                    )
                )
                samplePromotions.let { promotionDao.insertAll(it) }
            }
        }
    }
}
