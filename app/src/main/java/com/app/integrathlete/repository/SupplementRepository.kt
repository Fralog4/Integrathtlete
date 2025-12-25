package com.app.integrathlete.repository

import android.content.Context
import android.util.Log
import com.app.integrathlete.entity.SupplementDao
import com.app.integrathlete.entity.SupplementEntity
import com.app.integrathlete.loader.JsonHelper
import com.app.integrathlete.network.SupplementApiService
import com.app.integrathlete.service.toEntity
import com.app.integrathlete.service.toModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Repository per gestione integratori
 * Implementa pattern Single Source of Truth: Room è la fonte primaria
 * Backend sync in background con fallback a JSON locale
 */
@Singleton
class SupplementRepository @Inject constructor(
    private val supplementDao: SupplementDao,
    private val apiService: SupplementApiService,
    private val context: Context
) {
    
    companion object {
        private const val TAG = "SupplementRepository"
    }
    
    /**
     * Osserva tutti gli integratori dal database locale
     * Single Source of Truth
     */
    fun getAllSupplements(): Flow<List<SupplementEntity>> {
        return supplementDao.getAllSupplements()
    }
    
    /**
     * Osserva un singolo integratore per ID
     */
    fun getSupplementById(id: Int): Flow<SupplementEntity?> {
        return supplementDao.getSupplementById(id)
    }
    
    /**
     * Aggiorna lo stato preferito di un integratore
     */
    suspend fun updateFavorite(id: Int, isFavorite: Boolean) {
        supplementDao.updateFavorite(id, isFavorite)
    }
    
    /**
     * Sincronizza integratori con backend
     * Strategia: prova backend → se fallisce usa JSON locale
     * Salva sempre in Room per offline-first
     */
    suspend fun refreshSupplements() {
        try {
            Log.d(TAG, "Tentativo sync con backend...")
            
            // Prova a recuperare dal backend
            val supplementsDto = apiService.getSupplements()
            val entities = supplementsDto.map { it.toEntity() }
            
            // Salva nel database locale
            supplementDao.insertAll(entities)
            Log.d(TAG, "Sync backend completato: ${entities.size} integratori")
            
        } catch (e: Exception) {
            Log.w(TAG, "Backend non disponibile, carico da JSON locale: ${e.message}")
            
            // Fallback: carica da assets/supplements.json
            try {
                val supplementsFromJson = JsonHelper.loadSupplements(context)
                val entities = supplementsFromJson.map { supplement ->
                    SupplementEntity(
                        id = supplement.id,
                        name = supplement.name,
                        imageUrl = supplement.imageUrl,
                        forms = supplement.forms,
                        sports = supplement.sports,
                        description = supplement.description,
                        studies = supplement.studies,
                        products = supplement.products,
                        isFavorite = false
                    )
                }
                
                supplementDao.insertAll(entities)
                Log.d(TAG, "Caricati ${entities.size} integratori da JSON locale")
                
            } catch (jsonError: Exception) {
                Log.e(TAG, "Errore caricamento JSON locale: ${jsonError.message}")
                throw jsonError
            }
        }
    }
    
    /**
     * Aggiorna prodotti real-time per un integratore specifico
     * Chiamata al backend per prezzi aggiornati
     */
    suspend fun refreshProducts(supplementId: Int) {
        try {
            Log.d(TAG, "Aggiornamento prodotti per integratore $supplementId...")
            
            val productsDto = apiService.getProducts(supplementId)
            val products = productsDto.map { it.toModel() }
            
            // Recupera l'entità corrente, aggiorna i prodotti e salva
            val entity = supplementDao.getSupplementById(supplementId).firstOrNull()
            if (entity != null) {
                val updatedEntity = entity.copy(products = products)
                supplementDao.update(updatedEntity)
                Log.d(TAG, "Prodotti aggiornati: ${products.size}")
            }
            
        } catch (e: Exception) {
            Log.w(TAG, "Impossibile aggiornare prodotti da backend: ${e.message}")
            // Non è critico, usa i prodotti già presenti nel database
        }
    }
}
