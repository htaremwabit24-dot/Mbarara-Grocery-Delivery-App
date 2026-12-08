package com.example.mbararagrocerydeliveryapp.data.model

data class ActivityLog(
    val logId: String = "",
    val userId: String = "",
    val userRole: UserRole = UserRole.CUSTOMER,
    val orderId: String? = null,
    val action: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val accuracy: Float = 0.0f,
    val timestampUtc3: Long = System.currentTimeMillis()
)
