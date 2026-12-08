package com.example.mbararagrocerydeliveryapp.data.model

data class Product(
    val productId: String = "",
    val vendorId: String = "",
    val vendorName: String = "",
    val name: String = "",
    val description: String = "",
    val priceUGX: Double = 0.0,
    val category: String = "Produce",
    val unit: String = "kg",
    val imageUrl: String = "",
    val isAvailable: Boolean = true,
    val stockQuantity: Int = 100
)
