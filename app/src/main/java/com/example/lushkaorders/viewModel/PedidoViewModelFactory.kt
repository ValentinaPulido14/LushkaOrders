package com.example.lushkaorders.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.lushkaorders.datos.repositorio.PedidoRepositorio

class PedidoViewModelFactory(
    private val repositorio: PedidoRepositorio
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return PedidoViewModel(repositorio) as T
    }
}