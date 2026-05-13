package com.example.lushkaorders.ui.pantallas

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lushkaorders.viewModel.PedidoViewModel
import com.example.lushkaorders.datos.local.PedidoEntity
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import com.example.lushkaorders.ui.navegacion.Rutas
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import com.example.lushkaorders.ui.theme.LushkaPink
import androidx.compose.ui.Alignment
import com.example.lushkaorders.ui.theme.LushkaBackground
import com.example.lushkaorders.ui.theme.LushkaWine

@OptIn(ExperimentalMaterial3Api::class)
@Composable

fun AdminPantalla(
    viewModel: PedidoViewModel,
    navController: NavController
) {
    val pedidos by viewModel.pedidos.collectAsState(initial = emptyList())
    var filtroEstado by remember { mutableStateOf("Todos") }

    val estados = listOf(
        "Todos",
        "Pendiente",
        "En proceso",
        "Enviado",
        "Entregado"
    )

    Scaffold(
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
                        text = "Panel Administrador",
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Gestiona pedidos y estados",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                }
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(LushkaBackground)
                .padding(padding)
        ) {

            // FILTROS ARRIBA
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp)
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                estados.forEach { estado ->
                    FilterChip(
                        selected = filtroEstado == estado,
                        onClick = { filtroEstado = estado },
                        label = { Text(estado) },

                        shape = RoundedCornerShape(24.dp),

                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = LushkaWine,
                            selectedLabelColor = Color.White,
                            containerColor = Color.White
                        )
                    )
                }
            }

            // LÓGICA
            val pedidosFiltrados = if (filtroEstado == "Todos") {
                pedidos
            } else {
                pedidos.filter { it.pedido.estado == filtroEstado }
            }

            val pedidosOrdenados = pedidosFiltrados.sortedBy {
                when (it.pedido.estado) {
                    "Pendiente" -> 0
                    "En proceso" -> 1
                    "Enviado" -> 2
                    "Entregado" -> 3
                    else -> 4
                }
            }

            // LISTA
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(pedidosOrdenados) { pedidoConItems ->

                    val pedido = pedidoConItems.pedido

                    AnimatedVisibility(
                        visible = true,
                        enter = fadeIn() + slideInVertically(
                            initialOffsetY = { it / 2 }
                        )
                    ) {

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    navController.navigate("${Rutas.DETALLE_BASE}/${pedido.id}")
                                },
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            ),
                            elevation = CardDefaults.cardElevation(4.dp)
                        ) {
                            Column(modifier = Modifier.padding(18.dp)) {

                                Text(
                                    text = pedido.nombreCliente,
                                    style = MaterialTheme.typography.titleLarge
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = "📍 ${pedido.direccion}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.75f)
                                )

                                Spacer(modifier = Modifier.height(2.dp))

                                Text(
                                    text = "📞 ${pedido.celular}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.75f)
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = "Productos",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = LushkaPink
                                )

                                pedidoConItems.items.take(2).forEach {

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {

                                        Text(
                                            text = "${it.nombreProducto} x${it.cantidad}"
                                        )

                                        Text(
                                            text = "$${
                                                String.format(
                                                    "%,d",
                                                    it.precio * it.cantidad
                                                ).replace(',', '.')
                                            }"
                                        )
                                    }

                                    Spacer(modifier = Modifier.height(4.dp))
                                }

                                if (pedidoConItems.items.size > 2) {
                                    Text("...y más productos")
                                }

                                Surface(
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    shape = MaterialTheme.shapes.small
                                ) {
                                    Text(
                                        text = "💳 ${pedido.metodoPago}",
                                        modifier = Modifier.padding(
                                            horizontal = 10.dp,
                                            vertical = 4.dp
                                        )
                                    )
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = "Total",
                                    style = MaterialTheme.typography.bodyMedium
                                )

                                Text(
                                    text = "$${
                                        String.format("%,d", pedido.total)
                                            .replace(',', '.')
                                    }",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = LushkaWine
                                )

                                AssistChip(
                                    onClick = {
                                        navController.navigate(
                                            "${Rutas.DETALLE_BASE}/${pedido.id}"
                                        )
                                    },
                                    label = {
                                        Text("Ver detalle 👀")
                                    }
                                )

                                Surface(
                                    color = colorEstado(pedido.estado),
                                    shape = MaterialTheme.shapes.small
                                ) {
                                    Text(
                                        text = "Estado: ${pedido.estado}",
                                        color = Color.White,
                                        modifier = Modifier.padding(6.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.height(14.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {

                                    Button(
                                        enabled = pedido.estado == "Pendiente",
                                        onClick = {
                                            viewModel.cambiarEstado(
                                                pedido,
                                                "En proceso"
                                            )
                                        },
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(42.dp),
                                        shape = RoundedCornerShape(16.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Color(0xFFE8A317)
                                        ),
                                        contentPadding = PaddingValues(horizontal = 4.dp)
                                    ) {
                                        Text(
                                            text = "Proceso",
                                            maxLines = 1
                                        )
                                    }

                                    Button(
                                        enabled = pedido.estado == "En proceso",
                                        onClick = {
                                            viewModel.cambiarEstado(
                                                pedido,
                                                "Enviado"
                                            )
                                        },
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(42.dp),
                                        shape = RoundedCornerShape(16.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = LushkaPink
                                        )
                                    ) {
                                        Text(
                                            text = "Enviar",
                                            maxLines = 1
                                        )
                                    }

                                    Button(
                                        enabled = pedido.estado == "Enviado",
                                        onClick = {
                                            viewModel.cambiarEstado(
                                                pedido,
                                                "Entregado"
                                            )
                                        },
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(42.dp),
                                        shape = RoundedCornerShape(16.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = Color(0xFF4CAF50)
                                        )
                                    ) {
                                        Text(
                                            text = "Listo",
                                            maxLines = 1
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

fun colorEstado(estado: String): Color {
    return when (estado) {
        "Pendiente" -> Color(0xFFE57373)
        "En proceso" -> Color(0xFFD8A7B1)
        "Enviado" -> Color(0xFFC06C84)
        "Entregado" -> LushkaWine
        else -> Color.LightGray
    }
}