package com.example.melhordtodos

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SportsScore // <-- Ícone de "Sports Score"
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.melhordtodos.ui.theme.MelhorDtodosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MelhorDtodosTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    LoginScreen()
                }
            }
        }
    }
}

@Composable
fun LoginScreen() {
    var nome by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val context = LocalContext.current

    val primaryGreen = Color(0xFF388E3C)
    val secondaryGreen = Color(0xFF66BB6A)
    val titleColor = Color(0xFF1B5E20)
    val textOnPrimary = Color.White

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Icon(
            imageVector = Icons.Default.SportsScore,
            contentDescription = "Ícone de espada",
            tint = primaryGreen,
            modifier = Modifier
                .size(72.dp)
                .padding(bottom = 8.dp)
        )

        Text(
            text = "Bem-vindo ao Seletor do futuro G.U.I.L.H.E.R.M.E",
            fontSize = 28.sp,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Serif,
            lineHeight = 36.sp,
            color = titleColor,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        TextField(
            value = nome,
            onValueChange = { nome = it },
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(),
            label = { Text("Usuário", fontSize = 18.sp) },
            leadingIcon = { Icon(imageVector = Icons.Default.Person, contentDescription = "Usuário") },
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = primaryGreen,
                unfocusedIndicatorColor = secondaryGreen,
                focusedLeadingIconColor = primaryGreen,
                focusedLabelColor = primaryGreen,
                cursorColor = primaryGreen
            )
        )

        TextField(
            value = password,
            onValueChange = { password = it },
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(),
            label = { Text("Senha", fontSize = 18.sp) },
            visualTransformation = PasswordVisualTransformation(),
            leadingIcon = { Icon(imageVector = Icons.Default.Lock, contentDescription = "Senha") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = primaryGreen,
                unfocusedIndicatorColor = secondaryGreen,
                focusedLeadingIconColor = primaryGreen,
                focusedLabelColor = primaryGreen,
                cursorColor = primaryGreen
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        ElevatedButton(
            onClick = {
                if (nome.isNotBlank() && password.isNotBlank()) {
                    val intent = Intent(context, CampeaoActivity::class.java)
                    intent.putExtra("USER_NAME", nome)
                    context.startActivity(intent)
                } else {
                    Toast.makeText(context, "Preencha todos os campos!", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(),
            colors = ButtonDefaults.elevatedButtonColors(
                containerColor = primaryGreen,
                contentColor = textOnPrimary
            )
        ) {
            Text("Entrar", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }

        OutlinedButton(
            onClick = {
                Toast.makeText(
                    context,
                    "Função de criar conta ainda não implementada",
                    Toast.LENGTH_SHORT
                ).show()
            },
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth(),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = primaryGreen
            ),
            border = BorderStroke(1.dp, primaryGreen)
        ) {
            Text("Criar conta", fontSize = 18.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    MelhorDtodosTheme {
        LoginScreen()
    }
}