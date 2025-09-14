package com.example.bienvenidoalcurso

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*
import com.example.bienvenidoalcurso.ui.theme.BienvenidoAlCursoTheme


@Composable
fun ProfileCard() {
    // Colores personalizados para el diseño
    val backgroundColor = Color(0xFFE8F5E8) // Verde claro del fondo
    val darkGreen = Color(0xFF1E3A3A) // Verde oscuro para el logo
    val androidGreen = Color(0xFF4CAF50) // Verde Android
    val textPrimary = Color(0xFF1E3A3A) // Texto principal
    val textSecondary = Color(0xFF2E7D32) // Texto secundario

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // Espaciador superior
            Spacer(modifier = Modifier.weight(1.5f))

            // Contenedor del logo Android
            Card(
                modifier = Modifier.padding(bottom = 32.dp),
                colors = CardDefaults.cardColors(containerColor = darkGreen),
                shape = RoundedCornerShape(8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Icono de Android (usando el drawable por defecto)
                    Image(
                        painter = painterResource(id = R.drawable.android_logo),
                        contentDescription = "Android Logo",
                        modifier = Modifier.size(120.dp)
                    )


                }
            }

            // Nombre
            Text(
                text = "Ronaldo Meza",
                fontSize = 42.sp,
                fontWeight = FontWeight.Normal,
                fontFamily = FontFamily.SansSerif,
                color = textPrimary,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            // Título profesional
            Text(
                text = "Android Developer Extraordinaire",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif,
                color = textSecondary,
                modifier = Modifier.padding(bottom = 48.dp)
            )

            // Espaciador intermedio
            Spacer(modifier = Modifier.weight(2f))

            // Información de contacto
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Teléfono
                ContactInfoRow(
                    icon = Icons.Default.Phone,
                    text = "+51 950 512 597",
                    color = textSecondary
                )

                // Handle social
                ContactInfoRow(
                    icon = Icons.Default.Share,
                    text = "@RonaldoDev",
                    color = textSecondary
                )

                // Email
                ContactInfoRow(
                    icon = Icons.Default.Email,
                    text = "ronaldo.meza@tecsup.edu.pe",
                    color = textSecondary
                )
            }

            // Espaciador inferior
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
fun ContactInfoRow(
    icon: ImageVector,
    text: String,
    color: Color
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = color,
            modifier = Modifier
                .size(34.dp)
                .padding(end = 10.dp)
        )

        Text(
            text = text,
            color = Color.Black,
            fontSize = 16.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileCardPreview() {
    ProfileCard()
}