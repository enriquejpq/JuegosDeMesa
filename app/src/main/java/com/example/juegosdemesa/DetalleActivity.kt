package com.example.juegosdemesa

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetalleActivity : AppCompatActivity() {

    lateinit var txtNombre: TextView
    lateinit var txtCategoria: TextView
    lateinit var txtJugadores: TextView
    lateinit var txtDuracion: TextView
    lateinit var txtVeces: TextView
    lateinit var txtNotas: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        txtNombre = findViewById(R.id.txtNombreDetalle)
        txtCategoria = findViewById(R.id.txtCategoriaDetalle)
        txtJugadores = findViewById(R.id.txtJugadoresDetalle)
        txtDuracion = findViewById(R.id.txtDuracionDetalle)
        txtVeces = findViewById(R.id.txtVecesDetalle)
        txtNotas = findViewById(R.id.txtNotasDetalle)

        val nombre = intent.getStringExtra("nombre")
        val categoria = intent.getStringExtra("categoria")
        val jugadores = intent.getStringExtra("jugadores")
        val duracion = intent.getIntExtra("duracion", 0)
        val notas = intent.getStringExtra("notas")
        val veces = intent.getIntExtra("veces", 0)

        txtNombre.text = nombre
        txtCategoria.text = categoria
        txtJugadores.text = "Jugadores: $jugadores"
        txtDuracion.text = "Duración: $duracion minutos"
        txtVeces.text = "Jugado $veces veces"
        txtNotas.text = notas
    }

    fun volver(view: View) {
        finish()
    }

    fun editarJuego(view: View) {
        Toast.makeText(this, "Editar estará disponible pronto", Toast.LENGTH_SHORT).show()
    }

    fun eliminarJuego(view: View) {
        Toast.makeText(this, "Eliminar estará disponible pronto", Toast.LENGTH_SHORT).show()
    }
}