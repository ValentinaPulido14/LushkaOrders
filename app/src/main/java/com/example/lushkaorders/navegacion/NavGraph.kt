package com.example.lushkaorders.ui.navegacion

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.lushkaorders.datos.local.BaseDeDatos
import com.example.lushkaorders.datos.repositorio.PedidoRepositorio
import com.example.lushkaorders.ui.pantallas.CarritoPantalla
import com.example.lushkaorders.ui.pantallas.CatalogoPantalla
import com.example.lushkaorders.ui.pantallas.CrearPedidoPantalla
import com.example.lushkaorders.viewModel.PedidoViewModel
import com.example.lushkaorders.viewModel.PedidoViewModelFactory
import com.example.lushkaorders.ui.pantallas.HistorialPantalla
import com.example.lushkaorders.ui.pantallas.AdminPantalla
import com.example.lushkaorders.ui.pantallas.DetallePedidoPantalla
import com.example.lushkaorders.ui.pantallas.SeleccionRolPantalla
import com.example.lushkaorders.ui.pantallas.SplashPantalla

// Rutas FUERA del composable
object Rutas {
    const val INICIO = "inicio"
    const val ADMIN = "admin"
    const val CATALOGO = "catalogo"
    const val PEDIDO = "pedido"
    const val CARRITO = "carrito"
    const val HISTORIAL = "historial"
    const val DETALLE = "detalle/{pedidoId}"
    const val DETALLE_BASE = "detalle"

    const val SPLASH = "splash"

}
@Composable
fun NavGraph() {

    val navController = rememberNavController()
    val context = LocalContext.current

    val db = remember { BaseDeDatos.getDatabase(context) }
    val dao = remember { db.pedidoDao() }
    val repositorio = remember { PedidoRepositorio(dao) }
    val factory = remember { PedidoViewModelFactory(repositorio) }

    val pedidoViewModel: PedidoViewModel = viewModel(factory = factory)


    NavHost(
        navController = navController,
        startDestination = Rutas.SPLASH
    ) {

        composable(Rutas.SPLASH) {
            SplashPantalla(navController)
        }

        composable(Rutas.INICIO) {
            SeleccionRolPantalla(navController)
        }

        composable(Rutas.ADMIN) {
            AdminPantalla(
                viewModel = pedidoViewModel,
                navController = navController
            )
        }

        composable(Rutas.CATALOGO) {
            CatalogoPantalla(
                viewModel = pedidoViewModel,
                navController = navController
            )
        }

        composable(Rutas.PEDIDO) {
            CrearPedidoPantalla(
                viewModel = pedidoViewModel,
                navController = navController
            )
        }

        composable(Rutas.CARRITO) {
            CarritoPantalla(
                viewModel = pedidoViewModel,
                navController = navController
            )
        }

        composable(Rutas.HISTORIAL) {
            HistorialPantalla(
                viewModel = pedidoViewModel
            )
        }

        composable(Rutas.DETALLE) { backStackEntry ->

            val pedidoId = backStackEntry.arguments
                ?.getString("pedidoId")
                ?.toInt() ?: 0

            DetallePedidoPantalla(
                pedidoId = pedidoId,
                viewModel = pedidoViewModel,
                navController = navController
            )
        }
    }
}