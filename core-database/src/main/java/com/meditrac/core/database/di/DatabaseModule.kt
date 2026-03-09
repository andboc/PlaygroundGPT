package com.meditrac.core.database.di

import android.content.Context
import androidx.room.Room
import com.meditrac.core.common.model.DoseEvent
import com.meditrac.core.common.model.DoseStatus
import com.meditrac.core.common.model.Medication
import com.meditrac.core.common.repository.DoseEventRepository
import com.meditrac.core.common.repository.MedicationRepository
import com.meditrac.core.database.MediTracDatabase
import com.meditrac.core.database.dao.DoseEventDao
import com.meditrac.core.database.dao.MedicationDao
import com.meditrac.core.database.entity.DoseEventEntity
import com.meditrac.core.database.entity.MedicationEntity
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.Instant
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides @Singleton
    fun provideDatabase(@ApplicationContext context: Context): MediTracDatabase =
        Room.databaseBuilder(context, MediTracDatabase::class.java, "meditrac.db").build()

    @Provides fun provideMedicationDao(db: MediTracDatabase): MedicationDao = db.medicationDao()
    @Provides fun provideDoseEventDao(db: MediTracDatabase): DoseEventDao = db.doseEventDao()

    @Provides @Singleton
    fun provideMedicationRepository(dao: MedicationDao): MedicationRepository = object : MedicationRepository {
        override fun observeAll(): Flow<List<Medication>> = dao.observeAll().map { list -> list.map { it.toDomain() } }
        override suspend fun add(medication: Medication): Long = dao.insert(medication.toEntity())
        override suspend fun getById(id: Long): Medication? = dao.getById(id)?.toDomain()
        override suspend fun updateStock(id: Long, newStock: Int) = dao.updateStock(id, newStock)
    }

    @Provides @Singleton
    fun provideDoseEventRepository(dao: DoseEventDao): DoseEventRepository = object : DoseEventRepository {
        override fun upcoming(from: Instant, to: Instant): Flow<List<DoseEvent>> = dao.upcoming(from.epochSecond, to.epochSecond).map { it.map { e -> e.toDomain() } }
        override suspend fun insertAll(events: List<DoseEvent>) = dao.insertAll(events.map { it.toEntity() })
        override suspend fun markAsTaken(eventId: Long, takenAt: Instant) = dao.markAsTaken(eventId)
        override suspend fun snooze(eventId: Long, minutes: Int) = Unit
    }
}

private fun Medication.toEntity() = MedicationEntity(id, name, dosageForm, strength, stockQuantity, lowStockThreshold)
private fun MedicationEntity.toDomain() = Medication(id, name, dosageForm, strength, stockQuantity, lowStockThreshold)
private fun DoseEvent.toEntity() = DoseEventEntity(id, medicationId, scheduledAt.epochSecond, status.name)
private fun DoseEventEntity.toDomain() = DoseEvent(id, medicationId, Instant.ofEpochSecond(scheduledAtEpochSec), DoseStatus.valueOf(status))
