package com.example.lushkaorders.ui.pantallas

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lushkaorders.viewModel.PedidoViewModel
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.Card
import androidx.compose.material3.Surface
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.*
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.navigation.NavController
import androidx.compose.runtime.LaunchedEffect
import com.example.lushkaorders.ui.theme.LushkaPink
import com.example.lushkaorders.ui.theme.LushkaWine
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

@Composable

fun DetallePedidoPantalla(
    pedidoId: Int,
    viewModel: PedidoViewModel,
    navController: NavController
){

    val pedidoConItems by viewModel
        .obtenerPedidoPorId(pedidoId)
        .collectAsState(initial = null)


    if (pedidoConItems == null) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(
                color = LushkaPink
            )
        }

        return
    }

    val pedidoConItemsSafe = pedidoConItems ?: return
    val pedido = pedidoConItemsSafe.pedido
    val costoEnvio = 7500
    val subtotal = pedido.total - costoEnvio
    val listaItems = pedidoConItemsSafe.items.orEmpty()
    var mostrarDialogoEliminar by remember {
        mutableStateOf(false)
    }
    var mostrarDialogo by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(padding)
                .padding(16.dp)
        ){

            // 🧾 TÍTULO
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(26.dp),
                colors = CardDefaults.cardColors(
                    containerColor = LushkaPink
                ),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            vertical = 20.dp,
                            horizontal = 16.dp
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "Detalle del Pedido",
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Información completa del pedido",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Spacer(modifier = Modifier.height(12.dp))

            // 👤 INFO CLIENTE (CARD)
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(5.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {

                Column(
                    modifier = Modifier.padding(18.dp)
                ) {

                    Text(
                        text = "Información del Cliente",
                        style = MaterialTheme.typography.titleMedium,
                        color = LushkaPink
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = pedido.nombreCliente,
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text("📍 ${pedido.direccion}")
                    Text("🪪 ${pedido.cedula}")
                    Text("📞 ${pedido.celular}")

                    Spacer(modifier = Modifier.height(12.dp))

                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            text = "💳 ${pedido.metodoPago}",
                            modifier = Modifier.padding(
                                horizontal = 12.dp,
                                vertical = 6.dp
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Surface(
                        color = colorEstado(pedido.estado),
                        shape = RoundedCornerShape(50.dp)
                    ) {
                        Text(
                            text = pedido.estado,
                            color = Color.White,
                            modifier = Modifier.padding(
                                horizontal = 14.dp,
                                vertical = 6.dp
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Divider()
            Spacer(modifier = Modifier.height(8.dp))

            // 📦 SECCIÓN PRODUCTOS
            // 📦 SECCIÓN PRODUCTOS
            Text(
                text = "Productos del pedido",
                style = MaterialTheme.typography.titleLarge,
                color = LushkaPink
            )

            Spacer(modifier = Modifier.height(8.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(5.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    listaItems.forEach { item ->

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {

                                Text(
                                    text = item.nombreProducto,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = "Cantidad: ${item.cantidad}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                                )
                            }

                            Text(
                                text = "$${
                                    String.format(
                                        "%,d",
                                        item.precio * item.cantidad
                                    ).replace(',', '.')
                                }",
                                style = MaterialTheme.typography.titleMedium,
                                color = LushkaWine
                            )
                        }

                        if (item != listaItems.last()) {
                            HorizontalDivider()
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 💰 TOTAL DESTACADO
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(6.dp),
                colors = CardDefaults.cardColors(
                    containerColor = LushkaWine
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Subtotal",
                            color = Color.White.copy(alpha = 0.85f)
                        )

                        Text(
                            text = "$${
                                String.format("%,d", subtotal)
                                    .replace(',', '.')
                            }",
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Envío Bogotá/Soacha",
                            color = Color.White.copy(alpha = 0.85f)
                        )

                        Text(
                            text = "$7.500",
                            color = Color.White
                        )
                    }

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 10.dp),
                        color = Color.White.copy(alpha = 0.3f)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        Text(
                            text = "Total",
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White
                        )

                        Text(
                            text = "$${
                                String.format("%,d", pedido.total)
                                    .replace(',', '.')
                            }",
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color.White
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

// 🔥 ACCIONES
            Text(
                text = "Gestión del pedido",
                style = MaterialTheme.typography.titleLarge,
                color = LushkaPink
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Actualiza el estado del pedido",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                // 🟡 EN PROCESO
                Button(
                    onClick = {
                        viewModel.cambiarEstado(pedido, "En proceso")

                        scope.launch {
                            snackbarHostState.showSnackbar("Pedido en proceso 🔄")
                        }
                    },
                    enabled = pedido.estado == "Pendiente",
                    modifier = Modifier.weight(1f),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 4.dp
                    ),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFFC107) // amarillo
                    )

                ) {
                    Text("Proceso")
                }

                // 🔵 ENVIADO
                Button(
                    onClick = {
                        viewModel.cambiarEstado(pedido, "Enviado")

                        scope.launch {
                            snackbarHostState.showSnackbar("Pedido enviado 🚚")
                        }
                    },
                    enabled = pedido.estado == "En proceso",
                    modifier = Modifier.weight(1f),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 4.dp
                    ),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2196F3) // azul
                    )
                ) {
                    Text("Enviar")
                }

                // 🟢 ENTREGADO
                Button(
                    onClick = {
                        viewModel.cambiarEstado(pedido, "Entregado")

                        scope.launch {
                            snackbarHostState.showSnackbar("Pedido entregado 📦")
                        }
                    },
                    enabled = pedido.estado == "Enviado",
                    modifier = Modifier.weight(1f),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 4.dp
                    ),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF4CAF50) // verde
                    )
                ) {
                    Text(
                        text = "Listo",
                        maxLines = 1
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = {
                    mostrarDialogoEliminar = true
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(
                    width = 2.dp,
                    color = Color.Red
                ),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Color.Red
                )
            ) {

                Text(
                    text = "Eliminar pedido 🗑",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
    if (mostrarDialogoEliminar) {

        AlertDialog(
            onDismissRequest = {
                mostrarDialogoEliminar = false
            },

            title = {
                Text("Eliminar pedido")
            },

            text = {
                Text(
                    "¿Seguro que deseas eliminar este pedido? Esta acción no se puede deshacer."
                )
            },

            confirmButton = {

                Button(
                    onClick = {

                        viewModel.eliminarPedido(pedido)

                        mostrarDialogoEliminar = false

                        navController.popBackStack()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Eliminar")
                }
            },

            dismissButton = {

                OutlinedButton(
                    onClick = {
                        mostrarDialogoEliminar = false
                    }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }
}