package com.astra.android.data.repository

import com.astra.android.core.database.dao.ProviderDao
import com.astra.android.data.providers.AiProvider
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

/**
 * The single source of truth for AI provider configurations.
 */
class AiProviderRepository(private val dao: ProviderDao) {

    fun observeAll(): Flow<List<AiProvider>> =
        dao.observeAll().map { list -> list.map(AiProvider::fromEntity) }

    fun observeActive(): Flow<AiProvider?> =
        dao.observeActive().map { it?.let(AiProvider::fromEntity) }

    suspend fun save(provider: AiProvider) {
        dao.upsert(provider.toEntity())
    }

    suspend fun delete(id: String) {
        dao.delete(id)
    }

    /**
     * Enables one provider (disabling the others) or disables it.
     */
    suspend fun setEnabled(id: String, enabled: Boolean) {
        if (enabled) {
            dao.disableAll()
        }
        dao.setEnabled(id, enabled)
    }
}
