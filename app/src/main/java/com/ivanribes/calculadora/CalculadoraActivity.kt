package com.ivanribes.calculadora

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.provider.MediaStore
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class CalculadoraActivity : AppCompatActivity() {

    var volOn = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculadora)
        enableEdgeToEdge()
        val btnSalir = findViewById<Button>(R.id.btnSalir)
        btnSalir.setOnClickListener {
            reproducirSonido(this, volOn)
            val intent = Intent(this, DespedidaActivity::class.java)
            startActivity(intent)


        }

        val btnHelp = findViewById<Button>(R.id.btnAyuda)
        btnHelp.setOnClickListener {
            reproducirSonido(this, volOn)
            AlertDialog.Builder(this)
                .setTitle("Ayuda")
                .setMessage("Vamos mal si no sabemos usar una calculadora 😅")
                .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
                .show()
        }

        val btnVol = findViewById<ImageButton>(R.id.btnVol)
        btnVol.setOnClickListener {
            volOn = !volOn

            if (volOn) {
                btnVol.setImageResource(R.drawable.volume_up)
            } else {
                btnVol.setImageResource(R.drawable.mute)
            }
        }
    }



    fun manejarBoton(view: View) {
        reproducirSonido(this, volOn)
    }
}
