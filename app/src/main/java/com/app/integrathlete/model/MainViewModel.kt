package com.app.integrathlete.model

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.app.integrathlete.loader.JsonHelper
import com.app.integrathlete.repository.SupplementRepository
import com.app.integrathlete.service.toModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

// Definiamo gli stati possibili della nostra UI
sealed interface MainUiState {
    object Loading : MainUiState
    data class Success(
        val supplements: List<Supplement>,
        val sports: List<String>
    ) : MainUiState

    data class Error(val message: String) : MainUiState
}

@HiltViewModel
class MainViewModel @Inject constructor(
    application: Application,
    private val supplementRepository: SupplementRepository
) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow<MainUiState>(MainUiState.Loading)
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            try {
                // Carichiamo la lista degli sport (statica per ora) da JSON
                val sports = withContext(Dispatchers.IO) {
                    JsonHelper.loadSports(getApplication())
                }

                // Avviamo la sincronizzazione in background (non bloccante)
                launch {
                    try {
                        supplementRepository.refreshSupplements()
                    } catch (e: Exception) {
                        // Errori di rete non devono bloccare la UI locale
                        e.printStackTrace()
                    }
                }

                // Osserviamo il database per gli integratori
                supplementRepository.getAllSupplements()
                    .collect { entities ->
                        val supplements = entities.map { it.toModel() }
                        _uiState.value = MainUiState.Success(supplements, sports)
                    }

            } catch (e: Exception) {
                _uiState.value = MainUiState.Error("Errore nel caricamento dati: ${e.message}")
            }
        }
    }
}