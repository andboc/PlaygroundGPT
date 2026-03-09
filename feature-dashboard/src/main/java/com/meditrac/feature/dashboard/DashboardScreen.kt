package com.meditrac.feature.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.meditrac.core.common.model.DoseEvent
import com.meditrac.core.common.model.DoseStatus
import com.meditrac.core.common.model.Medication
import com.meditrac.core.common.repository.DoseEventRepository
import com.meditrac.core.common.usecase.MarkDoseAsTaken
import com.meditrac.core.designsystem.component.MediCard
import com.meditrac.core.designsystem.component.MedicationRow
import com.meditrac.core.designsystem.component.TimelineItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.Instant
import javax.inject.Inject

data class DashboardUiState(
    val next6Hours: List<DoseEvent> = emptyList(),
    val today: List<DoseEvent> = emptyList(),
    val lowStock: List<Medication> = emptyList(),
)

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val markDoseAsTaken: MarkDoseAsTaken,
) : ViewModel() {
    private val _state = MutableStateFlow(previewDashboardState())
    val state: StateFlow<DashboardUiState> = _state.asStateFlow()

    fun onMarkTaken(eventId: Long, medicationId: Long) {
        viewModelScope.launch { markDoseAsTaken(eventId, medicationId) }
    }
}

@Composable
fun DashboardScreen(
    onOpenList: () -> Unit,
    onAddMedication: () -> Unit,
    viewModel: DashboardViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        MediCard("Prossime 6 ore") { state.next6Hours.forEach { TimelineItem(it) } }
        MediCard("Oggi") { state.today.forEach { TimelineItem(it) } }
        MediCard("Scorte basse") { state.lowStock.forEach { MedicationRow(it) } }
        Button(onClick = { state.next6Hours.firstOrNull()?.let { viewModel.onMarkTaken(it.id, it.medicationId) } }) {
            Text("Segna prossima dose come assunta")
        }
        Button(onClick = onOpenList) { Text("Apri farmaci") }
        Button(onClick = onAddMedication) { Text("Aggiungi farmaco") }
    }
}

fun previewDashboardState() = DashboardUiState(
    next6Hours = listOf(DoseEvent(1, 1, Instant.now().plusSeconds(900), DoseStatus.PLANNED)),
    today = listOf(DoseEvent(2, 2, Instant.now().plusSeconds(3600), DoseStatus.PLANNED)),
    lowStock = listOf(Medication(1, "Paracetamolo", "Compresse", "500mg", 4, 5)),
)
