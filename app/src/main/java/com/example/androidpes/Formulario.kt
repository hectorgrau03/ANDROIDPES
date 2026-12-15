package com.example.androidpes

import android.util.Patterns
import android.view.inputmethod.EditorInfo
import android.widget.Button
import android.widget.ImageButton
import androidx.annotation.IdRes
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.core.widget.doAfterTextChanged
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.textfield.TextInputLayout

internal val TextInputLayout.valor: String
    get() = requireNotNull(editText).text.toString()

internal fun AppCompatActivity.validarCredenciales(
    correo: TextInputLayout,
    contrasena: TextInputLayout
) {
    val correoValido = Patterns.EMAIL_ADDRESS.matcher(correo.valor.trim()).matches()
    correo.error = if (correoValido) null else getString(R.string.error_correo)
    contrasena.error = if (contrasena.valor.isBlank()) getString(R.string.error_contrasena) else null
}

internal fun AppCompatActivity.configurarFormulario(
    @IdRes idBoton: Int,
    vararg campos: TextInputLayout,
    validar: () -> Unit
) {
    findViewById<ImageButton>(R.id.botonVolver).setOnClickListener { finish() }
    campos.forEach { campo ->
        campo.editText?.doAfterTextChanged { campo.error = null }
    }

    val boton = findViewById<Button>(idBoton)
    campos.last().editText?.setOnEditorActionListener { _, accion, _ ->
        accion == EditorInfo.IME_ACTION_DONE && boton.performClick()
    }
    boton.setOnClickListener {
        WindowInsetsControllerCompat(window, boton).hide(WindowInsetsCompat.Type.ime())
        validar()
        val primerError = campos.firstOrNull { it.error != null }
        if (primerError != null) {
            primerError.editText?.requestFocus()
        } else {
            Snackbar.make(boton, R.string.datos_validados, Snackbar.LENGTH_LONG).show()
        }
    }
}
