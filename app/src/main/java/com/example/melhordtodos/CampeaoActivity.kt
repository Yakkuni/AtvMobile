package com.example.melhordtodos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.melhordtodos.ui.theme.MelhorDtodosTheme
import kotlin.random.Random

class CampeaoActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val nomeUsuario = intent.getStringExtra("USER_NAME") ?: "Usuário"

        setContent {
            MelhorDtodosTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    SorteadorDeCampeao(nomeUsuario = nomeUsuario)
                }
            }
        }
    }
}

@Composable
fun SorteadorDeCampeao(
    nomeUsuario: String,
    modifier: Modifier = Modifier
) {
    val personagensComImagens = mapOf(
        "Alessandro" to R.drawable.alessandrosarrada,
        "Madu" to R.drawable.madu,
        "Husky" to R.drawable.husk,
        "Guilherme" to R.drawable.gui1,
        "Guilherme2" to R.drawable.gui2,
        "Pablo" to R.drawable.eu,
    )

    val listaParticipantes = personagensComImagens.keys.toList()
    var participanteSorteado by remember { mutableStateOf<String?>(null) }

    val primaryGreen = Color(0xFF388E3C)
    val titleColor = Color(0xFF1B5E20)
    val textOnPrimary = Color.White

    // --- Saudação Aleatória ---

    val saudacaoSorteada = remember {
        val listaSaudacoes = listOf(
            "E aí, $nomeUsuario!",
            "Olá nobre consorte, $nomeUsuario!",
            "Saudações, nobre $nomeUsuario!",
            "Que vossos dias sejam prósperos, $nomeUsuario!",
            "Bem-vindo ao reino, $nomeUsuario!",
            "Vossa presença é uma honra, $nomeUsuario!",
            "Honrado $nomeUsuario, que a sorte esteja contigo!"
        )
        listaSaudacoes.random() // Sorteia uma da lista
    }
    // --- Fim da Modificação ---


    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 32.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(36.dp))

        // --- Saudação ---
        Text(
            text = saudacaoSorteada, // <-- Usamos a saudação sorteada aqui
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp,
            fontFamily = FontFamily.Serif,
            color = titleColor,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        // --- Texto de Contexto ---
        Text(
            text = "Guilherme se aposentou para usurpar o trono de Jarbas",
            fontWeight = FontWeight.SemiBold,
            fontSize = 18.sp,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleMedium,
            lineHeight = 22.sp,
            color = Color.DarkGray,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Text(
            text = "Clique no botão para descobrir quem é o novo Campeão de Todos.",
            fontSize = 18.sp,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Medium,
            color = Color.Black,
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .padding(bottom = 16.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- Botão Simples ---
        ElevatedButton(
            onClick = {
                val indiceSorteado = Random.nextInt(listaParticipantes.size)
                participanteSorteado = listaParticipantes[indiceSorteado]
            },
            modifier = Modifier
                .padding(bottom = 16.dp)
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.elevatedButtonColors(
                containerColor = primaryGreen,
                contentColor = textOnPrimary
            )
        ) {
            Text(
                text = "E o novo G.U.I.L.H.E.R.M.E é?",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- Seção de Resultado ---
        participanteSorteado?.let { campeaoAtual ->
            val resImagem = personagensComImagens[campeaoAtual]

            val textoExibido = when (campeaoAtual) {
                "Pablo" -> "O que ele tá medindo? $campeaoAtual."
                "Madu" -> "Kilapa de tênis, $campeaoAtual."
                "Husky" -> "Um Husky... só isso mesmo, tem mais nada não, $campeaoAtual."
                "Alessandro" -> "Ele está prestes a sarrar, $campeaoAtual."
                "Guilherme" -> "Ele retorna! O trono foi usurpado, mas acho que ele não sabe usar... $campeaoAtual."
                "Guilherme2" -> "Ele voltou, o trono não foi usurpado, mas ele está se preparando $campeaoAtual."
                else -> "Melhor de Todos: $campeaoAtual."
            }

            if (resImagem != null) {
                // --- Imagem Limpa ---
                Image(
                    painter = painterResource(id = resImagem),
                    contentDescription = "Foto de $campeaoAtual",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 340.dp)
                        .padding(top = 20.dp, bottom = 12.dp)
                        .clip(RoundedCornerShape(16.dp))
                )
            }

            // --- Texto do Resultado ---
            Text(
                text = textoExibido,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = primaryGreen,
                lineHeight = 28.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SorteadorDeCampeaoPreview() {
    MelhorDtodosTheme {
        SorteadorDeCampeao(nomeUsuario = "Usuário Teste")
    }
}