package com.example.mbararagrocerydeliveryapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pending_activity_logs")
data class PendingActivityLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val logId: String,
    val userId: String,
    val userRole: String,
    val orderId: String?,
    val action: String,
    val latitude: Double,
    val longitude: Double,
    val accuracy: Float,
    val timestampUtc3: Long
)
