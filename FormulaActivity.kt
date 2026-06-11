// Autor: Sebastian Pilier Mercedes - Matrícula: 2024-0132
// Activity que resuelve ecuaciones cuadráticas con la fórmula general

package com.sebastianpilier.appmatematicas

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.sqrt

class FormulaActivity : AppCompatActivity() {

    // Declarar las variables que conectan con el XML
    private lateinit var etA: EditText
    private lateinit var etB: EditText
    private lateinit var etC: EditText
    private lateinit var btnCalcular: Button
    private lateinit var llResultado: LinearLayout
    private lateinit var tvResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Asociar esta Activity con el layout activity_formula.xml
        setContentView(R.layout.activity_formula)

        // Conectar las variables con los elementos del XML
        etA         = findViewById(R.id.etA)
        etB         = findViewById(R.id.etB)
        etC         = findViewById(R.id.etC)
        btnCalcular = findViewById(R.id.btnCalcular)
        llResultado = findViewById(R.id.llResultado)
        tvResultado = findViewById(R.id.tvResultado)

        // Al presionar el botón, ejecutar la función calcular
        btnCalcular.setOnClickListener {
            calcular()
        }
    }

    // Función que aplica la fórmula general: x = (-b ± √(b²-4ac)) / (2a)
    private fun calcular() {
        val textoA = etA.text.toString()
        val textoB = etB.text.toString()
        val textoC = etC.text.toString()

        // Validar que los tres campos estén llenos
        if (textoA.isEmpty() || textoB.isEmpty() || textoC.isEmpty()) {
            Toast.makeText(this, "Completa los tres campos", Toast.LENGTH_SHORT).show()
            return
        }

        val a = textoA.toDouble()
        val b = textoB.toDouble()
        val c = textoC.toDouble()

        // A no puede ser cero porque dejaría de ser una ecuación cuadrática
        if (a == 0.0) {
            Toast.makeText(this, "El valor de A no puede ser cero", Toast.LENGTH_SHORT).show()
            return
        }

        // Calcular el discriminante: b² - 4ac
        val discriminante = b * b - 4 * a * c

        // Hacer visible la caja de resultados
        llResultado.visibility = View.VISIBLE

        // Evaluar el discriminante para determinar el tipo de resultado
        when {
            discriminante > 0 -> {
                // Dos raíces reales distintas
                val x1 = (-b + sqrt(discriminante)) / (2 * a)
                val x2 = (-b - sqrt(discriminante)) / (2 * a)
                tvResultado.text =
                    "Dos raíces reales:\n\nX₁ = ${"%.4f".format(x1)}\n\nX₂ = ${"%.4f".format(x2)}"
            }
            discriminante == 0.0 -> {
                // Una sola raíz doble
                val x = -b / (2 * a)
                tvResultado.text = "Raíz doble:\n\nX = ${"%.4f".format(x)}"
            }
            else -> {
                // Discriminante negativo: no existen raíces reales
                tvResultado.text =
                    "No tiene raíces reales\n(discriminante = ${"%.2f".format(discriminante)})"
            }
        }
    }
}