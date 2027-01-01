package com.megabrain.app

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private data class Message(val text: String, val fromUser: Boolean)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MegaBrainApp() }
    }
}

@Composable
private fun MegaBrainApp() {
    val context = LocalContext.current
    val messages = remember {
        mutableStateListOf(
            Message("Olá! Eu sou o MEGA BRAIN. Posso ajudar a organizar ideias, planejar projetos, estudar e criar soluções.\\n\\nEsta versão inicial funciona em modo local de demonstração.", false)
        )
    }
    var input by remember { mutableStateOf("") }
    var mode by remember { mutableStateOf("Geral") }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Color(0xFF8B7CFF),
        background = Color(0xFF0B1020),
        surface = Color(0xFF151C30)
    )) {
        Surface(Modifier.fillMaxSize(), color = Color(0xFF0B1020)) {
            Column(Modifier.fillMaxSize().padding(16.dp)) {
                Text("MEGA BRAIN", style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.ExtraBold, color = Color(0xFFE8E9FF))
                Text("Seu centro de inteligência e criação", color = Color(0xFF9AA5C2))
                Spacer(Modifier.height(10.dp))
                Button(onClick = { context.startActivity(Intent(context, GameActivity::class.java)) },
                    modifier = Modifier.fillMaxWidth()) {
                    Text("🎮  JOGAR — A GRANDE AVENTURA DA FAMÍLIA")
                }
                Spacer(Modifier.height(14.dp))
                Text("MODO DE TRABALHO", color = Color(0xFF9AA5C2), style = MaterialTheme.typography.labelSmall)
                var expanded by remember { mutableStateOf(false) }
                Box {
                    OutlinedButton(onClick = { expanded = true }) { Text(mode + "  ▾") }
                    DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                        listOf("Geral", "Programação", "Negócios", "Estudos", "Criatividade", "Estratégia").forEach {
                            DropdownMenuItem(text = { Text(it) }, onClick = { mode = it; expanded = false })
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
                LazyColumn(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(messages) { message ->
                        Row(Modifier.fillMaxWidth(), horizontalArrangement =
                            if (message.fromUser) Arrangement.End else Arrangement.Start) {
                            Surface(
                                color = if (message.fromUser) Color(0xFF39316E) else Color(0xFF18233A),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier.fillMaxWidth(0.88f)
                            ) {
                                Text(message.text, Modifier.padding(14.dp), color = Color(0xFFF2F3FF))
                            }
                        }
                    }
                }
                Spacer(Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    OutlinedTextField(
                        value = input, onValueChange = { input = it },
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("Escreva sua ideia ou tarefa...") },
                        maxLines = 4
                    )
                    Spacer(Modifier.width(8.dp))
                    Button(onClick = {
                        val prompt = input.trim()
                        if (prompt.isNotEmpty()) {
                            messages.add(Message(prompt, true))
                            messages.add(Message(
                                "Recebi sua solicitação no modo $mode.\\n\\nEsta compilação é a base inicial do MEGA BRAIN e ainda não está conectada a um serviço de IA. Para gerar respostas inteligentes reais, será necessário configurar um backend seguro e uma chave de API no servidor.",
                                false
                            ))
                            input = ""
                        }
                    }) { Text("Enviar") }
                }
                Spacer(Modifier.height(4.dp))
                Text("Versão 1.1 • Jogo offline incluído", color = Color(0xFF78839F), style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}
