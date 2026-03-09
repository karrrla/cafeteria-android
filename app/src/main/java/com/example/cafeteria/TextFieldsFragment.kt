package com.example.cafeteria

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment

class TextFieldsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_text_fields, container, false)

        val etNombreCliente = view.findViewById<EditText>(R.id.etNombreCliente)
        val etPedido = view.findViewById<EditText>(R.id.etPedido)
        val btnConfirmarDatos = view.findViewById<Button>(R.id.btnConfirmarDatos)
        val tvResultadoPedido = view.findViewById<TextView>(R.id.tvResultadoPedido)

        btnConfirmarDatos.setOnClickListener {
            val nombre = etNombreCliente.text.toString()
            val pedido = etPedido.text.toString()

            tvResultadoPedido.text = "Cliente: $nombre\nPedido: $pedido"
        }

        return view
    }
}