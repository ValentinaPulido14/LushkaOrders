package com.example.lushkaorders.ui.componentes

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.lushkaorders.datos.local.PedidoConItems
import com.example.lushkaorders.ui.pantallas.colorEstado
import com.example.lushkaorders.ui.theme.LushkaPink

@Composable
fun PedidoHistorialCard(
    pedidoConItems: PedidoConItems
) {

    val pedido = pedidoConItems.pedido

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            // 👤 CLIENTE
            Text(
                text = pedido.nombreCliente,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = pedido.direccion,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
            )

            Spacer(modifier = Modifier.height(14.dp))

            HorizontalDivider()

            Spacer(modifier = Modifier.height(12.dp))

            // 🛍️ PRODUCTOS
            Text(
                text = "Productos",
                style = MaterialTheme.typography.titleMedium,
                color = LushkaPink
            )

            Spacer(modifier = Modifier.height(6.dp))

            pedidoConItems.items.forEach { item ->

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Text(
                        text = "${item.nombreProducto} x${item.cantidad}"
                    )

                    Text(
                        text = "$${
                            String.format(
                                "%,d",
                                item.precio * item.cantidad
                            ).replace(',', '.')
                        }"
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))
            }

            Spacer(modifier = Modifier.height(14.dp))

            HorizontalDivider()

            Spacer(modifier = Modifier.height(12.dp))

            // 💰 TOTAL + ESTADO
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Column {

                    Text(
                        text = "Total",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Text(
                        text = "$${
                            String.format(
                                "%,d",
                                pedido.total
                            ).replace(',', '.')
                        }",
                        style = MaterialTheme.typography.titleLarge,
                        color = LushkaPink,
                        fontWeight = FontWeight.Bold
                    )
                }

                Surface(
                    color = colorEstado(pedido.estado),
                    shape = RoundedCornerShape(50.dp)
                ) {

                    Text(
                        text = pedido.estado,
                        color = Color.White,
                        modifier = Modifier.padding(
                            horizontal = 14.dp,
                            vertical = 8.dp
                        )
                    )
                }
            }
        }
    }
}