package com.example.practica_dirigida_5

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {
    var isCompleted by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(modifier = Modifier.padding(bottom = 48.dp),
            text = "GymTrack",
            style = MaterialTheme.typography.headlineLarge,
            textAlign = TextAlign.Center)
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Rutina del Lunes:",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center)
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Pecho y Tríceps",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center)
        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = { isCompleted = !isCompleted },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isCompleted) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary
            ),
            shape = if (isCompleted) RoundedCornerShape(8.dp) else CutCornerShape(16.dp)
        ) {
            Text(text = if (isCompleted) "¡Rutina Completada" else "Marcar como Completada")
        }
        Spacer(modifier = Modifier.height(48.dp))
        Button(onClick = { navController.navigate("details") },) { Text(text = "Ver ejercicios") }
    }
}

@Composable
fun DetailsScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "📋 Tu Entrenamiento",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary)

        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "1. Press de Banca: 4x12\n" +
                    "2. Aperturas: 3x15\n" +
                    "3. Fondos: 3x10\n" +
                    "4. Flexiones: 4x15\n"+
                    "5. Abdominales: 3x20\n" +
                    "6. Sentadillas: 3x20\n" ,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onBackground)
        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth().height(48.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondary),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(
                text = "Regresar al Resumen",
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}