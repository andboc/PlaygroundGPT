package com.meditrac.data.drugcatalog.di

import com.meditrac.core.common.repository.DrugCatalogDataSource
import com.meditrac.data.drugcatalog.mock.MockDrugCatalogDataSource
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DrugCatalogModule {
    @Provides @Singleton
    fun provideDrugCatalogDataSource(): DrugCatalogDataSource = MockDrugCatalogDataSource()
}
