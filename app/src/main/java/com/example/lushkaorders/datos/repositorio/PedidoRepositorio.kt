package com.example.lushkaorders.datos.repositorio

import com.example.lushkaorders.datos.local.*
import kotlinx.coroutines.flow.Flow

class PedidoRepositorio(private val dao: PedidoDao) {

    fun obtenerPedidos(): Flow<List<PedidoConItems>> {
        return dao.obtenerPedidos()
    }

    suspend fun insertarPedidoConItems(
        pedido: PedidoEntity,
        items: List<ItemPedidoEntity>
    ) {
        val pedidoId = dao.insertarPedido(pedido).toInt()

        val itemsConId = items.map {
            it.copy(pedidoId = pedidoId)
        }

        dao.insertarItems(itemsConId)
    }

    suspend fun eliminarPedido(pedido: PedidoEntity) {
        dao.eliminarPedido(pedido)
    }

    suspend fun actualizarEstado(id: Int, estado: String) {
        dao.actualizarEstado(id, estado)
    }

    suspend fun actualizarPedido(pedido: PedidoEntity) {
        dao.actualizarPedido(pedido)
    }

    fun obtenerPedidoPorId(id: Int): Flow<PedidoConItems?> {
        return dao.obtenerPedidoPorId(id)
    }
}