package com.example.techaudit20.data.repository

import com.example.techaudit20.data.local.EquipoDao
import com.example.techaudit20.data.local.LaboratorioDao
import com.example.techaudit20.data.remote.RetrofitClient
import com.example.techaudit20.data.remote.SyncRequest
import com.example.techaudit20.model.Equipo
import com.example.techaudit20.model.Laboratorio

class AuditRepository(
    private val laboratorioDao: LaboratorioDao,
    private val equipoDao: EquipoDao
) {

    fun obtenerLaboratorios() =
        laboratorioDao.obtenerLaboratorios()

    fun obtenerEquiposPorLaboratorio(laboratorioId: Int) =
        equipoDao.obtenerEquiposPorLaboratorio(laboratorioId)

    suspend fun insertarLaboratorio(laboratorio: Laboratorio) {
        laboratorioDao.insertar(laboratorio)
    }

    suspend fun actualizarLaboratorio(laboratorio: Laboratorio) {
        laboratorioDao.actualizar(laboratorio)
    }

    suspend fun eliminarLaboratorio(laboratorio: Laboratorio) {
        laboratorioDao.eliminar(laboratorio)
    }

    suspend fun insertarEquipo(equipo: Equipo) {
        equipoDao.insertar(equipo)
    }

    suspend fun actualizarEquipo(equipo: Equipo) {
        equipoDao.actualizar(equipo)
    }

    suspend fun eliminarEquipo(equipo: Equipo) {
        equipoDao.eliminar(equipo)
    }

    suspend fun sincronizar(): Result<String> {
        return try {
            val laboratorios = laboratorioDao.obtenerLaboratoriosParaSync()
            val equipos = equipoDao.obtenerTodosParaSync()

            val request = SyncRequest(laboratorios, equipos)
            val response = RetrofitClient.api.sincronizarDatos(request)

            if (response.isSuccessful) {
                Result.success("Sincronización exitosa")
            } else {
                Result.failure(Exception("Error al sincronizar"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}