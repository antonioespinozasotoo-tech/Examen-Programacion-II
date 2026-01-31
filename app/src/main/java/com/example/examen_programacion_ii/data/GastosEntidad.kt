package com.example.examen_programacion_ii.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "gastos")
data class GastoEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val tipo: String,      // Agua, Luz, Gas
    val valor: Int,        // Lectura del medidor
    val fecha: String      // YYYY-MM-DD
)
