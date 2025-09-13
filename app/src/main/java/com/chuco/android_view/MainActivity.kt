package com.chuco.android_view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { BusinessCardScreen() }
    }
}

private val Mint = Color(0xFFDDEEDB)      // fondo
private val DeepGreen = Color(0xFF0A6B3E) // detalles

@Composable
fun BusinessCardScreen() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Mint
    ) {
        Box(Modifier.fillMaxSize()) {
            // Centro: logo + nombre + título
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(horizontal = 24.dp)
            ) {
                LogoBlock()
                Spacer(Modifier.height(24.dp))
                Text(
                    text = "Rafael Chuco",
                    fontSize = 54.sp,
                    lineHeight = 56.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Android Developer Extraordinaire",
                    fontSize = 20.sp,
                    color = DeepGreen,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(20.dp),
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(24.dp)
            ) {
                ContactRow(
                    icon = Icons.Default.Phone,
                    content = "987654321"
                )
                ContactRow(
                    icon = Icons.Default.Share,
                    content = "@AndroidDev"
                )
                ContactRow(
                    icon = Icons.Default.Email,
                    content = "rafael.chuco@android.com"
                )
            }
        }
    }
}

@Composable
private fun LogoBlock() {
    // Recuadro oscuro con el logo dentro (similar al mock)
    Box(
        modifier = Modifier
            .size(210.dp)
            .background(color = Color(0xFF0E2E3A), shape = MaterialTheme.shapes.medium),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_android_logo),
            contentDescription = "Android Logo",
            modifier = Modifier.size(140.dp)
        )


    }
}

@Composable
private fun ContactRow(
    icon: ImageVector,
    content: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = DeepGreen,
            modifier = Modifier
                .size(28.dp)
                .padding(end = 16.dp)
        )
        Text(
            text = content,
            fontSize = 18.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun PreviewBusinessCard() {
    BusinessCardScreen()
}
