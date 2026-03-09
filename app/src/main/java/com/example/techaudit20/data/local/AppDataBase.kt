package com.example.techaudit20.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.techaudit20.model.Equipo
import com.example.techaudit20.model.Laboratorio

@Database(entities = [Laboratorio::class, Equipo::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    abstract fun laboratorioDao(): LaboratorioDao
    abstract fun equipoDao(): EquipoDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "techaudit_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}