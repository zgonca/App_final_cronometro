package com.example.app_rel_treino

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { TemporizadorScreen() } // A app arranca logo no ecrã do temporizador por agora
    }
}

@Composable
fun TemporizadorScreen() {
    Column(
        modifier = Modifier.fillMaxSize().background(Color.Black).padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "CONFIGURAR", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color.White)
        Text(text = "03:00", fontSize = 100.sp, fontWeight = FontWeight.Bold, color = Color.White, modifier = Modifier.padding(bottom = 30.dp))
    }
}