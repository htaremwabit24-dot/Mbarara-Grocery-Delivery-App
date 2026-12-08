package com.example.mbararagrocerydeliveryapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface PendingActivityLogDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLog(log: PendingActivityLogEntity)

    @Query("SELECT * FROM pending_activity_logs ORDER BY id ASC")
    suspend fun getPendingLogs(): List<PendingActivityLogEntity>

    @Query("DELETE FROM pending_activity_logs WHERE id IN (:ids)")
    suspend fun deleteLogs(ids: List<Long>)
}
