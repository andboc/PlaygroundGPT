package com.meditrac.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.meditrac.feature.addmedication.AddMedicationScreen
import com.meditrac.feature.dashboard.DashboardScreen
import com.meditrac.feature.history.HistoryScreen
import com.meditrac.feature.medicationdetail.MedicationDetailScreen
import com.meditrac.feature.medicationlist.MedicationListScreen
import com.meditrac.feature.scan.ScanMedicationScreen
import com.meditrac.feature.scheduleeditor.ScheduleEditorScreen
import com.meditrac.feature.settings.SettingsScreen

object Routes {
    const val Dashboard = "dashboard"
    const val MedicationList = "medication_list"
    const val MedicationDetail = "medication_detail"
    const val AddMedication = "add_medication"
    const val Scan = "scan"
    const val ScheduleEditor = "schedule_editor"
    const val History = "history"
    const val Settings = "settings"
}

@Composable
fun MediTracNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Routes.Dashboard) {
        composable(Routes.Dashboard) {
            DashboardScreen(
                onOpenList = { navController.navigate(Routes.MedicationList) },
                onAddMedication = { navController.navigate(Routes.AddMedication) },
            )
        }
        composable(Routes.MedicationList) { MedicationListScreen() }
        composable(Routes.MedicationDetail) { MedicationDetailScreen() }
        composable(Routes.AddMedication) { AddMedicationScreen(onScanClick = { navController.navigate(Routes.Scan) }) }
        composable(Routes.Scan) { ScanMedicationScreen() }
        composable(Routes.ScheduleEditor) { ScheduleEditorScreen() }
        composable(Routes.History) { HistoryScreen() }
        composable(Routes.Settings) { SettingsScreen() }
    }
}
