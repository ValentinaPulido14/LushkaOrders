package com.example.lushkaorders.ui.componentes

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lushkaorders.datos.modelo.ItemPedido
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.scale

@Composable
fun ItemCarritoCard(
    item: ItemPedido,
    onAgregar: () -> Unit,
    onDisminuir: () -> Unit,
    onEliminar: () -> Unit
) {
    var animar by remember { mutableStateOf(false) }

    val escala by animateFloatAsState(
        targetValue = if (animar) 1.2f else 1f,
        label = ""
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = item.producto.nombre,
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = "$${String.format("%,d", item.producto.precio).replace(',', '.')}",
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = "Subtotal: $${
                    String.format(
                        "%,d",
                        item.producto.precio * item.cantidad
                    ).replace(',', '.')
                }",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {

                Surface(
                    shape = RoundedCornerShape(50.dp),
                    tonalElevation = 3.dp
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 4.dp)
                    ) {

                        IconButton(onClick = onDisminuir) {
                            Icon(
                                Icons.Default.Remove,
                                contentDescription = "Disminuir"
                            )
                        }

                        Text(
                            text = item.cantidad.toString(),
                            style = MaterialTheme.typography.titleMedium
                        )

                        IconButton(onClick = onAgregar) {
                            Icon(
                                Icons.Default.Add,
                                contentDescription = "Aumentar"
                            )
                        }
                    }
                }

                IconButton(onClick = onEliminar) {
                    Icon(Icons.Default.Delete, contentDescription = "Eliminar")
                }
            }
        }
    }
}