package com.github.FernandoNakasone.jokenpokemon

import android.*
import android.media.Image
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.content.MediaType.Companion.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.github.FernandoNakasone.jokenpokemon.ui.theme.JokenpokemonTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JokenpokemonTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    JokenpokmeonScreen(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun JokenpokmeonScreen(
    modifier: Modifier = Modifier
){
    var pokemonSelected by remember {mutableStateOf(pokemons.first()) }
    var pokemonSelectedCpu by remember {mutableStateOf(pokemons.first()) }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment =
            Alignment.CenterHorizontally,
        verticalArrangement =
            Arrangement.spacedBy(16.dp)
    ) {
        PokeHeader()
        Spacer(modifier = Modifier.weight(0.25f))
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            PokemonCard(pokemonSelected)
            PokemonCard(pokemonSelectedCpu)
        }
        Spacer(modifier = Modifier.weight(1f))
        PokemonOptionsList(
            options = pokemons,
            pokemonSelected = pokemonSelected,
            onSelected = { pokemonSelected = it },
        )


    }
}

@Composable
fun PokeHeader() {
    Image(
        painter = painterResource(R.drawable.logo_pokemon),
        contentDescription = "Imagem da logo do Pokémon",
        modifier = Modifier.size(200.dp)
    )
}

@Composable
fun PokemonCard(pokemon: Pokemon) {
    Column(horizontalAlignment =
        Alignment.CenterHorizontally) {
        Image(
            painter = painterResource(id =
                pokemon.imageRes),
            contentDescription = pokemon.name,
            modifier = Modifier.size(150.dp)
        )
        Text(
            text = pokemon.name.uppercase(),
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}
val pokemons = listOf(
    Pokemon(1,"Bulbassaur",R.drawable.bulbassaur),
    Pokemon(2,"Charmander",R.drawable.charmander),
    Pokemon(3,"Squirtle",R.drawable.squirtle)
)

data class Pokemon(
    val id: Long,
    val name: String = "",
    val imageRes: Int = R.drawable.pokeball_unselected
)

@Composable
fun PokemonOption(
    selected: Boolean,
    pokemon: Pokemon,
    onSelected: (Pokemon) -> Unit
) {
    Column(
        modifier = Modifier
            .clickable { onSelected(pokemon) }
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = if (selected)
                painterResource(id =
                    R.drawable.pokeball_selected) else painterResource(
                id = R.drawable.pokeball_unselected
            ),
            contentDescription = pokemon.name,
            modifier = Modifier.size(40.dp),
            colorFilter = if(isSystemInDarkTheme() &&
                !selected) ColorFilter.tint(Color.White) else null
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = pokemon.name, fontSize = 18.sp)
    }
}

@Composable
fun PokemonOptionsList(
    options: List<Pokemon>,
    pokemonSelected: Pokemon,
    onSelected: (Pokemon) -> Unit,
) {
    Row(horizontalArrangement =
        Arrangement.spacedBy(8.dp)) {
        options.forEach { pokemon ->
            PokemonOption(
                pokemon = pokemon,
                selected = pokemon ==
                        pokemonSelected,
                onSelected = onSelected
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    JokenpokemonTheme {
        JokenpokmeonScreen()
    }
}