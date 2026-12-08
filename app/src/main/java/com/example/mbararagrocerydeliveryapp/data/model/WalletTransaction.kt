package com.example.mbararagrocerydeliveryapp.data.model

enum class TransactionType {
    TOPUP,
    PAYMENT,
    PAYOUT,
    REFUND,
    USSD_FEE
}

enum class PaymentChannel {
    MTN_MOMO,
    AIRTEL_MONEY,
    WALLET,
    CASH
}

data class WalletTransaction(
    val transactionId: String = "",
    val userId: String = "",
    val amountUGX: Double = 0.0,
    val type: TransactionType = TransactionType.PAYMENT,
    val channel: PaymentChannel = PaymentChannel.MTN_MOMO,
    val referenceCode: String = "",
    val description: String = "",
    val status: String = "SUCCESS",
    val timestamp: Long = System.currentTimeMillis()
)
