package com.example.tiendainventario

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import java.io.BufferedReader
import java.io.InputStreamReader

class HistorialFragment : Fragment(R.layout.fragment_historial) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvHistorial = view.findViewById<TextView>(R.id.tvHistorial)

        try {
            val archivo = requireContext().openFileInput("productos.txt")
            val reader = BufferedReader(InputStreamReader(archivo))

            val texto = StringBuilder()

            reader.forEachLine {
                texto.append(it).append("\n")
            }

            reader.close()

            tvHistorial.text = texto.toString()

        } catch (e: Exception) {
            tvHistorial.text = "No hay productos aún"
        }
    }
}