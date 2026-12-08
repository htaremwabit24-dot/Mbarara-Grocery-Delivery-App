package com.example.mbararagrocerydeliveryapp.data.model

data class User(
    val id: String = "",
    val name: String = "",
    val phone: String = "",
    val role: UserRole = UserRole.CUSTOMER,
    val status: UserStatus = UserStatus.ACTIVE,
    val ninOrIdNumber: String? = null,
    val businessDetails: String? = null,
    val walletBalanceUGX: Double = 0.0,
    val fcmToken: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)
