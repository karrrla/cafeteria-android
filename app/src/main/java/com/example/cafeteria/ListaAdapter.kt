package com.example.cafeteria

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class ListaAdapter(private val bebidas: List<String>) :
    RecyclerView.Adapter<ListaAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvItem: TextView = itemView.findViewById(R.id.tvItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_lista, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val bebida = bebidas[position]
        holder.tvItem.text = bebida

        holder.itemView.setOnClickListener {
            Toast.makeText(
                holder.itemView.context,
                "Seleccionaste: $bebida",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun getItemCount(): Int = bebidas.size
}