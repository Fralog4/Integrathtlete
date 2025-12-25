package com.app.integrathlete.model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.integrathlete.entity.SupplementEntity
import com.app.integrathlete.repository.SupplementRepository
import com.app.integrathlete.service.toModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SupplementViewModel @Inject constructor(
    private val supplementRepository: SupplementRepository
) : ViewModel() {

    // Calcoliamo i preferiti filtrando la lista completa
    val favorites: StateFlow<List<Supplement>> = supplementRepository.getAllSupplements()
        .map { entities -> 
            entities
                .map { it.toModel() }
                .filter { it.isFavorite } 
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val allSupplements: StateFlow<List<Supplement>> = supplementRepository.getAllSupplements()
        .map { entities -> entities.map { it.toModel() }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun toggleFavorite(supplement: Supplement) {
        viewModelScope.launch {
            // Invertiamo lo stato corrente
            supplementRepository.updateFavorite(supplement.id, !supplement.isFavorite)
        }
    }

    fun isFavorite(supplement: Supplement): Boolean {
        // Questa funzione ora è quasi ridondante perché l'UI dovrebbe leggere supplement.isFavorite
        return supplement.isFavorite
    }
    
    fun getSupplement(id: Int): Flow<Supplement?> {
        // Triggera aggiornamento prodotti real-time
        viewModelScope.launch {
            supplementRepository.refreshProducts(id)
        }
        return supplementRepository.getSupplementById(id).map { it?.toModel() }
    }
    
    fun getSuggestions(sport: String): Flow<List<Supplement>> {
        return allSupplements.map { list ->
            list.filter { it.sports.contains(sport) }
        }
    }
}