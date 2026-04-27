package com.example.printxpress.models

object OrderStatus {
    const val PENDING = "Pending"
    const val CONFIRMED = "Confirmed"
    const val PROCESSING = "Processing"
    const val PRINTING = "Printing"
    const val READY = "Ready for Pickup"
    const val OUT_FOR_DELIVERY = "Out for Delivery"
    const val DELIVERED = "Delivered"
    const val CANCELLED = "Cancelled"

    fun canCancel(status: String): Boolean = status == PENDING || status == CONFIRMED
    fun canReschedule(status: String): Boolean = status == PENDING || status == CONFIRMED || status == PROCESSING
}
