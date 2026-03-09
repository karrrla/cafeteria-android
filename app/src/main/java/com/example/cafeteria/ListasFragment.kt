package com.example.cafeteria

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListasFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_listas, container, false)

        val recyclerBebidas = view.findViewById<RecyclerView>(R.id.recyclerBebidas)
        recyclerBebidas.layoutManager = LinearLayoutManager(requireContext())

        val listaBebidas = listOf(
            "Espresso",
            "Capuchino",
            "Latte",
            "Mocha",
            "Chocolate caliente",
            "Té chai",
            "Frappé de vainilla",
            "Frappé de moka"
        )

        recyclerBebidas.adapter = ListaAdapter(listaBebidas)

        return view
    }
}