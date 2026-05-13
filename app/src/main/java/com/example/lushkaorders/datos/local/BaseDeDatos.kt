package com.example.lushkaorders.datos.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        PedidoEntity::class,
        ItemPedidoEntity::class
    ],
    version = 3
)
abstract class BaseDeDatos : RoomDatabase() {

    abstract fun pedidoDao(): PedidoDao

    companion object {
        @Volatile
        private var INSTANCE: BaseDeDatos? = null

        fun getDatabase(context: Context): BaseDeDatos {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    BaseDeDatos::class.java,
                    "lushka_db"
                )
                    .fallbackToDestructiveMigration() // 🔥 AGREGA ESTO
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}