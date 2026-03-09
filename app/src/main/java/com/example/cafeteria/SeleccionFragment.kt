package com.example.cafeteria

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.CheckBox
import android.widget.RadioGroup
import android.widget.Switch
import android.widget.TextView
import androidx.fragment.app.Fragment

class SeleccionFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_seleccion, container, false)

        val checkCrema = view.findViewById<CheckBox>(R.id.checkCrema)
        val checkChocolate = view.findViewById<CheckBox>(R.id.checkChocolate)
        val radioGroupTamano = view.findViewById<RadioGroup>(R.id.radioGroupTamano)
        val switchDomicilio = view.findViewById<Switch>(R.id.switchDomicilio)
        val btnVerSeleccion = view.findViewById<Button>(R.id.btnVerSeleccion)
        val tvResultadoSeleccion = view.findViewById<TextView>(R.id.tvResultadoSeleccion)

        btnVerSeleccion.setOnClickListener {
            val extras = mutableListOf<String>()

            if (checkCrema.isChecked) extras.add("crema batida")
            if (checkChocolate.isChecked) extras.add("chocolate")

            val tamano = when (radioGroupTamano.checkedRadioButtonId) {
                R.id.rbChico -> "Chico"
                R.id.rbMediano -> "Mediano"
                R.id.rbGrande -> "Grande"
                else -> "Sin tamaño"
            }

            val domicilio = if (switchDomicilio.isChecked) "Sí" else "No"
            val textoExtras = if (extras.isEmpty()) "Sin extras" else extras.joinToString(", ")

            tvResultadoSeleccion.text =
                "Tamaño: $tamano\nExtras: $textoExtras\nEntrega a domicilio: $domicilio"
        }

        return view
    }
}