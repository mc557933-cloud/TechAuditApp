package com.example.techaudit20.data.local

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.techaudit20.model.Laboratorio

@Dao
interface LaboratorioDao {

    @Query("SELECT * FROM laboratorios ORDER BY id DESC")
    fun obtenerLaboratorios(): LiveData<List<Laboratorio>>

    @Insert
    suspend fun insertar(laboratorio: Laboratorio)

    @Update
    suspend fun actualizar(laboratorio: Laboratorio)

    @Delete
    suspend fun eliminar(laboratorio: Laboratorio)

    @Query("SELECT * FROM laboratorios")
    suspend fun obtenerLaboratoriosParaSync(): List<Laboratorio>
}