package com.example.a211588_aisyah_drnorizal_project1

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * VIEWMODEL (Part 3)
 * ONE ViewModel holds SmartBillUiState for all 5 screens.
 * No Room / Firebase: data lives only in this StateFlow while the app is open.
 * It survives screen rotation because a ViewModel outlives the Activity.
 */
class SmartBillViewModel : ViewModel() {

    // Private + mutable: only the ViewModel can change it
    private val _uiState = MutableStateFlow(SmartBillUiState())

    // Public + read-only: screens can only observe it
    val uiState: StateFlow<SmartBillUiState> = _uiState.asStateFlow()

    /**
     * Screen 2 (Meter Reading) -> Screen 3 (Calculation)
     * Checks the input and makes a draft bill. Returns false if input is invalid.
     */
    fun calculateDraft(period: String, kwhText: String): Boolean {
        val kwh = kwhText.trim().toIntOrNull()
        if (period.isBlank() || kwh == null || kwh <= 0) {
            return false
        }

        // New id = biggest id so far + 1
        val nextId = (_uiState.value.bills.maxOfOrNull { it.id } ?: 0) + 1

        _uiState.update { current ->
            current.copy(draftBill = calculateBill(nextId, period.trim(), kwh))
        }
        return true
    }

    /**
     * Screen 3: ADD ITEM.
     * Puts the draft bill at the top of the list and selects it,
     * so Home, History and Bill Details all show the new bill.
     */
    fun saveDraft() {
        val draft = _uiState.value.draftBill ?: return
        _uiState.update { current ->
            current.copy(
                bills = listOf(draft) + current.bills,
                selectedBillId = draft.id
            )
        }
    }

    /** Screen 4 (History) / Home: remember which bill to show on Screen 5. */
    fun selectBill(id: Int) {
        _uiState.update { it.copy(selectedBillId = id) }
    }

    /** Screen 5: change one bill in the list to Paid. */
    fun markAsPaid(id: Int) {
        _uiState.update { current ->
            current.copy(
                bills = current.bills.map { bill ->
                    if (bill.id == id) bill.copy(isPaid = true) else bill
                }
            )
        }
    }
}
