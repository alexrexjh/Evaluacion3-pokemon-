package com.example.pokedexmaterial3.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

data class PokemonListResponse(val results: List<NamedResource>)
data class TypeListResponse(val results: List<NamedResource>)
data class NamedResource(val name: String, val url: String)

data class PokemonDetailResponse(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val types: List<PokemonTypeSlot>
)

data class PokemonTypeSlot(val slot: Int, val type: NamedResource)

interface PokeApiService {
    @GET("pokemon?limit=151")
    suspend fun getPokemonList(): PokemonListResponse

    @GET("pokemon/{name}")
    suspend fun getPokemonDetail(@Path("name") name: String): PokemonDetailResponse

    @GET("type")
    suspend fun getPokemonTypes(): TypeListResponse

    companion object {
        fun create(): PokeApiService = Retrofit.Builder()
            .baseUrl("https://pokeapi.co/api/v2/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PokeApiService::class.java)
    }
}