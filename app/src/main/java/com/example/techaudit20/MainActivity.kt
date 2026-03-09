package com.example.techaudit20

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.techaudit20.databinding.ActivityMainBinding
import com.example.techaudit20.ui.equipo.EquipoActivity
import com.example.techaudit20.ui.laboratorio.LaboratorioAdapter
import com.example.techaudit20.viewmodel.AuditViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: AuditViewModel
    private lateinit var adapter: LaboratorioAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(
            this,
            ViewModelProvider.AndroidViewModelFactory.getInstance(application)
        )[AuditViewModel::class.java]

        adapter = LaboratorioAdapter(emptyList()) { laboratorio ->
            val intent = Intent(this, EquipoActivity::class.java)
            intent.putExtra("laboratorioId", laboratorio.id)
            intent.putExtra("laboratorioNombre", laboratorio.nombre)
            startActivity(intent)
        }

        binding.recyclerLaboratorios.layoutManager = LinearLayoutManager(this)
        binding.recyclerLaboratorios.adapter = adapter

        viewModel.laboratorios.observe(this) { lista ->
            adapter.actualizarLista(lista)
        }

        viewModel.syncStatus.observe(this) { mensaje ->
            Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
        }

        binding.btnAgregarLaboratorio.setOnClickListener {
            mostrarDialogoAgregarLaboratorio()
        }

        binding.btnSincronizar.setOnClickListener {
            viewModel.sincronizar()
        }
    }

    private fun mostrarDialogoAgregarLaboratorio() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 20, 50, 10)
        }

        val edtNombre = EditText(this).apply {
            hint = "Nombre del laboratorio"
        }

        val edtEdificio = EditText(this).apply {
            hint = "Edificio"
        }

        layout.addView(edtNombre)
        layout.addView(edtEdificio)

        AlertDialog.Builder(this)
            .setTitle("Agregar Laboratorio")
            .setView(layout)
            .setPositiveButton("Guardar") { _, _ ->
                val nombre = edtNombre.text.toString().trim()
                val edificio = edtEdificio.text.toString().trim()

                if (nombre.isEmpty() || edificio.isEmpty()) {
                    Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show()
                } else {
                    viewModel.insertarLaboratorio(nombre, edificio)
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}