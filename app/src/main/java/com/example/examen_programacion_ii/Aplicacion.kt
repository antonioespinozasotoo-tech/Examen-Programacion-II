package com.example.examen_programacion_ii

import android.app.Application
import androidx.room.Room
import com.example.examen_programacion_ii.data.AppDatabase

class Aplicacion : Application() {

    val db by lazy {
        Room.databaseBuilder(
            this,
            AppDatabase::class.java,
            "gastos.db"
        ).build()
    }

    val gastoDao by lazy {
        db.gastoDao()
    }
}
