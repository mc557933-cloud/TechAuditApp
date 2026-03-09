package com.example.techaudit20.ui.laboratorio

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.techaudit20.databinding.ItemLaboratorioBinding
import com.example.techaudit20.model.Laboratorio

class LaboratorioAdapter(
    private var lista: List<Laboratorio>,
    private val onClick: (Laboratorio) -> Unit
) : RecyclerView.Adapter<LaboratorioAdapter.LaboratorioViewHolder>() {

    inner class LaboratorioViewHolder(val binding: ItemLaboratorioBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LaboratorioViewHolder {
        val binding = ItemLaboratorioBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return LaboratorioViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LaboratorioViewHolder, position: Int) {
        val laboratorio = lista[position]
        holder.binding.txtNombreLaboratorio.text = laboratorio.nombre
        holder.binding.txtEdificio.text = laboratorio.edificio

        holder.itemView.setOnClickListener {
            onClick(laboratorio)
        }
    }

    override fun getItemCount(): Int = lista.size

    fun actualizarLista(nuevaLista: List<Laboratorio>) {
        lista = nuevaLista
        notifyDataSetChanged()
    }
}