package com.example.app_final_cronometro

import android.os.Bundle
import android.os.CountDownTimer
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
    var tempoRestante by remember {
        mutableLongStateOf(0L)
    }
    var estadoTexto by remember {
        mutableStateOf("CONFIGURAR")
    }
    var estaARodar by remember {
        mutableStateOf(false)
    }
    var roundDeLuta by remember {
        mutableStateOf(true)
    }

    var roundMinInput by remember {
        mutableStateOf("3")
    }
    var roundSegInput by remember {
        mutableStateOf("00") }
    var pausaSegInput by remember { mutableStateOf("30")
    }
    var timer: CountDownTimer? by remember {
        mutableStateOf(null)
    }

    // cores
    val corVerde = Color.Green
    val corVermelha = Color.Red
    val corFundo = when {
        !estaARodar && estadoTexto == "PAUSADO" -> Color.Black
        !estaARodar && estadoTexto == "CONFIGURAR" -> Color.Black
        roundDeLuta -> corVerde
        else -> corVermelha
    }

    fun formatarTempo(ms: Long): String {
        val totalSegundos = (ms+999) / 1000 // quando metia 5 segundos começava apartir do 4 meti +999 para arredondar para cima ja n acontece este erro
        val min = totalSegundos / 60
        val seg = totalSegundos % 60
        return String.format(Locale.getDefault(), "%02d:%02d", min, seg)
    }

    // faz relogio andar e trocar de rounds
    fun iniciarTimer(tempoInicial: Long) {
        if (timer != null) {
            timer!!.cancel()
        }
        estaARodar = true

        timer = object : CountDownTimer(tempoInicial, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                tempoRestante = millisUntilFinished
            }

            override fun onFinish() {
                estaARodar = false
                val proximaLuta = !roundDeLuta
                roundDeLuta = proximaLuta

                val novoTempo = if (proximaLuta) {
                    val m = roundMinInput.toLongOrNull() ?: 0
                    val s = roundSegInput.toLongOrNull() ?: 0
                    estadoTexto = "FIGHT"
                    (m * 60 + s) * 1000
                } else {
                    val s = pausaSegInput.toLongOrNull() ?: 0
                    estadoTexto = "REST"
                    s * 1000
                }
                tempoRestante = novoTempo
                iniciarTimer(novoTempo)
            }
        }.start()
    }

    Column(
        modifier = Modifier.fillMaxSize().background(corFundo).padding(20.dp), // AGORA USA A corFundo
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = estadoTexto,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White)
        Text(
            text = formatarTempo(tempoRestante),
            fontSize = 100.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.padding(bottom = 30.dp))

        //ad inputs
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier.padding(bottom = 40.dp)
        ) {
            InputBox(
                "Round (Min:Seg)",
                value1 = roundMinInput,
                onValue1Change = { roundMinInput = it },
                value2 = roundSegInput,
                onValue2Change = { roundSegInput = it },
                isDouble = true)
            InputBox(
                "Pausa (Seg)",
                value1 = pausaSegInput,
                onValue1Change = { pausaSegInput = it },
                isDouble = false)
        }
        Row {
            Button(
                onClick = {//botao iniciar funcionamento
                    if (!estaARodar) {
                        if (tempoRestante <= 0L) {
                            val m = roundMinInput.toLongOrNull() ?: 0
                            val s = roundSegInput.toLongOrNull() ?: 0
                            tempoRestante = (m * 60 + s) * 1000
                            roundDeLuta = true
                            estadoTexto = "FIGHT"
                        }
                        iniciarTimer(tempoRestante)
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Green),
                modifier = Modifier.padding(5.dp)
            ) {
                Text("INICIAR", color = Color.Black, fontWeight = FontWeight.Bold)
            }
            Button(
                onClick = {//boyao pause funcionamento
                    timer?.cancel()
                    estaARodar = false
                    estadoTexto = "PAUSADO"
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Yellow),
                modifier = Modifier.padding(5.dp)
            ) {
                Text("PAUSAR", color = Color.Black, fontWeight = FontWeight.Bold)
            }
            Button(
                onClick = {//botao reset funcionamento
                    timer?.cancel()
                    tempoRestante = 0L
                    estaARodar = false
                    estadoTexto = "CONFIGURAR"
                },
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