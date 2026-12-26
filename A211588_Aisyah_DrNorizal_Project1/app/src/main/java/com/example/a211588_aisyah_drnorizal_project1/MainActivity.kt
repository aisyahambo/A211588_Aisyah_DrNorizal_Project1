package com.example.a211588_aisyah_drnorizal_project1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.a211588_aisyah_drnorizal_project1.ui.theme.A211588_Aisyah_DrNorizal_Project1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            A211588_Aisyah_DrNorizal_Project1Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    SmartBillApp()
                }
            }
        }
    }
}

// ---------- Previews (each screen with sample data) ----------

@Preview(name = "1 Home", showBackground = true)
@Composable
fun HomePreview() {
    A211588_Aisyah_DrNorizal_Project1Theme(darkTheme = false) {
        HomeScreen(uiState = SmartBillUiState(), onSubmitReadingClicked = {}, onViewBillClicked = {}, onHistoryClicked = {})
    }
}

@Preview(name = "2 Meter Reading", showBackground = true)
@Composable
fun MeterReadingPreview() {
    A211588_Aisyah_DrNorizal_Project1Theme(darkTheme = false) {
        MeterReadingScreen(onCalculateClicked = { _, _ -> true }, onCancelClicked = {})
    }
}

@Preview(name = "3 Calculation", showBackground = true)
@Composable
fun CalculationPreview() {
    A211588_Aisyah_DrNorizal_Project1Theme(darkTheme = false) {
        CalculationScreen(
            draftBill = calculateBill(4, "November 2026", 650),
            previousBill = sampleBills().first(),
            onSaveClicked = {},
            onEditClicked = {}
        )
    }
}

@Preview(name = "4 History", showBackground = true)
@Composable
fun HistoryPreview() {
    A211588_Aisyah_DrNorizal_Project1Theme(darkTheme = false) {
        HistoryScreen(uiState = SmartBillUiState(), onBillClicked = {})
    }
}

@Preview(name = "5 Bill Details", showBackground = true)
@Composable
fun BillDetailsPreview() {
    A211588_Aisyah_DrNorizal_Project1Theme(darkTheme = false) {
        BillDetailsScreen(
            bill = sampleBills().first(),
            customerName = "Aisyah",
            accountNo = "2200 1158 8001",
            onPayClicked = {},
            onBackHomeClicked = {}
        )
    }
}
