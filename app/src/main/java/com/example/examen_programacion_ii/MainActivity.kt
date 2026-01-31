package com.example.examen_programacion_ii

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.LocalGasStation
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*
import com.example.examen_programacion_ii.data.GastoEntity
import com.example.examen_programacion_ii.ui.ListaGastosViewModel
import com.example.examen_programacion_ii.ui.theme.ExamenProgramacionIITheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ExamenProgramacionIITheme {
                AppNavigation()
            }
        }
    }
}

/* -------------------- NAVEGACIÓN -------------------- */

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "lista"
    ) {
        composable("lista") {
            ListaGastosScreen(
                onAgregarClick = {
                    navController.navigate("registro")
                }
            )
        }

        composable("registro") {
            RegistroGastoScreen(
                onGuardar = {
                    navController.popBackStack()
                }
            )
        }
    }
}

/* -------------------- PANTALLA 1 -------------------- */

@Composable
fun ListaGastosScreen(
    onAgregarClick: () -> Unit,
    vm: ListaGastosViewModel = viewModel(
        factory = ListaGastosViewModel.Factory
    )
) {
    Box(modifier = Modifier.fillMaxSize()) {

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            items(vm.gastos) { gasto ->

                val icono = when (gasto.tipo) {
                    "AGUA" -> Icons.Filled.WaterDrop
                    "LUZ" -> Icons.Filled.Bolt
                    else -> Icons.Filled.LocalGasStation
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(8.dp)
                ) {
                    Icon(
                        imageVector = icono,
                        contentDescription = gasto.tipo,
                        modifier = Modifier.size(32.dp)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Text(
                        text = "${gasto.tipo} - ${gasto.valor} - ${gasto.fecha}"
                    )
                }
            }
        }

        FloatingActionButton(
            onClick = onAgregarClick,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Text("+")
        }
    }
}

/* -------------------- PANTALLA 2 -------------------- */

@Composable
fun RegistroGastoScreen(
    onGuardar: () -> Unit,
    vm: ListaGastosViewModel = viewModel(
        factory = ListaGastosViewModel.Factory
    )
) {
    var monto by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf("AGUA") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Registro Medidor",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = monto,
            onValueChange = { monto = it },
            label = { Text("Monto") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        TextField(
            value = fecha,
            onValueChange = { fecha = it },
            label = { Text("Fecha (YYYY-MM-DD)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Medidor de:")

        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = tipo == "AGUA",
                onClick = { tipo = "AGUA" }
            )
            Icon(Icons.Filled.WaterDrop, contentDescription = "Agua")
            Spacer(modifier = Modifier.width(4.dp))
            Text("Agua")
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = tipo == "LUZ",
                onClick = { tipo = "LUZ" }
            )
            Icon(Icons.Filled.Bolt, contentDescription = "Luz")
            Spacer(modifier = Modifier.width(4.dp))
            Text("Luz")
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(
                selected = tipo == "GAS",
                onClick = { tipo = "GAS" }
            )
            Icon(Icons.Filled.LocalGasStation, contentDescription = "Gas")
            Spacer(modifier = Modifier.width(4.dp))
            Text("Gas")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                vm.insertarGasto(
                    GastoEntity(
                        tipo = tipo,
                        valor = monto.toInt(),
                        fecha = fecha
                    )
                )
                onGuardar()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar medición")
        }
    }
}
