package com.example.mbararagrocerydeliveryapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class CartItemEntity(
    @PrimaryKey val productId: String,
    val vendorId: String,
    val vendorName: String,
    val name: String,
    val priceUGX: Double,
    val unit: String,
    val imageUrl: String,
    val quantity: Int,
    val substitutionNote: String = ""
)
