package com.meditrac.core.common.repository

import com.meditrac.core.common.model.DoseEvent
import com.meditrac.core.common.model.DrugDetails
import com.meditrac.core.common.model.DrugLookupResult
import com.meditrac.core.common.model.DrugSummary
import com.meditrac.core.common.model.Medication
import kotlinx.coroutines.flow.Flow
import java.time.Instant

interface MedicationRepository {
    fun observeAll(): Flow<List<Medication>>
    suspend fun add(medication: Medication): Long
    suspend fun getById(id: Long): Medication?
    suspend fun updateStock(id: Long, newStock: Int)
}

interface DoseEventRepository {
    fun upcoming(from: Instant, to: Instant): Flow<List<DoseEvent>>
    suspend fun insertAll(events: List<DoseEvent>)
    suspend fun markAsTaken(eventId: Long, takenAt: Instant)
    suspend fun snooze(eventId: Long, minutes: Int)
}

interface DrugCatalogDataSource {
    suspend fun lookupByBarcode(rawCode: String): DrugLookupResult?
    suspend fun searchByName(query: String): List<DrugSummary>
    suspend fun getDrugDetails(id: String): DrugDetails?
}
