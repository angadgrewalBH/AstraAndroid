package com.astra.android.core.network

import kotlinx.coroutines.flow.StateFlow

/**
 * Abstraction over platform connectivity so the rest of the app can stay
 * decoupled from Android's ConnectivityManager.
 */
interface ConnectivityObserver {
    val state: StateFlow<ConnectionState>
}
