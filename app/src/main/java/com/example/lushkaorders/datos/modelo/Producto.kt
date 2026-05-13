package com.example.lushkaorders.datos.modelo

data class Producto(
    val id: Int,
    val nombre: String,
    val precio: Int,
    val categoria: String,
    val imagen: Int // 👈 clave
)