package com.example.tiendainventario

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.android.material.floatingactionbutton.FloatingActionButton
import androidx.navigation.Navigation
import java.io.BufferedReader
import java.io.InputStreamReader

class InicioFragment : Fragment(R.layout.fragment_inicio) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvInicio = view.findViewById<TextView>(R.id.tvInicio)

        // ✅ BOTÓN FLOTANTE (ESTO TE FALTABA)
        val fab = view.findViewById<FloatingActionButton>(R.id.fabAgregar)

        fab.setOnClickListener {
            Navigation.findNavController(view)
                .navigate(R.id.nuevoProductoFragment)
        }

        // ✅ CARGAR PRODUCTOS
        try {
            val archivo = requireContext().openFileInput("productos.txt")
            val reader = BufferedReader(InputStreamReader(archivo))

            val texto = StringBuilder()

            reader.forEachLine {
                texto.append("• ").append(it).append("\n\n")
            }

            reader.close()

            tvInicio.text = texto.toString()

        } catch (e: Exception) {
            tvInicio.text = "No hay productos aún"
        }
    }
}