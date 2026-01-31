package com.example.examen_programacion_ii.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import com.example.examen_programacion_ii.Aplicacion
import com.example.examen_programacion_ii.data.GastoDao
import com.example.examen_programacion_ii.data.GastoEntity
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class ListaGastosViewModel(
    private val gastoDao: GastoDao
) : ViewModel() {

    var gastos by mutableStateOf(listOf<GastoEntity>())
        private set

    init {
        obtenerGastos()
    }

    private fun obtenerGastos() {
        viewModelScope.launch {
            gastoDao.obtenerGastos().collectLatest {
                gastos = it
            }
        }
    }

    fun insertarGasto(gasto: GastoEntity) {
        viewModelScope.launch {
            gastoDao.insertarGasto(gasto)
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as Aplicacion
                ListaGastosViewModel(app.gastoDao)
            }
        }
    }
}
