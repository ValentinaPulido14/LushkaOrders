package com.example.lushkaorders.ui.pantallas

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.lushkaorders.R
import com.example.lushkaorders.datos.modelo.Producto
import com.example.lushkaorders.ui.componentes.ProductoCard
import com.example.lushkaorders.viewModel.PedidoViewModel
import kotlinx.coroutines.launch
import com.example.lushkaorders.ui.theme.LushkaBackground
import com.example.lushkaorders.ui.theme.LushkaPink
import com.example.lushkaorders.ui.theme.LushkaPinkLight
import com.example.lushkaorders.ui.theme.LushkaText
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.ui.draw.scale
import com.example.lushkaorders.ui.theme.LushkaWine

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogoPantalla(
    viewModel: PedidoViewModel,
    navController: NavController
) {

    var busqueda by remember { mutableStateOf("") }
    var categoriaSeleccionada by remember { mutableStateOf("Todo") }

    val categorias = listOf("Todo", "Maquillaje", "Facial", "Corporal", "Capilar")

    val listaProductos = listOf(
        Producto(1, "Perfume Capilar", 10000, "Capilar", R.drawable.capilares),
        Producto(2, "Aceite Capilar", 10000, "Capilar", R.drawable.aceitecapilar),
        Producto(3, "Splash Corporal", 12000, "Corporal", R.drawable.splash),
        Producto(4, "Mantequilla", 15000, "Corporal", R.drawable.mantequilla)
    )

    val productosFiltrados = listaProductos.filter {
        (categoriaSeleccionada == "Todo" || it.categoria == categoriaSeleccionada) &&
                it.nombre.contains(busqueda, true)
    }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    var animarCarrito by remember {
        mutableStateOf(false)
    }

    val escalaFab by animateFloatAsState(
        targetValue = if (animarCarrito) 1.15f else 1f,
        animationSpec = spring(),
        label = ""
    )

    Scaffold(

        snackbarHost = { SnackbarHost(snackbarHostState) },

        // 🛒 BOTÓN FLOTANTE (CLAVE)
        floatingActionButton = {

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.End
            ) {

                // 📦 HISTORIAL
                FloatingActionButton(
                    onClick = {
                        navController.navigate("historial")
                    },
                    containerColor = LushkaWine,
                    contentColor = Color.White
                ) {
                    Text("📦")
                }

                // 🛒 CARRITO
                BadgedBox(
                    badge = {

                        if (viewModel.carrito.isNotEmpty()) {

                            Badge(
                                containerColor = MaterialTheme.colorScheme.error
                            ) {
                                Text(
                                    text = viewModel.carrito.sumOf {
                                        it.cantidad
                                    }.toString()
                                )
                            }
                        }
                    }
                ) {

                    FloatingActionButton(
                        onClick = {
                            navController.navigate("carrito")
                        },
                        modifier = Modifier.scale(escalaFab),
                        containerColor = LushkaWine,
                        contentColor = Color.White
                    ) {

                        Icon(
                            imageVector = Icons.Default.ShoppingCart,
                            contentDescription = "Carrito"
                        )
                    }
                }
            }
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ){

            // 🔝 BANNER (YA VISIBLE)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF8B1E3F)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Envíos a Bogotá y Soacha por \$7500 🚚",
                    color = Color.White,
                    modifier = Modifier.padding(10.dp),
                    fontWeight = FontWeight.Bold
                )
            }

            Column(
                modifier = Modifier.padding(
                    horizontal = 12.dp,
                    vertical = 12.dp
                )
            ) {

                // 💖 LOGO + BUSCADOR
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Image(
                        painter = painterResource(id = R.drawable.logo_lushka),
                        contentDescription = "Logo",
                        modifier = Modifier.size(60.dp)
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    OutlinedTextField(
                        value = busqueda,
                        onValueChange = { busqueda = it },
                        placeholder = {
                            Text("Buscar producto...")
                        },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(20.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = LushkaPink,
                            unfocusedBorderColor = LushkaPinkLight,
                            focusedContainerColor = MaterialTheme.colorScheme.surface,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surface
                        )
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // 🎯 FILTROS (SCROLLABLE)
                Row(
                    modifier = Modifier.horizontalScroll(
                        rememberScrollState()
                    ),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    categorias.forEach { categoria ->
                        FilterChip(
                            selected = categoriaSeleccionada == categoria,
                            onClick = {
                                categoriaSeleccionada = categoria
                            },
                            label = {
                                Text(
                                    text = categoria
                                )
                            },
                            shape = RoundedCornerShape(30.dp),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = categoriaSeleccionada == categoria
                            ),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = LushkaWine,
                                selectedLabelColor = Color.White,
                                containerColor = Color.White
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))
            }
            // 🛍️ GRID
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 6.dp)
            ) {
                items(productosFiltrados) { producto ->

                    AnimatedVisibility(
                        visible = true,
                        enter = fadeIn() + slideInVertically(
                            initialOffsetY = { it / 3 }
                        )
                    ) {

                        ProductoCard(
                            producto = producto,
                            onClick = {
                                viewModel.agregarProducto(producto)

                                animarCarrito = true

                                scope.launch {

                                    snackbarHostState.showSnackbar(
                                        "${producto.nombre} agregado 🛒"
                                    )

                                    kotlinx.coroutines.delay(180)

                                    animarCarrito = false
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}