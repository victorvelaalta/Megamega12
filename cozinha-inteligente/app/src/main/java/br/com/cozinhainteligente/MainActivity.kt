package br.com.cozinhainteligente

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Recipe(val name: String, val time: String, val ingredients: String, val steps: String, val missing: String = "")

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { KitchenApp() }
    }
}

private val recipes = listOf(
    Recipe("Omelete reforçada", "10 min", "ovos, sal, óleo; opcional: tomate, cebola e queijo", "1. Bata os ovos com sal. 2. Misture os vegetais picados. 3. Aqueça uma frigideira untada, despeje e cozinhe dos dois lados."),
    Recipe("Arroz de frigideira", "15 min", "arroz cozido, óleo, alho; opcional: ovo, legumes ou frango", "1. Refogue alho no óleo. 2. Junte o arroz e os ingredientes que tiver. 3. Mexa até aquecer por completo."),
    Recipe("Batata dourada", "25 min", "batata, óleo, sal", "1. Corte a batata em cubos pequenos. 2. Cozinhe até ficar macia. 3. Escorra e doure na frigideira com óleo e sal."),
    Recipe("Macarrão alho e óleo", "15 min", "macarrão, alho, óleo e sal", "1. Cozinhe o macarrão em água com sal. 2. Doure o alho no óleo. 3. Misture o macarrão escorrido e sirva."),
    Recipe("Panqueca simples", "20 min", "ovo, farinha, leite ou água, sal", "1. Misture 1 ovo, 1/2 xícara de farinha, 1/2 xícara de líquido e uma pitada de sal. 2. Despeje porções em frigideira untada. 3. Doure dos dois lados.", "farinha ou ovo, conforme o que você tiver")
)

@Composable
fun KitchenApp() {
    var input by remember { mutableStateOf("") }
    var results by remember { mutableStateOf(listOf<Recipe>()) }
    var selected by remember { mutableStateOf<Recipe?>(null) }
    var servings by remember { mutableStateOf("2 pessoas") }
    val bg = Color(0xFFFFF8EF)
    MaterialTheme(colorScheme = lightColorScheme(primary = Color(0xFF527A48), background = bg)) {
        Surface(Modifier.fillMaxSize(), color = bg) {
            Column(Modifier.fillMaxSize().padding(20.dp)) {
                Text("🥕 Cozinha Inteligente", fontSize = 27.sp, color = Color(0xFF315A32))
                Text("O que tem na sua cozinha hoje?", color = Color.DarkGray)
                Spacer(Modifier.height(18.dp))
                OutlinedTextField(value = input, onValueChange = { input = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Ex.: arroz, ovo, tomate, batata") }, minLines = 3)
                Spacer(Modifier.height(10.dp))
                Text("Porções")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("1 pessoa", "2 pessoas", "4 pessoas").forEach { option ->
                        FilterChip(selected = servings == option, onClick = { servings = option }, label = { Text(option) })
                    }
                }
                Button(onClick = {
                    val words = input.lowercase().split(Regex("[,;\\n]+")).map { it.trim() }.filter { it.isNotBlank() }
                    results = if (words.isEmpty()) emptyList() else recipes.mapNotNull { recipe ->
                        val searchable = recipe.ingredients.lowercase()
                        val hits = words.count { searchable.contains(it) }
                        if (hits > 0) recipe.copy(missing = if (hits >= 2 || words.size == 1) "" else "Confira se tem os outros itens básicos.") else null
                    }.sortedBy { if (it.missing.isBlank()) 0 else 1 }
                    selected = null
                }, modifier = Modifier.fillMaxWidth()) { Text("Encontrar receitas") }
                Spacer(Modifier.height(14.dp))
                if (selected != null) {
                    TextButton(onClick = { selected = null }) { Text("← Voltar às receitas") }
                    Text(selected!!.name, fontSize = 23.sp, color = Color(0xFF315A32))
                    Text("Tempo: ${selected!!.time} • ${servings}")
                    Spacer(Modifier.height(8.dp))
                    Text("Ingredientes", style = MaterialTheme.typography.titleMedium)
                    Text(selected!!.ingredients)
                    Spacer(Modifier.height(8.dp))
                    Text("Modo de preparo", style = MaterialTheme.typography.titleMedium)
                    Text(selected!!.steps)
                    if (selected!!.missing.isNotBlank()) Text(selected!!.missing, color = Color(0xFF9A5B18))
                } else if (results.isNotEmpty()) {
                    Text("Receitas encontradas", style = MaterialTheme.typography.titleLarge)
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(results) { recipe ->
                            Card(onClick = { selected = recipe }, modifier = Modifier.fillMaxWidth()) {
                                Column(Modifier.padding(16.dp)) {
                                    Text(recipe.name, style = MaterialTheme.typography.titleMedium)
                                    Text("⏱ ${recipe.time}")
                                    Text(recipe.ingredients, maxLines = 2)
                                    Text("Ver preparo →", color = Color(0xFF527A48))
                                }
                            }
                        }
                    }
                } else {
                    Text("Digite os ingredientes separados por vírgula. O app vai sugerir ideias com base no que você informou.", color = Color.Gray)
                }
            }
        }
    }
}
