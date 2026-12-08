package com.example.mbararagrocerydeliveryapp.data.model

data class SubOrder(
    val subOrderId: String = "",
    val mainOrderId: String = "",
    val vendorId: String = "",
    val vendorName: String = "",
    val items: List<OrderItem> = emptyList(),
    val subtotalUGX: Double = 0.0,
    val status: OrderStatus = OrderStatus.PLACED,
    val collectorId: String? = null,
    val qrCodePayload: String = "",
    val collectedAt: Long? = null
)
