package com.example.cafeteria

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.fragment.app.Fragment

class InformacionFragment : Fragment() {

    private var progreso = 25

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_informacion, container, false)

        val progressPedido = view.findViewById<ProgressBar>(R.id.progressPedido)
        val btnActualizarEstado = view.findViewById<Button>(R.id.btnActualizarEstado)
        val tvEstadoPedido = view.findViewById<TextView>(R.id.tvEstadoPedido)

        btnActualizarEstado.setOnClickListener {
            progreso += 25

            if (progreso > 100) {
                progreso = 25
            }

            progressPedido.progress = progreso

            tvEstadoPedido.text = when (progreso) {
                25 -> "Pedido recibido"
                50 -> "Preparando bebida"
                75 -> "Empaquetando pedido"
                100 -> "Pedido listo para entregar"
                else -> "Estado del pedido"
            }
        }

        return view
    }
}