package com.example.techaudit20.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.techaudit20.data.local.AppDatabase
import com.example.techaudit20.data.repository.AuditRepository
import com.example.techaudit20.model.Equipo
import com.example.techaudit20.model.Laboratorio
import kotlinx.coroutines.launch

class AuditViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AuditRepository
    val laboratorios: LiveData<List<Laboratorio>>

    private val _syncStatus = MutableLiveData<String>()
    val syncStatus: LiveData<String> = _syncStatus

    init {
        val db = AppDatabase.getDatabase(application)
        repository = AuditRepository(db.laboratorioDao(), db.equipoDao())
        laboratorios = repository.obtenerLaboratorios()
    }

    fun obtenerEquiposPorLaboratorio(laboratorioId: Int): LiveData<List<Equipo>> {
        return repository.obtenerEquiposPorLaboratorio(laboratorioId)
    }

    fun insertarLaboratorio(nombre: String, edificio: String) = viewModelScope.launch {
        repository.insertarLaboratorio(
            Laboratorio(nombre = nombre, edificio = edificio)
        )
    }

    fun insertarEquipo(nombre: String, estado: String, laboratorioId: Int) = viewModelScope.launch {
        repository.insertarEquipo(
            Equipo(nombre = nombre, estado = estado, laboratorioId = laboratorioId)
        )
    }

    fun actualizarEquipo(equipo: Equipo) = viewModelScope.launch {
        repository.actualizarEquipo(equipo)
    }

    fun eliminarEquipo(equipo: Equipo) = viewModelScope.launch {
        repository.eliminarEquipo(equipo)
    }

    fun sincronizar() = viewModelScope.launch {
        val resultado = repository.sincronizar()
        _syncStatus.value = resultado.getOrElse { it.message ?: "Error desconocido" }
    }
}