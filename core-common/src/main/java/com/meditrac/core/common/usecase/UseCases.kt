package com.meditrac.core.common.usecase

import com.meditrac.core.common.model.DoseEvent
import com.meditrac.core.common.model.DoseStatus
import com.meditrac.core.common.model.DrugLookupResult
import com.meditrac.core.common.model.Medication
import com.meditrac.core.common.model.Schedule
import com.meditrac.core.common.repository.DoseEventRepository
import com.meditrac.core.common.repository.DrugCatalogDataSource
import com.meditrac.core.common.repository.MedicationRepository
import java.time.Instant
import java.time.ZoneOffset

class AddMedication(private val medicationRepository: MedicationRepository) {
    suspend operator fun invoke(medication: Medication): Long = medicationRepository.add(medication)
}

class UpdateMedicationStock(private val medicationRepository: MedicationRepository) {
    suspend operator fun invoke(medicationId: Long, delta: Int) {
        val current = medicationRepository.getById(medicationId) ?: return
        medicationRepository.updateStock(medicationId, (current.stockQuantity + delta).coerceAtLeast(0))
    }
}

class GenerateDoseEvents(private val doseEventRepository: DoseEventRepository) {
    suspend operator fun invoke(schedule: Schedule, dayStart: Instant) {
        val date = dayStart.atZone(ZoneOffset.UTC).toLocalDate()
        val events = schedule.times.map { time ->
            DoseEvent(
                medicationId = schedule.medicationId,
                scheduledAt = date.atTime(time).toInstant(ZoneOffset.UTC),
                status = DoseStatus.PLANNED,
            )
        }
        doseEventRepository.insertAll(events)
    }
}

class MarkDoseAsTaken(
    private val doseEventRepository: DoseEventRepository,
    private val updateMedicationStock: UpdateMedicationStock,
) {
    suspend operator fun invoke(eventId: Long, medicationId: Long) {
        doseEventRepository.markAsTaken(eventId, Instant.now())
        updateMedicationStock(medicationId, -1)
    }
}

class SnoozeDoseReminder(private val doseEventRepository: DoseEventRepository) {
    suspend operator fun invoke(eventId: Long, minutes: Int = 15) = doseEventRepository.snooze(eventId, minutes)
}

class CheckLowStock {
    operator fun invoke(medication: Medication): Boolean = medication.stockQuantity <= medication.lowStockThreshold
}

class SearchDrugByBarcode(private val catalogDataSource: DrugCatalogDataSource) {
    suspend operator fun invoke(code: String): DrugLookupResult? = catalogDataSource.lookupByBarcode(code)
}
