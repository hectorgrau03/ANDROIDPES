package com.example.androidpes

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ajustarBarrasDelSistema()

        val botonRegistro = findViewById<Button>(R.id.botonRegistro)
        botonRegistro.setOnClickListener { view ->
            val intent = Intent(view.context, RegistroActivity::class.java)
            view.context.startActivity(intent)
        }

        val botonInicioSesion = findViewById<Button>(R.id.botonInicioSesion)
        botonInicioSesion.setOnClickListener { view ->
            val intent = Intent(view.context, InicioSesionActivity::class.java)
            view.context.startActivity(intent)
        }
    }
}
