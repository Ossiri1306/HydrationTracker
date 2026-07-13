package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.HydrationRecord
import com.example.data.HydrationRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HydrationViewModel(private val repository: HydrationRepository) : ViewModel() {

    // Daily goal in milliliters (2000 ml = 2 Liters)
    val dailyTargetMl: Int = 2000

    // Chronological water intake records flow
    val records: StateFlow<List<HydrationRecord>> = repository.allRecords
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Current total intake in ml
    val currentIntakeMl: StateFlow<Int> = records
        .map { recordList -> recordList.sumOf { it.amountMl } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )

    // Progress percentage as a fraction between 0.0f and 1.0f
    val progress: StateFlow<Float> = currentIntakeMl
        .map { total -> (total.toFloat() / dailyTargetMl).coerceIn(0f, 1f) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0f
        )

    // Quick increment action
    fun addWater(amountMl: Int) {
        viewModelScope.launch {
            repository.insert(HydrationRecord(amountMl = amountMl))
        }
    }

    // Reset tracking action
    fun resetIntake() {
        viewModelScope.launch {
            repository.clearAll()
        }
    }

    // Factory helper to instantiate the ViewModel with repository dependency
    class Factory(private val repository: HydrationRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(HydrationViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return HydrationViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
