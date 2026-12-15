package com.example.androidpes

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputLayout

class InicioSesionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_inicio_sesion)
        ajustarBarrasDelSistema()

        findViewById<Button>(R.id.botonRegistro).setOnClickListener { view ->
            val intent = Intent(view.context, RegistroActivity::class.java)
            view.context.startActivity(intent)
            finish()
        }

        val correo = findViewById<TextInputLayout>(R.id.campoCorreo)
        val contrasena = findViewById<TextInputLayout>(R.id.campoContrasena)
        configurarFormulario(R.id.botonEntrar, correo, contrasena) {
            validarCredenciales(correo, contrasena)
        }
    }
}
