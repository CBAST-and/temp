// Autor: Sebastian Pilier Mercedes - Matrícula: 2024-0132
// Activity que genera y muestra la tabla de multiplicar del 1 al 14

package com.sebastianpilier.appmatematicas

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class TablaActivity : AppCompatActivity() {

    // Declarar las variables que conectan con el XML
    private lateinit var etNumero: EditText
    private lateinit var btnCalcular: Button
    private lateinit var llTabla: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Asociar esta Activity con el layout activity_tabla.xml
        setContentView(R.layout.activity_tabla)

        // Conectar las variables con los elementos del XML
        etNumero    = findViewById(R.id.etNumero)
        btnCalcular = findViewById(R.id.btnCalcular)
        llTabla     = findViewById(R.id.llTabla)

        // Al presionar el botón, ejecutar la función generarTabla
        btnCalcular.setOnClickListener {
            val texto = etNumero.text.toString()

            // Validar que el campo no esté vacío
            if (texto.isEmpty()) {
                Toast.makeText(this, "Ingresa un número", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val numero = texto.toInt()
            generarTabla(numero)
        }
    }

    // Función que genera las filas de la tabla del 1 al 14
    private fun generarTabla(numero: Int) {
        // Limpiar filas anteriores por si el usuario calcula otra vez
        llTabla.removeAllViews()

        for (i in 1..14) {
            // Crear una fila horizontal para cada multiplicación
            val fila = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                setPadding(24, 16, 24, 16)
                // Alternar colores para que sea más fácil de leer
                setBackgroundColor(
                    if (i % 2 == 0) Color.parseColor("#E8E6F7")
                    else Color.WHITE
                )
            }

            // Texto de la operación: "5 × 3"
            val tvOperacion = TextView(this).apply {
                text = "$numero × $i"
                textSize = 16f
                setTextColor(Color.parseColor("#333333"))
                layoutParams = LinearLayout.LayoutParams(
                    0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f
                )
            }

            // Texto del resultado: "= 15"
            val tvResultado = TextView(this).apply {
                text = "= ${numero * i}"
                textSize = 16f
                setTextColor(Color.parseColor("#534AB7"))
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            }

            // Agregar ambos textos a la fila
            fila.addView(tvOperacion)
            fila.addView(tvResultado)

            // Agregar la fila al contenedor de la tabla
            llTabla.addView(fila)
        }
    }
}