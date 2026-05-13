package com.example.lushkaorders.datos.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface PedidoDao {

    @Insert
    suspend fun insertarPedido(pedido: PedidoEntity): Long

    @Insert
    suspend fun insertarItems(items: List<ItemPedidoEntity>)

    @Transaction
    @Query("SELECT * FROM pedidos ORDER BY id DESC")
    fun obtenerPedidos(): Flow<List<PedidoConItems>>

    @Delete
    suspend fun eliminarPedido(pedido: PedidoEntity)

    @Query("UPDATE pedidos SET estado = :nuevoEstado WHERE id = :id")
    suspend fun actualizarEstado(id: Int, nuevoEstado: String)

    @Update
    suspend fun actualizarPedido(pedido: PedidoEntity)

    @Transaction
    @Query("SELECT * FROM pedidos WHERE id = :id")
    fun obtenerPedidoPorId(id: Int): Flow<PedidoConItems?>
}