package com.example.juegosdemesa

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ListaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun abrirAgregar(view: View) {
        startActivity(Intent(this, AgregarActivity::class.java))
    }

    fun abrirIA(view: View) {
        startActivity(Intent(this, IaActivity::class.java))
    }

    fun cerrarSesion(view: View) {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    fun verJuego1(view: View) {
        val intent = Intent(this, DetalleActivity::class.java)
        intent.putExtra("nombre", "Catan")
        intent.putExtra("categoria", "Estrategia")
        intent.putExtra("jugadores", "3 a 4")
        intent.putExtra("duracion", 90)
        intent.putExtra("notas", "Ideal para jugar en familia los domingos.")
        intent.putExtra("veces", 12)
        startActivity(intent)
    }

    fun verJuego2(view: View) {
        val intent = Intent(this, DetalleActivity::class.java)
        intent.putExtra("nombre", "Dixit")
        intent.putExtra("categoria", "Party")
        intent.putExtra("jugadores", "3 a 8")
        intent.putExtra("duracion", 30)
        intent.putExtra("notas", "Funciona muy bien con amigos que no juegan mucho.")
        intent.putExtra("veces", 7)
        startActivity(intent)
    }

    fun verJuego3(view: View) {
        val intent = Intent(this, DetalleActivity::class.java)
        intent.putExtra("nombre", "Uno")
        intent.putExtra("categoria", "Cartas")
        intent.putExtra("jugadores", "2 a 10")
        intent.putExtra("duracion", 20)
        intent.putExtra("notas", "Rápido de explicar, perfecto para empezar la tarde.")
        intent.putExtra("veces", 25)
        startActivity(intent)
    }
}