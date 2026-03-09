package com.meditrac.core.designsystem.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.meditrac.core.common.model.DoseEvent
import com.meditrac.core.common.model.Medication

@Composable
fun MediCard(title: String, content: @Composable () -> Unit) {
    Card(Modifier.fillMaxWidth()) { Column { Text(title, style = MaterialTheme.typography.titleMedium); content() } }
}

@Composable
fun StatusChip(label: String) = AssistChip(onClick = {}, label = { Text(label) })

@Composable
fun TimelineItem(event: DoseEvent) {
    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
        Text(event.scheduledAt.toString())
        Text(event.status.name)
    }
}

@Composable
fun MedicationRow(medication: Medication) {
    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
        Text(medication.name)
        Text("Scorta: ${medication.stockQuantity}")
    }
}
