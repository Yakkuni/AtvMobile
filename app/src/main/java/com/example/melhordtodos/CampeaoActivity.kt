package com.example.melhordtodos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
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
        "Guilherme 2" to R.drawable.gui1,
        "Pablo" to R.drawable.eu,
    )

    val listaParticipantes = personagensComImagens.keys.toList()
    var participanteSorteado by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(36.dp))

        Text(
            text = "E aí, $nomeUsuario!",
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Text(
            text = "Guilherme se aposentou para usurpar o trono de Jarbas",
            fontWeight = FontWeight.SemiBold,
            fontSize = 18.sp,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleMedium,
            lineHeight = 22.sp,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Text(
            text = "Clique no botão para descobrir quem é o novo Campeão de Todos.",
            fontSize = 18.sp,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Medium,
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .padding(bottom = 16.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = {
            val indiceSorteado = Random.nextInt(listaParticipantes.size)
            participanteSorteado = listaParticipantes[indiceSorteado]
        }) {
            Text(
                text = "E o novo G.U.I.L.H.E.R.M.E é?",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        participanteSorteado?.let { campeaoAtual ->
            val resImagem = personagensComImagens[campeaoAtual]

            val textoExibido = when (campeaoAtual) {
                "Pablo" -> "O que ele tá medindo? $campeaoAtual."
                "Madu" -> "Kilapa de tênis, $campeaoAtual."
                "Husky" -> "Um Husky... só isso mesmo, tem mais nada não, $campeaoAtual."
                "Alessandro" -> "Ele está prestes a sarrar, $campeaoAtual."
                "Guilherme", "Guilherme 2" ->
                    "Ele retorna! O trono foi usurpado, mas acho que ele não sabe usar... $campeaoAtual."
                else -> "Melhor de Todos: $campeaoAtual."
            }

            if (resImagem != null) {
                Image(
                    painter = painterResource(id = resImagem),
                    contentDescription = "Foto de $campeaoAtual",
                    modifier = Modifier
                        .size(340.dp)
                        .padding(top = 20.dp, bottom = 12.dp)
                )
            }

            Text(
                text = textoExibido,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = Color(0xFF1E88E5),
                modifier = Modifier.fillMaxWidth()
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
