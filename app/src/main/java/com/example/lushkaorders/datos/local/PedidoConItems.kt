package com.example.lushkaorders.datos.local

import androidx.room.Embedded
import androidx.room.Relation

data class PedidoConItems(
    @Embedded val pedido: PedidoEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "pedidoId"
    )
    val items: List<ItemPedidoEntity>
)