package com.example.lushkaorders.ui.pantallas

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.delay
import com.example.lushkaorders.R
import com.example.lushkaorders.ui.navegacion.Rutas
import com.example.lushkaorders.ui.theme.LushkaPink
import androidx.compose.ui.graphics.Color
import com.example.lushkaorders.ui.theme.LushkaPinkLight

@Composable
fun SplashPantalla(
    navController: NavController
) {

    LaunchedEffect(Unit) {

        delay(2200)

        navController.navigate(Rutas.INICIO) {
            popUpTo("splash") {
                inclusive = true
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(LushkaPinkLight),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(
                    id = R.drawable.logo_lushka
                ),
                contentDescription = "Logo Lushka",
                modifier = Modifier.size(180.dp)
            )
        }
    }
}