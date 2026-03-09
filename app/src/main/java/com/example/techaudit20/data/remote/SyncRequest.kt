package com.example.techaudit20.data.remote

import com.example.techaudit20.model.Equipo
import com.example.techaudit20.model.Laboratorio

data class SyncRequest(
    val laboratorios: List<Laboratorio>,
    val equipos: List<Equipo>
)