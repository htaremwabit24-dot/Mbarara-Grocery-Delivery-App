package com.example.mbararagrocerydeliveryapp.data.model

data class Vendor(
    val vendorId: String = "",
    val shopName: String = "",
    val category: String = "General Groceries",
    val addressName: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val phone: String = "",
    val rating: Double = 5.0,
    val isOpen: Boolean = true,
    val payoutPhone: String = "",
    val imageUrl: String = ""
)
