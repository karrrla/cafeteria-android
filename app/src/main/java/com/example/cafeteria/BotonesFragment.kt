package com.example.cafeteria

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.Toast
import androidx.fragment.app.Fragment

class BotonesFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_botones, container, false)

        val btnPedirCafe = view.findViewById<Button>(R.id.btnPedirCafe)
        val btnVerPromo = view.findViewById<Button>(R.id.btnVerPromo)
        val btnImagenCafe = view.findViewById<ImageButton>(R.id.btnImagenCafe)

        btnPedirCafe.setOnClickListener {
            Toast.makeText(requireContext(), "Tu café está en preparación", Toast.LENGTH_SHORT).show()
        }

        btnVerPromo.setOnClickListener {
            Toast.makeText(requireContext(), "Promoción: 2x1 en capuchino", Toast.LENGTH_SHORT).show()
        }

        btnImagenCafe.setOnClickListener {
            Toast.makeText(requireContext(), "Presionaste el botón de imagen", Toast.LENGTH_SHORT).show()
        }

        return view
    }
}