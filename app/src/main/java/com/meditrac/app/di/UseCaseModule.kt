package com.meditrac.app.di

import com.meditrac.core.common.repository.DoseEventRepository
import com.meditrac.core.common.repository.DrugCatalogDataSource
import com.meditrac.core.common.repository.MedicationRepository
import com.meditrac.core.common.usecase.AddMedication
import com.meditrac.core.common.usecase.CheckLowStock
import com.meditrac.core.common.usecase.GenerateDoseEvents
import com.meditrac.core.common.usecase.MarkDoseAsTaken
import com.meditrac.core.common.usecase.SearchDrugByBarcode
import com.meditrac.core.common.usecase.SnoozeDoseReminder
import com.meditrac.core.common.usecase.UpdateMedicationStock
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {
    @Provides fun provideAddMedication(repo: MedicationRepository) = AddMedication(repo)
    @Provides fun provideUpdateStock(repo: MedicationRepository) = UpdateMedicationStock(repo)
    @Provides fun provideGenerateDoseEvents(repo: DoseEventRepository) = GenerateDoseEvents(repo)
    @Provides fun provideMarkTaken(repo: DoseEventRepository, update: UpdateMedicationStock) = MarkDoseAsTaken(repo, update)
    @Provides fun provideSnooze(repo: DoseEventRepository) = SnoozeDoseReminder(repo)
    @Provides fun provideLowStock() = CheckLowStock()
    @Provides fun provideSearch(catalog: DrugCatalogDataSource) = SearchDrugByBarcode(catalog)
}
