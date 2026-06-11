// Autor: Sebastian Pilier Mercedes - Matrícula: 2024-0132
// Activity principal: muestra la presentación del estudiante

package com.sebastianpilier.appmatematicas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Asociar esta Activity con el layout activity_main.xml
        setContentView(R.layout.activity_main)

        // Conectar los botones con sus IDs del XML
        val btnTabla = findViewById<Button>(R.id.btnTabla)
        val btnFormula = findViewById<Button>(R.id.btnFormula)

        // Al presionar el botón, abre TablaActivity
        btnTabla.setOnClickListener {
            val intent = Intent(this, TablaActivity::class.java)
            startActivity(intent)
        }

        // Al presionar el botón, abre FormulaActivity
        btnFormula.setOnClickListener {
            val intent = Intent(this, FormulaActivity::class.java)
            startActivity(intent)
        }
    }
}