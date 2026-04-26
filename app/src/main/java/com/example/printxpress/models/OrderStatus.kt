package com.example.printxpress.models

object OrderStatus {
    const val PENDING = "Pending"
    const val PROCESSING = "Processing"
    const val PRINTING = "Printing"
    const val READY = "Ready for Pickup"
    const val DELIVERED = "Delivered"
    const val CANCELLED = "Cancelled"

    fun canCancel(status: String): Boolean = status == PENDING || status == PROCESSING
    fun canReschedule(status: String): Boolean = status == PENDING || status == PROCESSING
}
