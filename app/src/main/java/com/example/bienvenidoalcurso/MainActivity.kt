package com.example.bienvenidoalcurso

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*
import com.example.bienvenidoalcurso.ui.theme.BienvenidoAlCursoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GreetingCard()

        }
    }
}

@Composable
fun GreetingCard(){
    Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
        Text(
            text = "Welcome to the Course!",
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Red,
            fontFamily = FontFamily.Cursive

        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "Hello, Ronaldo Meza!",
            fontSize = 20.sp,
            color = Color.LightGray,
            letterSpacing = 4.sp,
            fontWeight = FontWeight.ExtraBold
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row (
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ){
            Button(
                onClick = { /* Simulación de acción*/ },
                colors = ButtonDefaults.buttonColors( // Colores del botón
                    containerColor = Color.Red, // Color de fondo del botón
                    contentColor = Color.White // Color del texto del botón
                ),
                shape = MaterialTheme.shapes.small, // Forma o Bordes de las esquinas del botón
                border = BorderStroke(2.dp, Color.Black), // Borde del botón
                elevation = ButtonDefaults.buttonElevation( // Sombra del botón
                    defaultElevation = 15.dp, // Sombra por defecto
                    pressedElevation = 20.dp, // Sombra al presionar
                    disabledElevation = 5.dp // Sombra desactivada
                ),) {
                Text("Accept")
            }
            Button(onClick = { /* Simulación de acción*/ },
                colors = ButtonDefaults.buttonColors( // Colores del botón
                    containerColor = Color.Red, // Color de fondo del botón
                    contentColor = Color.White // Color del texto del botón
                ),
                shape = MaterialTheme.shapes.small, // Forma o Bordes de las esquinas del botón
                border = BorderStroke(2.dp, Color.Black), // Borde del botón
                elevation = ButtonDefaults.buttonElevation( // Sombra del botón
                    defaultElevation = 15.dp, // Sombra por defecto
                    pressedElevation = 20.dp, // Sombra al presionar
                    disabledElevation = 5.dp // Sombra desactivada
                ),
                ) {
                Text("Decline")
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        TextField(
            value = "",
            onValueChange = {},
            label = { Text("Enter your name")},

        )
        Spacer(modifier = Modifier.height(12.dp))

        Spacer(modifier = Modifier.height(12.dp))
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_foreground),
            contentDescription = "Course Image",
            modifier = Modifier.size(150.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GreetingCard()
}




