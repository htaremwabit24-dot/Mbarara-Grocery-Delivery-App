package com.example.mbararagrocerydeliveryapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cached_products")
data class ProductEntity(
    @PrimaryKey val productId: String,
    val vendorId: String,
    val vendorName: String,
    val name: String,
    val description: String,
    val priceUGX: Double,
    val category: String,
    val unit: String,
    val imageUrl: String,
    val isAvailable: Boolean,
    val stockQuantity: Int
)
