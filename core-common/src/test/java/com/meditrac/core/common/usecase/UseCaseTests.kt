package com.meditrac.core.common.usecase

import com.meditrac.core.common.model.DoseEvent
import com.meditrac.core.common.model.DoseStatus
import com.meditrac.core.common.model.Medication
import com.meditrac.core.common.model.Schedule
import com.meditrac.core.common.repository.DoseEventRepository
import com.meditrac.core.common.repository.MedicationRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.Instant
import java.time.LocalTime

class UseCaseTests {

    @Test
    fun `generate events creates one event for each schedule time`() = runBlocking {
        val repo = FakeDoseEventRepository()
        val useCase = GenerateDoseEvents(repo)
        useCase(Schedule(medicationId = 1, times = listOf(LocalTime.NOON, LocalTime.MIDNIGHT), doseAmount = 1.0), Instant.now())
        assertEquals(2, repo.saved.size)
        assertTrue(repo.saved.all { it.status == DoseStatus.PLANNED })
    }

    @Test
    fun `update medication stock decrements correctly`() = runBlocking {
        val medicationRepo = FakeMedicationRepository(Medication(id = 1, name = "A", dosageForm = "Caps", strength = "10mg", stockQuantity = 10, lowStockThreshold = 3))
        UpdateMedicationStock(medicationRepo)(1, -2)
        assertEquals(8, medicationRepo.single!!.stockQuantity)
    }

    @Test
    fun `check low stock returns true at threshold`() {
        val low = CheckLowStock()(Medication(id = 1, name = "A", dosageForm = "Tabs", strength = "500mg", stockQuantity = 3, lowStockThreshold = 3))
        assertTrue(low)
    }
}

private class FakeDoseEventRepository : DoseEventRepository {
    val saved = mutableListOf<DoseEvent>()
    override fun upcoming(from: Instant, to: Instant): Flow<List<DoseEvent>> = flowOf(emptyList())
    override suspend fun insertAll(events: List<DoseEvent>) { saved.addAll(events) }
    override suspend fun markAsTaken(eventId: Long, takenAt: Instant) = Unit
    override suspend fun snooze(eventId: Long, minutes: Int) = Unit
}

private class FakeMedicationRepository(var single: Medication?) : MedicationRepository {
    override fun observeAll(): Flow<List<Medication>> = flowOf(listOfNotNull(single))
    override suspend fun add(medication: Medication): Long = 1
    override suspend fun getById(id: Long): Medication? = single
    override suspend fun updateStock(id: Long, newStock: Int) { single = single?.copy(stockQuantity = newStock) }
}
