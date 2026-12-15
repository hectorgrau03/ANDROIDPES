package com.example.androidpes

import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

internal fun AppCompatActivity.ajustarBarrasDelSistema() {
    val contenido = findViewById<View>(android.R.id.content)
    ViewCompat.setOnApplyWindowInsetsListener(contenido) { vista, insets ->
        val tipo = WindowInsetsCompat.Type.systemBars() or
            WindowInsetsCompat.Type.displayCutout() or WindowInsetsCompat.Type.ime()
        val bordes = insets.getInsets(tipo)
        vista.setPadding(bordes.left, bordes.top, bordes.right, bordes.bottom)
        insets
    }
}
