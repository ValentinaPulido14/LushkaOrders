package com.example.lushkaorders.ui.pantallas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.lushkaorders.ui.navegacion.Rutas
import com.example.lushkaorders.ui.theme.LushkaBackground
import com.example.lushkaorders.ui.theme.LushkaPink
import com.example.lushkaorders.ui.theme.LushkaWine
import androidx.compose.material.icons.Icons
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
@Composable
fun SeleccionRolPantalla(
    navController: NavController
) {

    var mostrarLogin by remember {
        mutableStateOf(false)
    }

    var password by remember {
        mutableStateOf("")
    }

    var error by remember {
        mutableStateOf(false)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(LushkaBackground)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            elevation = CardDefaults.cardElevation(6.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {

            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Lushka Orders",
                    style = MaterialTheme.typography.headlineSmall,
                    color = LushkaPink
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "¿Cómo quieres entrar?",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.height(28.dp))

                // CLIENTE
                Button(
                    onClick = {
                        navController.navigate(Rutas.CATALOGO)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = LushkaPink
                    )
                ) {

                    Text(
                        text = "Entrar como cliente 🛍️",
                        style = MaterialTheme.typography.titleMedium
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // ADMIN
                OutlinedButton(
                    onClick = {
                        mostrarLogin = true
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(18.dp),
                    border = ButtonDefaults.outlinedButtonBorder.copy(
                        brush = androidx.compose.ui.graphics.SolidColor(
                            LushkaWine
                        )
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = LushkaWine
                    )
                ) {

                    Text(
                        text = "Administrador 🔐",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }

    // LOGIN ADMIN
    if (mostrarLogin) {

        AlertDialog(
            onDismissRequest = {
                mostrarLogin = false
                password = ""
                error = false
            },

            title = {
                Text("Administrador 🔐")
            },

            text = {

                Column {

                    Text(
                        text = "Ingresa la contraseña de administrador"
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    var passwordVisible by remember {
                        mutableStateOf(false)
                    }

                    OutlinedTextField(
                        value = password,
                        onValueChange = {
                            password = it
                            error = false
                        },
                        label = {
                            Text("Contraseña")
                        },
                        singleLine = true,
                        isError = error,
                        modifier = Modifier.fillMaxWidth(),

                        visualTransformation = if (passwordVisible)
                            VisualTransformation.None
                        else
                            PasswordVisualTransformation(),

                        trailingIcon = {

                            IconButton(
                                onClick = {
                                    passwordVisible = !passwordVisible
                                }
                            ) {

                                Icon(
                                    imageVector =
                                        if (passwordVisible)
                                            Icons.Default.Visibility
                                        else
                                            Icons.Default.VisibilityOff,

                                    contentDescription =
                                        if (passwordVisible)
                                            "Ocultar contraseña"
                                        else
                                            "Mostrar contraseña"
                                )
                            }
                        }
                    )

                    if (error) {

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Contraseña incorrecta ❌",
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            },

            confirmButton = {

                Button(
                    onClick = {

                        if (password == "admin123") {

                            mostrarLogin = false
                            password = ""

                            navController.navigate(Rutas.ADMIN)

                        } else {
                            error = true
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = LushkaPink
                    )
                ) {
                    Text("Ingresar")
                }
            },

            dismissButton = {

                OutlinedButton(
                    onClick = {
                        mostrarLogin = false
                        password = ""
                        error = false
                    }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }
}