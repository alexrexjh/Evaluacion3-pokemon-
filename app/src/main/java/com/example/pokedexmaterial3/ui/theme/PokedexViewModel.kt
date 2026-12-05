package com.example.pokedexmaterial3.ui.theme
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokedexmaterial3.data.PokemonEntity
import com.example.pokedexmaterial3.data.PokemonRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PokedexViewModel(private val repo: PokemonRepository) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedType = MutableStateFlow("todos")
    val selectedType: StateFlow<String> = _selectedType.asStateFlow()

    private val _typesList = MutableStateFlow<List<String>>(listOf("todos"))
    val typesList: StateFlow<List<String>> = _typesList.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    // Mejora 2 y 3: Filtrado reactivo en tiempo real directamente sobre la caché de Room
    val filteredPokemon: StateFlow<List<PokemonEntity>> = combine(
        repo.getCachedPokemon(),
        _searchQuery,
        _selectedType
    ) { list, query, type ->
        list.filter { pokemon ->
            val cleanQuery = query.trim()
            val matchesText = cleanQuery.isEmpty() ||
                    pokemon.name.contains(cleanQuery, ignoreCase = true) ||
                    pokemon.id.toString() == cleanQuery
            val matchesType = type == "todos" ||
                    pokemon.typesCsv.split(",").contains(type)
            matchesText && matchesType
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch {
            _typesList.value = repo.fetchTypes()
            refreshData(forceRefresh = false)
        }
    }

    fun onSearchQueryChange(newQuery: String) {
        _searchQuery.value = newQuery
    }

    fun onTypeSelected(newType: String) {
        _selectedType.value = newType
    }

    fun refreshData(forceRefresh: Boolean = true) {
        viewModelScope.launch {
            _isRefreshing.value = true
            _errorMessage.value = null
            try {
                repo.syncIfNeeded(forceRefresh)
            } catch (e: Exception) {
                _errorMessage.value = "Sin conexión o error de servidor. Mostrando datos en caché."
            } finally {
                _isRefreshing.value = false
            }
        }
    }
}