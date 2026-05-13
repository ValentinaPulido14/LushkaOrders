package com.example.lushkaorders.viewModel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lushkaorders.datos.local.ItemPedidoEntity
import com.example.lushkaorders.datos.local.PedidoConItems
import com.example.lushkaorders.datos.local.PedidoEntity
import com.example.lushkaorders.datos.modelo.ItemPedido
import com.example.lushkaorders.datos.modelo.Producto
import com.example.lushkaorders.datos.repositorio.PedidoRepositorio
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import com.example.lushkaorders.datos.mapper.toEntity
import kotlinx.coroutines.flow.Flow
import kotlin.collections.map

class PedidoViewModel(
    private val repositorio: PedidoRepositorio
) : ViewModel() {

    val pedidos = repositorio.obtenerPedidos()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // 🛒 Carrito
    var carrito = mutableStateListOf<ItemPedido>()
        private set

    // ➕ Agregar producto
    fun agregarProducto(producto: Producto) {
        val existente = carrito.find { it.producto.id == producto.id }

        if (existente != null) {
            existente.cantidad++
        } else {
            carrito.add(ItemPedido(producto))
        }
    }

    // ➖ Disminuir cantidad
    fun disminuirCantidad(item: ItemPedido) {
        if (item.cantidad > 1) {
            item.cantidad--
        } else {
            carrito.remove(item)
        }
    }

    // 🗑 Eliminar producto
    fun eliminar(item: ItemPedido) {
        carrito.remove(item)
    }

    // 💰 Total
    fun total(): Int {
        return carrito.sumOf { it.producto.precio * it.cantidad }
    }

    // 🧹 Limpiar carrito
    fun limpiarCarrito() {
        carrito.clear()
    }

    // 🧾 Crear pedido (ROOM)
    fun crearPedido(
        nombre: String,
        direccion: String,
        cedula: String,
        celular: String,
        metodoPago: String
    ){
        if (carrito.isEmpty() || nombre.isBlank()) return

        viewModelScope.launch {

            val envio = 7500

            val subtotal = carrito.sumOf {
                it.producto.precio * it.cantidad
            }

            val totalCalculado = subtotal + envio

            val pedidoEntity = PedidoEntity(
                nombreCliente = nombre,
                direccion = direccion,
                cedula = cedula,
                celular = celular,
                metodoPago = metodoPago,
                total = totalCalculado
            )

            val itemsEntity = carrito.map {
                ItemPedidoEntity(
                    pedidoId = 0, // Room lo asigna luego
                    nombreProducto = it.producto.nombre,
                    precio = it.producto.precio,
                    cantidad = it.cantidad
                )
            }

            repositorio.insertarPedidoConItems(
                pedidoEntity,
                itemsEntity
            )

            limpiarCarrito()
        }
    }

    fun cambiarEstado(pedido: PedidoEntity, nuevoEstado: String) {
        viewModelScope.launch {
            val actualizado = pedido.copy(estado = nuevoEstado)
            repositorio.actualizarPedido(actualizado)
        }
    }

    fun obtenerPedidoPorId(id: Int): Flow<PedidoConItems?> {
        return repositorio.obtenerPedidoPorId(id)
    }

    fun eliminarPedido(pedido: PedidoEntity) {
        viewModelScope.launch {
            repositorio.eliminarPedido(pedido)
        }
    }
}