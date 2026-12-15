package com.example.androidpes

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputLayout

class RegistroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registro)
        ajustarBarrasDelSistema()

        findViewById<Button>(R.id.botonInicioSesion).setOnClickListener { view ->
            val intent = Intent(view.context, InicioSesionActivity::class.java)
            view.context.startActivity(intent)
            finish()
        }

        val nombre = findViewById<TextInputLayout>(R.id.campoNombre)
        val correo = findViewById<TextInputLayout>(R.id.campoCorreo)
        val contrasena = findViewById<TextInputLayout>(R.id.campoContrasena)
        val confirmacion = findViewById<TextInputLayout>(R.id.campoConfirmacion)
        configurarFormulario(R.id.botonCrearCuenta, nombre, correo, contrasena, confirmacion) {
            nombre.error = if (nombre.valor.isBlank()) getString(R.string.error_nombre) else null
            validarCredenciales(correo, contrasena)
            confirmacion.error = when {
                confirmacion.valor.isBlank() -> getString(R.string.error_falta_confirmacion)
                confirmacion.valor != contrasena.valor -> getString(R.string.error_confirmacion)
                else -> null
            }
        }
    }
}
