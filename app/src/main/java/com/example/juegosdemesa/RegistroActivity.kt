package com.example.juegosdemesa

import android.os.Bundle
import android.view.View
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RegistroActivity : AppCompatActivity() {

    lateinit var edtNombre: EditText
    lateinit var edtCorreo: EditText
    lateinit var edtContrasena: EditText
    lateinit var edtRepetir: EditText
    lateinit var rgTipoJuego: RadioGroup
    lateinit var chkTerminos: CheckBox

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registro)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        edtNombre = findViewById(R.id.edtNombreRegistro)
        edtCorreo = findViewById(R.id.edtCorreoRegistro)
        edtContrasena = findViewById(R.id.edtContrasenaRegistro)
        edtRepetir = findViewById(R.id.edtRepetirContrasenaRegistro)
        rgTipoJuego = findViewById(R.id.rgTipoJuegoRegistro)
        chkTerminos = findViewById(R.id.chkTerminosRegistro)

    }
    fun irALogin(view: View) {
        finish()
    }
}