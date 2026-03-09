package com.meditrac.feature.addmedication

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.meditrac.core.common.model.Medication
import com.meditrac.core.common.usecase.AddMedication
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddMedicationViewModel @Inject constructor(private val addMedication: AddMedication) : ViewModel() {
    fun add(name: String) {
        viewModelScope.launch {
            addMedication(Medication(name = name, dosageForm = "Compresse", strength = "500mg", stockQuantity = 20, lowStockThreshold = 5))
        }
    }
}

@Composable
fun AddMedicationScreen(onScanClick: () -> Unit, viewModel: AddMedicationViewModel = hiltViewModel()) {
    var name by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Aggiungi farmaco")
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nome farmaco") })
        Button(onClick = { viewModel.add(name) }) { Text("Salva") }
        Button(onClick = onScanClick) { Text("Scansiona barcode / Data Matrix") }
        Text("Disclaimer: MediTrac non prescrive terapie e non sostituisce indicazioni mediche.")
    }
}
