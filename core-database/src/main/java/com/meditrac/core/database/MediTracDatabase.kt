package com.meditrac.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.meditrac.core.database.dao.DoseEventDao
import com.meditrac.core.database.dao.MedicationDao
import com.meditrac.core.database.entity.DoseEventEntity
import com.meditrac.core.database.entity.MedicationEntity
import com.meditrac.core.database.entity.RefillReminderEntity
import com.meditrac.core.database.entity.ScheduleEntity

@Database(
    entities = [MedicationEntity::class, ScheduleEntity::class, DoseEventEntity::class, RefillReminderEntity::class],
    version = 1,
)
abstract class MediTracDatabase : RoomDatabase() {
    abstract fun medicationDao(): MedicationDao
    abstract fun doseEventDao(): DoseEventDao
}
