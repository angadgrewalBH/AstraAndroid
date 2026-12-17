package com.astra.android.feature.diagnostics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.astra.android.data.repository.DiagnosticsRepository
import com.astra.android.data.repository.DiagnosticsReport
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class DiagnosticsViewModel(diagnostics: DiagnosticsRepository) : ViewModel() {

    val report: StateFlow<DiagnosticsReport?> = diagnostics.report.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        null
    )
}
