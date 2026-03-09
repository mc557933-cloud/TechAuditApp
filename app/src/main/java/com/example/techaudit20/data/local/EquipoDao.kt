package com.example.techaudit20.data.local

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.techaudit20.model.Equipo

@Dao
interface EquipoDao {

    @Query("SELECT * FROM equipos WHERE laboratorioId = :laboratorioId ORDER BY id DESC")
    fun obtenerEquiposPorLaboratorio(laboratorioId: Int): LiveData<List<Equipo>>

    @Insert
    suspend fun insertar(equipo: Equipo)

    @Update
    suspend fun actualizar(equipo: Equipo)

    @Delete
    suspend fun eliminar(equipo: Equipo)

    @Query("SELECT * FROM equipos")
    suspend fun obtenerTodosParaSync(): List<Equipo>
}