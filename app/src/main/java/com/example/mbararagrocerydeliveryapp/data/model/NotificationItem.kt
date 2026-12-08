package com.example.mbararagrocerydeliveryapp.data.model

data class NotificationItem(
    val notificationId: String = "",
    val userId: String = "",
    val title: String = "",
    val message: String = "",
    val orderId: String = "",
    val stageIndex: Int = 1,
    val isRead: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)
