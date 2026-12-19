package com.example.juegosdemesa

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ListaActivity : AppCompatActivity() {

    lateinit var rvJuegos: RecyclerView
    lateinit var txtCantidad: TextView

    lateinit var auth: FirebaseAuth

    val juegos = mutableListOf<Juego>()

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

        rvJuegos = findViewById(R.id.rvJuegosLista)
        rvJuegos.layoutManager = LinearLayoutManager(this)

    }

    override fun onResume() {
        super.onResume()
        cargarJuegos()
    }

    fun cargarJuegos() {
        val uid = auth.currentUser!!.uid
        FirebaseFirestore.getInstance()
            .collection("usuarios").document(uid).collection("juegos")
            .orderBy("nombre")
            .get()
            .addOnCompleteListener { tarea ->
                if (tarea.isSuccessful) {
                    juegos.clear()
                    for (documento in tarea.result) {
                        val juego = Juego(
                            documento.id,
                            documento.getString("nombre") ?: "",
                            documento.getString("categoria") ?: "",
                            documento.getString("jugadores") ?: "",
                            (documento.getLong("duracion") ?: 0L).toInt(),
                            documento.getString("notas") ?: "",
                            (documento.getLong("vecesJugado") ?: 0L).toInt()
                        )
                        juegos.add(juego)
                    }
                    txtCantidad.text = "${juegos.size} juegos en tu colección"
                    rvJuegos.adapter = JuegoAdapter(juegos)
                } else {
                    Toast.makeText(this, "No se pudieron leer los juegos: ${tarea.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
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
