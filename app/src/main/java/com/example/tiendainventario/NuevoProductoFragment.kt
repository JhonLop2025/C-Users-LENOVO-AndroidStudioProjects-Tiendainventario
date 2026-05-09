package com.example.tiendainventario

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import java.io.FileOutputStream

class NuevoProductoFragment : Fragment(R.layout.fragment_nuevo_producto) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etNombre = view.findViewById<EditText>(R.id.etNombre)
        val etDescripcion = view.findViewById<EditText>(R.id.etDescripcion)
        val etPrecio = view.findViewById<EditText>(R.id.etPrecio)
        val btnGuardar = view.findViewById<Button>(R.id.btnGuardar)

        btnGuardar.setOnClickListener {

            val nombre = etNombre.text.toString()
            val descripcion = etDescripcion.text.toString()
            val precio = etPrecio.text.toString()

            if (nombre.isEmpty() || descripcion.isEmpty() || precio.isEmpty()) {
                Toast.makeText(requireContext(), "Llena todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val linea = "$nombre | $descripcion | Q$precio\n"

            val archivo = requireContext().openFileOutput("productos.txt", android.content.Context.MODE_APPEND)
            archivo.write(linea.toByteArray())
            archivo.close()

            Toast.makeText(requireContext(), "Producto guardado", Toast.LENGTH_SHORT).show()

            etNombre.text.clear()
            etDescripcion.text.clear()
            etPrecio.text.clear()
        }
    }
}