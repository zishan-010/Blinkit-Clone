package com.example.blinkitclone.model

import java.util.Date

data class Order(
    val orderId: String,
    val items: List<Product>,
    val totalPrice: Double,
    val status: OrderStatus,
    val date: Date = Date(),
    val deliveryType: DeliveryType,
    val address: String? = null
)

enum class OrderStatus {
    PLACED, PACKING, OUT_FOR_DELIVERY, DELIVERED, CANCELLED
}

enum class DeliveryType {
    HOME_DELIVERY, STORE_PICKUP
}
