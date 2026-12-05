package com.example.pokedexmaterial3.data

import com.example.pokedexmaterial3.network.PokeApiService
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow

class PokemonRepository(
    private val api: PokeApiService,
    private val dao: PokemonDao
) {
    fun getCachedPokemon(): Flow<List<PokemonEntity>> = dao.observeAll()

    // Mejora 2: Llenado dinámico de tipos desde PokeAPI
    suspend fun fetchTypes(): List<String> = try {
        val apiTypes = api.getPokemonTypes().results
            .map { it.name }
            .filter { it !in listOf("unknown", "shadow", "stellar") }
        listOf("todos") + apiTypes
    } catch (e: Exception) {
        listOf("todos", "grass", "fire", "water", "electric", "bug", "normal", "poison", "ground", "fairy", "fighting", "psychic", "rock", "ghost", "ice", "dragon")
    }

    // Mejora 3: Caché Offline-First con actualización paralela rápida
    suspend fun syncIfNeeded(forceRefresh: Boolean = false) {
        if (!forceRefresh && dao.count() > 0) return

        val listResponse = api.getPokemonList()
        val entities = coroutineScope {
            listResponse.results.map { item ->
                async {
                    val detail = api.getPokemonDetail(item.name)
                    PokemonEntity(
                        id = detail.id,
                        name = detail.name,
                        typesCsv = detail.types.joinToString(",") { it.type.name },
                        heightMeters = detail.height / 10f,
                        weightKg = detail.weight / 10f,
                        imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/${detail.id}.png"
                    )
                }
            }.awaitAll()
        }
        if (forceRefresh) dao.clearAll()
        dao.insertAll(entities)
    }
}