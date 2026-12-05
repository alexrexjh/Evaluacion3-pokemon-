package com.example.pokedexmaterial3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import com.example.pokedexmaterial3.data.AppDatabase
import com.example.pokedexmaterial3.data.PokemonRepository
import com.example.pokedexmaterial3.network.PokeApiService
import com.example.pokedexmaterial3.ui.theme.PokedexMaterial3Theme
import com.example.pokedexmaterial3.ui.theme.PokedexScreen
import com.example.pokedexmaterial3.ui.theme.PokedexViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = AppDatabase.getInstance(applicationContext)
        val repository = PokemonRepository(
            api = PokeApiService.create(),
            dao = database.pokemonDao()
        )

        setContent {
            PokedexMaterial3Theme(dynamicColor = true) {
                val viewModel = remember { PokedexViewModel(repository) }
                PokedexScreen(viewModel = viewModel)
            }
        }
    }
}