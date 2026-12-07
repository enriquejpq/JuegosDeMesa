package com.example.juegosdemesa

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth

class ListaActivity : AppCompatActivity() {

    lateinit var rvJuegos: RecyclerView
    lateinit var txtCantidad: TextView

    lateinit var auth: FirebaseAuth

    val juegos = mutableListOf(
        Juego("Catan", "Estrategia", "3 a 4", 90, "Ideal para jugar en familia los domingos.", 12),
        Juego("Dixit", "Party", "3 a 8", 30, "Funciona muy bien con amigos que no juegan mucho.", 7),
        Juego("Uno", "Cartas", "2 a 10", 20, "Rápido de explicar, perfecto para empezar la tarde.", 25),
        Juego("Pandemic", "Cooperativo", "2 a 4", 45, "Todos ganan o pierden juntos contra el tablero.", 4),
        Juego("Carcassonne", "Estrategia", "2 a 5", 35, "Se arma el mapa con losetas en cada partida.", 9),
        Juego("Código Secreto", "Party", "4 a 8", 15, "Se juega en dos equipos con pistas de una palabra.", 6)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        auth = FirebaseAuth.getInstance()

        txtCantidad = findViewById(R.id.txtCantidadLista)
        txtCantidad.text = "${juegos.size} juegos en tu colección"

        rvJuegos = findViewById(R.id.rvJuegosLista)
        rvJuegos.layoutManager = LinearLayoutManager(this)
        rvJuegos.adapter = JuegoAdapter(juegos)
    }

    fun abrirAgregar(view: View) {
        startActivity(Intent(this, AgregarActivity::class.java))
    }

    fun abrirIA(view: View) {
        startActivity(Intent(this, IaActivity::class.java))
    }

    fun cerrarSesion(view: View) {
        auth.signOut()
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
