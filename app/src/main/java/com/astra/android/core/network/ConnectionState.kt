package com.astra.android.core.network

/**
 * High-level connectivity state for the assistant.
 */
sealed interface ConnectionState {
    data object Online : ConnectionState
    data object Offline : ConnectionState
    data object Unknown : ConnectionState
}
