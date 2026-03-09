package com.example.techaudit20.ui.equipo

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.techaudit20.databinding.ItemEquipoBinding
import com.example.techaudit20.model.Equipo

class EquipoAdapter(
    private var lista: List<Equipo>,
    private val onClickEditar: (Equipo) -> Unit
) : RecyclerView.Adapter<EquipoAdapter.EquipoViewHolder>() {

    inner class EquipoViewHolder(val binding: ItemEquipoBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EquipoViewHolder {
        val binding = ItemEquipoBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return EquipoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EquipoViewHolder, position: Int) {
        val equipo = lista[position]
        holder.binding.txtNombreEquipo.text = equipo.nombre
        holder.binding.txtEstadoEquipo.text = "Estado: ${equipo.estado}"

        holder.itemView.setOnClickListener {
            onClickEditar(equipo)
        }
    }

    override fun getItemCount(): Int = lista.size

    fun actualizarLista(nuevaLista: List<Equipo>) {
        lista = nuevaLista
        notifyDataSetChanged()
    }

    fun obtenerEquipoEn(posicion: Int): Equipo = lista[posicion]
}