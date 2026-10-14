package com.ivanribes.calculadora

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val btnEmpezar = findViewById<Button>(R.id.btnEmpezar)

        btnEmpezar.setOnClickListener {
            reproducirSonido(this, true)
            val intent = Intent(this, CalculadoraActivity::class.java)
            startActivity(intent)
        }
    }
    fun manejarBoton(view: View) {
        reproducirSonido(this, true)
    }
}