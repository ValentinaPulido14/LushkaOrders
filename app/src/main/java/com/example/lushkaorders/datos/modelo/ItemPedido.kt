package com.example.lushkaorders.datos.modelo

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue

data class ItemPedido(
    val producto: Producto
) {
    var cantidad by mutableIntStateOf(1)
}