package com.meditrac.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.meditrac.core.database.entity.DoseEventEntity
import com.meditrac.core.database.entity.MedicationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MedicationDao {
    @Query("SELECT * FROM medications")
    fun observeAll(): Flow<List<MedicationEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: MedicationEntity): Long

    @Query("SELECT * FROM medications WHERE id=:id")
    suspend fun getById(id: Long): MedicationEntity?

    @Query("UPDATE medications SET stockQuantity = :stock WHERE id=:id")
    suspend fun updateStock(id: Long, stock: Int)
}

@Dao
interface DoseEventDao {
    @Query("SELECT * FROM dose_events WHERE scheduledAtEpochSec BETWEEN :from AND :to")
    fun upcoming(from: Long, to: Long): Flow<List<DoseEventEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(events: List<DoseEventEntity>)

    @Query("UPDATE dose_events SET status='TAKEN' WHERE id=:eventId")
    suspend fun markAsTaken(eventId: Long)
}
