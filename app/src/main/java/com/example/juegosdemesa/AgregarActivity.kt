package com.example.juegosdemesa

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AgregarActivity : AppCompatActivity() {

    lateinit var edtNombreJuego: EditText
    lateinit var rgCategoria: RadioGroup

    lateinit var edtMinJugadores: EditText
    lateinit var edtMaxJugadores: EditText
    lateinit var edtDuracion: EditText
    lateinit var edtNotas: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_agregar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        edtNombreJuego = findViewById(R.id.edtNombreJuegoAgregar)
        rgCategoria = findViewById(R.id.rgCategoriaAgregar)
        edtMinJugadores = findViewById(R.id.edtMinJugadoresAgregar)
        edtMaxJugadores = findViewById(R.id.edtMaxJugadoresAgregar)
        edtDuracion = findViewById(R.id.edtDuracionAgregar)
        edtNotas = findViewById(R.id.edtNotasAgregar)
    }

    fun volver(view: View) {
        finish()
    }

    fun guardarJuego(view: View) {
        val nombre = edtNombreJuego.text.toString().trim()

        if (nombre.isEmpty()) {
            edtNombreJuego.error = "Ingresa el nombre del juego"
            edtNombreJuego.requestFocus()
            return
        }

        val rbElegido: RadioButton = findViewById(rgCategoria.checkedRadioButtonId)
        val categoria = rbElegido.text.toString()

        Toast.makeText(this, "Categoría: $categoria · Juego: $nombre", Toast.LENGTH_LONG).show()
    }
}