package com.example.mbararagrocerydeliveryapp.data.model

data class MainOrder(
    val orderId: String = "",
    val customerId: String = "",
    val customerName: String = "",
    val customerPhone: String = "",
    val subOrderIds: List<String> = emptyList(),
    val deliveryAddress: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val totalAmountUGX: Double = 0.0,
    val deliveryFeeUGX: Double = 2000.0,
    val ussdFeeUGX: Double = 0.0,
    val paymentMethod: String = "MTN_MOMO",
    val paymentStatus: String = "HELD_BY_PLATFORM",
    val orderStatus: OrderStatus = OrderStatus.PLACED,
    val hubPackageId: String? = null,
    val riderId: String? = null,
    val deliveryOtp: String = "",
    val isUssdOrder: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
