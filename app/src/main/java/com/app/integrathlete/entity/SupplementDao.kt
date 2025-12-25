package com.app.integrathlete.entity

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object per operazioni sul database supplements
 */
@Dao
interface SupplementDao {
    
    /**
     * Osserva tutti gli integratori nel database
     * Ritorna un Flow che emette la lista aggiornata ad ogni modifica
     */
    @Query("SELECT * FROM supplements ORDER BY name ASC")
    fun getAllSupplements(): Flow<List<SupplementEntity>>
    
    /**
     * Osserva un singolo integratore per ID
     */
    @Query("SELECT * FROM supplements WHERE id = :id")
    fun getSupplementById(id: Int): Flow<SupplementEntity?>
    
    /**
     * Inserisce o aggiorna una lista di integratori
     * OnConflictStrategy.REPLACE sovrascrive se esiste già
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(supplements: List<SupplementEntity>)
    
    /**
     * Aggiorna lo stato preferito di un integratore
     * Ritorna il numero di righe aggiornate
     */
    @Query("UPDATE supplements SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun updateFavorite(id: Int, isFavorite: Boolean): Int
    
    /**
     * Aggiorna un integratore completo
     * Usato per aggiornare prodotti e altri campi
     */
    @Update
    suspend fun update(supplement: SupplementEntity)
}
