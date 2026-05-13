package com.example.lushkaorders.datos.mapper

import com.example.lushkaorders.datos.local.ItemPedidoEntity
import com.example.lushkaorders.datos.modelo.ItemPedido

fun ItemPedido.toEntity(): ItemPedidoEntity {
    return ItemPedidoEntity(
        pedidoId = 0, // se reemplaza en el repositorio
        nombreProducto = producto.nombre,
        precio = producto.precio,
        cantidad = cantidad
    )
}