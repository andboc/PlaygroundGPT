package com.meditrac.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "medications")
data class MedicationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val dosageForm: String,
    val strength: String,
    val stockQuantity: Int,
    val lowStockThreshold: Int,
)

@Entity(tableName = "schedules")
data class ScheduleEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val medicationId: Long,
    val timesCsv: String,
    val doseAmount: Double,
)

@Entity(tableName = "dose_events")
data class DoseEventEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val medicationId: Long,
    val scheduledAtEpochSec: Long,
    val status: String,
)

@Entity(tableName = "refill_reminders")
data class RefillReminderEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val medicationId: Long,
    val triggerAtEpochSec: Long,
    val triggered: Boolean,
)
