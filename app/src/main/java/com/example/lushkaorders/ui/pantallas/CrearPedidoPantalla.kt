package com.example.lushkaorders.ui.pantallas

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.lushkaorders.viewModel.PedidoViewModel
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import com.example.lushkaorders.ui.theme.*
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.ui.Alignment
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CrearPedidoPantalla(
    viewModel: PedidoViewModel,
    navController: NavController
) {

    var nombre by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }
    var cedula by remember { mutableStateOf("") }
    var celular by remember { mutableStateOf("") }
    var metodoPago by remember { mutableStateOf("Contraentrega") }
    val total = viewModel.total()
    val envio = 7500
    val totalFinal = total + envio
    val carrito = viewModel.carrito
    var error by remember { mutableStateOf("") }
    val context = LocalContext.current
    var errorNombre by remember { mutableStateOf("") }
    var errorDireccion by remember { mutableStateOf("") }
    var errorCedula by remember { mutableStateOf("") }
    var errorCelular by remember { mutableStateOf("") }

    Scaffold(
        containerColor = LushkaBackground,
        topBar = {

            Surface(
                color = LushkaPink,
                shadowElevation = 8.dp
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            top = 18.dp,
                            bottom = 18.dp
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "Confirmar pedido",
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Completa tus datos para finalizar",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                }
            }
        }
    ) { padding ->

        AnimatedVisibility(
            visible = true,
            enter = fadeIn(
                animationSpec = tween(700)
            ) + slideInVertically(
                initialOffsetY = { 80 }
            )
        ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.background)
                        .padding(padding)
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "Datos del cliente",
                        style = MaterialTheme.typography.titleMedium,
                        color = LushkaPink
                    )

                    OutlinedTextField(
                        value = nombre,
                        onValueChange = { nombre = it },
                        label = { Text("Nombre y Apellido") },

                        isError = errorNombre.isNotEmpty(),
                        supportingText = {
                            if (errorNombre.isNotEmpty()) {
                                Text(errorNombre)
                            }
                        },

                        shape = RoundedCornerShape(18.dp),

                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = LushkaPink,
                            unfocusedBorderColor = LushkaPinkLight,
                            focusedLabelColor = LushkaPink,
                            cursorColor = LushkaPink
                        ),

                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = direccion,
                        onValueChange = {
                            direccion = it
                            errorDireccion = "" },
                        label = { Text("Dirección") },

                        isError = errorDireccion.isNotEmpty(),

                        supportingText = {
                            if (errorDireccion.isNotEmpty()) {
                                Text(errorDireccion)
                            }
                        },

                        shape = RoundedCornerShape(18.dp),

                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = LushkaPink,
                            unfocusedBorderColor = LushkaPinkLight,
                            focusedLabelColor = LushkaPink,
                            cursorColor = LushkaPink
                        ),

                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = cedula,
                        onValueChange = {
                            if (it.length <= 10 && it.all { c -> c.isDigit() }) {
                                cedula = it
                                errorCedula = ""
                            }
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        label = { Text("Cédula") },

                        isError = errorCedula.isNotEmpty(),

                        supportingText = {
                            if (errorCedula.isNotEmpty()) {
                                Text(errorCedula)
                            }
                        },

                        shape = RoundedCornerShape(18.dp),

                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = LushkaPink,
                            unfocusedBorderColor = LushkaPinkLight,
                            focusedLabelColor = LushkaPink,
                            cursorColor = LushkaPink
                        ),

                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = celular,
                        onValueChange = {
                            if (it.length <= 10 && it.all { c -> c.isDigit() }) {
                                celular = it
                                errorCelular = ""
                            }
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        label = { Text("Celular") },

                        isError = errorCelular.isNotEmpty(),

                        supportingText = {
                            if (errorCelular.isNotEmpty()) {
                                Text(errorCelular)
                            }
                        },

                        shape = RoundedCornerShape(18.dp),

                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = LushkaPink,
                            unfocusedBorderColor = LushkaPinkLight,
                            focusedLabelColor = LushkaPink,
                            cursorColor = LushkaPink
                        ),

                        modifier = Modifier.fillMaxWidth()
                    )

                    Text(
                        text = "Resumen del pedido",
                        style = MaterialTheme.typography.titleMedium,
                        color = LushkaPink
                    )

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        elevation = CardDefaults.cardElevation(3.dp)
                    ) {

                        Column(
                            modifier = Modifier.padding(12.dp)
                        ) {

                            carrito.forEachIndexed { index, item ->

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ){

                                    Column {

                                        Text(
                                            text = item.producto.nombre,
                                            style = MaterialTheme.typography.titleMedium
                                        )

                                        Spacer(modifier = Modifier.height(2.dp))

                                        Text(
                                            text = "Cantidad: ${item.cantidad}",
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                    }

                                    Text(
                                        text = "$${
                                            String.format(
                                                "%,d",
                                                item.producto.precio * item.cantidad
                                            ).replace(',', '.')
                                        }",
                                        color = LushkaPink
                                    )
                                }

                                if (index != carrito.lastIndex) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                }
                            }
                        }
                    }

                    Text(
                        text = "Método de pago",
                        style = MaterialTheme.typography.titleMedium,
                        color = LushkaPink
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = metodoPago == "Contraentrega",
                                onClick = {
                                    metodoPago = "Contraentrega"
                                },
                                colors = RadioButtonDefaults.colors(
                                    selectedColor = LushkaPink
                                )
                            )

                            Text("Contraentrega")
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = metodoPago == "Pago previo",
                                onClick = {
                                    metodoPago = "Pago previo"
                                },
                                colors = RadioButtonDefaults.colors(
                                    selectedColor = LushkaWine
                                )
                            )

                            Text("Pago previo")
                        }
                    }

                    AnimatedVisibility(
                        visible = metodoPago == "Pago previo"
                    ) {

                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {

                            Column(
                                modifier = Modifier.padding(12.dp)
                            ) {

                                Text(
                                    text = "Datos de pago 💳",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = LushkaPink
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text("Nequi: 300 123 4567")
                                Text("Daviplata: 300 123 4567")

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = "Envía el comprobante por WhatsApp 📸",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(20.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                                )
                            ) {

                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text("Subtotal")
                                        Text(
                                            "$${
                                                String.format("%,d", total)
                                                    .replace(',', '.')
                                            }"
                                        )
                                    }

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text("Envío")
                                        Text("$7.500")
                                    }

                                    HorizontalDivider()

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            "Total",
                                            style = MaterialTheme.typography.titleMedium
                                        )

                                        Text(
                                            text = "$${
                                                String.format("%,d", totalFinal)
                                                    .replace(',', '.')
                                            }",
                                            style = MaterialTheme.typography.titleLarge,
                                            color = LushkaWine
                                        )
                                    }
                                }
                            }

                    Button(
                        onClick = {
                            errorNombre = ""
                            errorDireccion = ""
                            errorCedula = ""
                            errorCelular = ""

                            when {

                                nombre.isBlank() -> {
                                    errorNombre = "El nombre es obligatorio"
                                }

                                direccion.isBlank() -> {
                                    errorDireccion = "La dirección es obligatoria"
                                }

                                cedula.isBlank() -> {
                                    errorCedula = "La cédula es obligatoria"
                                }

                                cedula.length < 6 -> {
                                    errorCedula = "Cédula inválida"
                                }

                                celular.isBlank() -> {
                                    errorCelular = "El celular es obligatorio"
                                }

                                celular.length < 10 -> {
                                    errorCelular = "Número inválido"
                                }

                                viewModel.carrito.isEmpty() -> {
                                    error = "El carrito está vacío"
                                }

                                else -> {
                                    error = ""

                                    viewModel.crearPedido(
                                        nombre,
                                        direccion,
                                        cedula,
                                        celular,
                                        metodoPago
                                    )

                                    Toast.makeText(
                                        context,
                                        "Pedido creado con éxito 🎉",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                    nombre = ""
                                    direccion = ""
                                    cedula = ""
                                    celular = ""

                                    navController.navigate("catalogo") {
                                        popUpTo("inicio")
                                    }
                                }
                            }
                        },

                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 6.dp
                        ),

                        colors = ButtonDefaults.buttonColors(
                            containerColor = LushkaWine
                        ),

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(20.dp)
                    )
                    {
                        Text("Finalizar Compra")
                    }
                    AnimatedVisibility(
                        visible = error.isNotEmpty()
                    ) {

                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.errorContainer
                            ),
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp)
                        ) {

                            Text(
                                text = error,
                                modifier = Modifier.padding(14.dp),
                                color = MaterialTheme.colorScheme.onErrorContainer
                            )
                        }
                    }
                }
            }
        }
    }


