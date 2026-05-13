package com.example.lushkaorders.datos.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pedidos")
data class PedidoEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val nombreCliente: String,
    val direccion: String,
    val cedula: String,
    val celular: String,
    val metodoPago: String,

    val total: Int,
    val estado: String = "Pendiente"
)