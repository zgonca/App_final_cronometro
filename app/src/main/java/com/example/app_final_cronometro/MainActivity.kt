package com.example.app_final_cronometro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { TemporizadorScreen() }
    }
}
//ecra temporizador
@Composable
fun TemporizadorScreen() {
    var tempoRestante by remember { mutableLongStateOf(0L) }
    var estadoTexto by remember { mutableStateOf("CONFIGURAR") }

    var roundMinInput by remember { mutableStateOf("3") }
    var roundSegInput by remember { mutableStateOf("00") }
    var pausaSegInput by remember { mutableStateOf("30") }

    fun formatarTempo(ms: Long): String {
        val totalSegundos = ms / 1000
        val min = totalSegundos / 60
        val seg = totalSegundos % 60
        return String.format(Locale.getDefault(), "%02d:%02d", min, seg)
    }
    Column(
        modifier = Modifier.fillMaxSize().background(Color.Black).padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "CONFIGURAR",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White)
        Text(text = "03:00",
            fontSize = 100.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(bottom = 30.dp))

        //adInputs
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier.padding(bottom = 40.dp)
        ) {
            InputBox(
                "Round (Min:Seg)",
                value1 = "3",
                onValue1Change = { },
                value2 = "00",
                onValue2Change = { },
                isDouble = true)
            InputBox(
                "Pausa (Seg)",
                value1 = "30",
                onValue1Change = { },
                isDouble = false)
        }
        Row {
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Green),
                modifier = Modifier.padding(5.dp)
            ) {
                Text("INICIAR", color = Color.Black, fontWeight = FontWeight.Bold)
            }
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Yellow),
                modifier = Modifier.padding(5.dp)
            ) {
                Text("PAUSAR", color = Color.Black, fontWeight = FontWeight.Bold)
            }
            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Gray),
                modifier = Modifier.padding(5.dp)
            ) {
                Text("RESET", color = Color.Black, fontWeight = FontWeight.Bold)
            }
        }
    }
}
//fun reutilizável InputBox
@Composable
fun InputBox(label: String, value1: String, onValue1Change: (String) -> Unit, value2: String = "", onValue2Change: (String) -> Unit = {}, isDouble: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text( //titulo seccao
            label,
            color = Color.LightGray,
            fontSize = 12.sp
        )//caixa
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextField(//primeira caixa
                value = value1,
                onValueChange = onValue1Change,
                modifier = Modifier.width(60.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = TextFieldDefaults.colors(unfocusedContainerColor = Color.Transparent, focusedTextColor = Color.White, unfocusedTextColor = Color.White)
            )
            if (isDouble) {//verifica se precisa caixa dupla
                Text(
                    ":",
                    color = Color.White)
                TextField( //segunda caixa
                    value = value2,
                    onValueChange = onValue2Change,
                    modifier = Modifier.width(60.dp),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    colors = TextFieldDefaults.colors(unfocusedContainerColor = Color.Transparent, focusedTextColor = Color.White, unfocusedTextColor = Color.White)
                )
            }
        }
    }
}