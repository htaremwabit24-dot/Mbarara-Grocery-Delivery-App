package com.example.mbararagrocerydeliveryapp.data.model

data class OrderItem(
    val productId: String = "",
    val productName: String = "",
    val vendorId: String = "",
    val quantity: Int = 1,
    val unitPriceUGX: Double = 0.0,
    val totalPriceUGX: Double = 0.0,
    val substitutionNote: String? = null,
    val isOutOfStock: Boolean = false
)
