package com.meditrac.data.drugcatalog.mock

import com.meditrac.core.common.model.DrugDetails
import com.meditrac.core.common.model.DrugLookupResult
import com.meditrac.core.common.model.DrugSummary
import com.meditrac.core.common.repository.DrugCatalogDataSource

class MockDrugCatalogDataSource : DrugCatalogDataSource {
    private val drugs = listOf(
        DrugDetails("1", "Paracetamolo", "Paracetamolo", "Uso informativo: seguire sempre indicazioni mediche."),
        DrugDetails("2", "Ibuprofene", "Ibuprofene", "Assumere secondo prescrizione."),
    )

    override suspend fun lookupByBarcode(rawCode: String): DrugLookupResult? {
        val found = drugs.firstOrNull()
        return found?.let { DrugLookupResult(rawCode, DrugSummary(it.id, it.name), it) }
    }

    override suspend fun searchByName(query: String): List<DrugSummary> =
        drugs.filter { it.name.contains(query, ignoreCase = true) }.map { DrugSummary(it.id, it.name) }

    override suspend fun getDrugDetails(id: String): DrugDetails? = drugs.firstOrNull { it.id == id }
}
