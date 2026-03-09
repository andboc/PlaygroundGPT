package com.meditrac.core.common.model

import java.time.Instant
import java.time.LocalTime

data class Medication(
    val id: Long = 0,
    val name: String,
    val dosageForm: String,
    val strength: String,
    val stockQuantity: Int,
    val lowStockThreshold: Int,
)

data class Schedule(
    val id: Long = 0,
    val medicationId: Long,
    val times: List<LocalTime>,
    val doseAmount: Double,
)

enum class DoseStatus { PLANNED, TAKEN, SNOOZED, SKIPPED }

data class DoseEvent(
    val id: Long = 0,
    val medicationId: Long,
    val scheduledAt: Instant,
    val status: DoseStatus,
)

data class RefillReminder(
    val id: Long = 0,
    val medicationId: Long,
    val triggerAt: Instant,
    val triggered: Boolean,
)

data class DrugSummary(val id: String, val name: String)

data class DrugDetails(val id: String, val name: String, val activeIngredient: String, val notes: String)

data class DrugLookupResult(val rawCode: String, val summary: DrugSummary, val details: DrugDetails?)
