package com.example.mbararagrocerydeliveryapp.data.model

data class HubPackage(
    val packageId: String = "",
    val mainOrderId: String = "",
    val subOrderIds: List<String> = emptyList(),
    val packageQrCode: String = "",
    val middlemanPackerId: String = "",
    val riderId: String? = null,
    val status: OrderStatus = OrderStatus.PACKED,
    val deliveryOtp: String = "",
    val packedAt: Long = System.currentTimeMillis(),
    val deliveredAt: Long? = null
)
