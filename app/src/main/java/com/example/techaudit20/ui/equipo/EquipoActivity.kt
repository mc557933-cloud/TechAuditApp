package com.example.techaudit20.ui.equipo

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.techaudit20.databinding.ActivityEquipoBinding
import com.example.techaudit20.model.Equipo
import com.example.techaudit20.viewmodel.AuditViewModel

class EquipoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEquipoBinding
    private lateinit var viewModel: AuditViewModel
    private lateinit var adapter: EquipoAdapter
    private var laboratorioId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityEquipoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(
            this,
            ViewModelProvider.AndroidViewModelFactory.getInstance(application)
        )[AuditViewModel::class.java]

        laboratorioId = intent.getIntExtra("laboratorioId", -1)
        val laboratorioNombre = intent.getStringExtra("laboratorioNombre") ?: "Equipos"
        title = laboratorioNombre

        adapter = EquipoAdapter(emptyList()) { equipo ->
            mostrarDialogoEditarEquipo(equipo)
        }

        binding.recyclerEquipos.layoutManager = LinearLayoutManager(this)
        binding.recyclerEquipos.adapter = adapter

        viewModel.obtenerEquiposPorLaboratorio(laboratorioId).observe(this) { lista ->
            adapter.actualizarLista(lista)
        }

        binding.btnAgregarEquipo.setOnClickListener {
            mostrarDialogoAgregarEquipo()
        }

        val swipe = object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val equipo = adapter.obtenerEquipoEn(viewHolder.adapterPosition)
                viewModel.eliminarEquipo(equipo)
                Toast.makeText(this@EquipoActivity, "Equipo eliminado", Toast.LENGTH_SHORT).show()
            }
        }

        ItemTouchHelper(swipe).attachToRecyclerView(binding.recyclerEquipos)
    }

    private fun mostrarDialogoAgregarEquipo() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 20, 50, 10)
        }

        val edtNombre = EditText(this).apply {
            hint = "Nombre del equipo"
        }

        val spinner = Spinner(this)
        val estados = arrayOf("Operativo", "Dañado", "Pendiente")
        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            estados
        )

        layout.addView(edtNombre)
        layout.addView(spinner)

        AlertDialog.Builder(this)
            .setTitle("Agregar Equipo")
            .setView(layout)
            .setPositiveButton("Guardar") { _, _ ->
                val nombre = edtNombre.text.toString().trim()
                val estado = spinner.selectedItem.toString()

                if (nombre.isEmpty()) {
                    Toast.makeText(this, "Ingrese el nombre", Toast.LENGTH_SHORT).show()
                } else {
                    viewModel.insertarEquipo(nombre, estado, laboratorioId)
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun mostrarDialogoEditarEquipo(equipo: Equipo) {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(50, 20, 50, 10)
        }

        val edtNombre = EditText(this).apply {
            hint = "Nombre del equipo"
            setText(equipo.nombre)
        }

        val spinner = Spinner(this)
        val estados = arrayOf("Operativo", "Dañado", "Pendiente")
        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            estados
        )
        spinner.setSelection(estados.indexOf(equipo.estado))

        layout.addView(edtNombre)
        layout.addView(spinner)

        AlertDialog.Builder(this)
            .setTitle("Editar Equipo")
            .setView(layout)
            .setPositiveButton("Actualizar") { _, _ ->
                val nombre = edtNombre.text.toString().trim()
                val estado = spinner.selectedItem.toString()

                if (nombre.isEmpty()) {
                    Toast.makeText(this, "Ingrese el nombre", Toast.LENGTH_SHORT).show()
                } else {
                    viewModel.actualizarEquipo(
                        equipo.copy(nombre = nombre, estado = estado)
                    )
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}