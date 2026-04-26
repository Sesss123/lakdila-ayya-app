package com.example.printxpress.utils

import android.app.Application
import com.example.printxpress.database.AppDatabase
import com.example.printxpress.entities.ProductEntity
import com.example.printxpress.entities.PromotionEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class PrintXpressApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        NotificationHelper.createChannel(this)
        preloadData()
    }

    private fun preloadData() {
        CoroutineScope(Dispatchers.IO).launch {
            val db = AppDatabase.getInstance(this@PrintXpressApplication)
            if (db.productDao().count() == 0) {
                db.productDao().insertAll(
                    listOf(
                        ProductEntity(name = "Business Cards", category = "Cards", description = "Professional cards for your business.", startingPrice = 1500.0, sizeOptions = "Standard,Square", materialOptions = "Matte,Glossy"),
                        ProductEntity(name = "Flyers", category = "Paper Prints", description = "Promotional flyers for campaigns.", startingPrice = 2500.0, sizeOptions = "A5,A4", materialOptions = "80gsm,120gsm"),
                        ProductEntity(name = "Posters", category = "Paper Prints", description = "Event and marketing posters.", startingPrice = 3500.0, sizeOptions = "A3,A2", materialOptions = "Matte,Glossy"),
                        ProductEntity(name = "Banners", category = "Large Format", description = "Outdoor and indoor banners.", startingPrice = 5000.0, sizeOptions = "2x4ft,3x6ft", materialOptions = "Flex,Vinyl"),
                        ProductEntity(name = "Stickers", category = "Labels", description = "Custom shape stickers.", startingPrice = 1800.0, sizeOptions = "Small,Medium,Large", materialOptions = "Paper,Vinyl"),
                        ProductEntity(name = "Mugs", category = "Merchandise", description = "Photo and logo printed mugs.", startingPrice = 1200.0, sizeOptions = "11oz,15oz", materialOptions = "Ceramic"),
                        ProductEntity(name = "T-Shirts", category = "Merchandise", description = "Printed cotton T-Shirts.", startingPrice = 2200.0, sizeOptions = "S,M,L,XL", materialOptions = "Cotton,Polyester")
                    )
                )
            }

            if (db.promotionDao().count() == 0) {
                db.promotionDao().insertAll(
                    listOf(
                        PromotionEntity(title = "New Year Print Pack", description = "Save 20% on cards + flyers combo", validUntil = "2026-12-31"),
                        PromotionEntity(title = "Bulk Business Card Discount", description = "Order 1000+ cards and get 15% off", validUntil = "2026-10-31"),
                        PromotionEntity(title = "Student Poster Offer", description = "Student ID holders get discounted poster prints", validUntil = "2026-09-30"),
                        PromotionEntity(title = "Festive Mug Design Package", description = "Free mug design setup with festive bundles", validUntil = "2026-12-24")
                    )
                )
            }
        }
    }
}
