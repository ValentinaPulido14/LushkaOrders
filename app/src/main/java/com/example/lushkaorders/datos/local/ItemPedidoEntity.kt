package com.example.lushkaorders.datos.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "items_pedido")
data class ItemPedidoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val pedidoId: Int,
    val nombreProducto: String,
    val precio: Int,
    val cantidad: Int
)