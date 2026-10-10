package com.ivanribes.calculadora

import android.content.Context
import android.media.MediaPlayer

fun reproducirSonido(contexto: Context, volumenActivado: Boolean) {
    if (volumenActivado) {
        val sonido = MediaPlayer.create(contexto, R.raw.pop_sound)
        sonido.start()
    }
}
open class Utility {

}