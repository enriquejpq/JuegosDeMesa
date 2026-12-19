package com.example.juegosdemesa

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch

class IaActivity : AppCompatActivity() {

    lateinit var edtPregunta: EditText
    lateinit var txtRespuesta: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ia)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        edtPregunta = findViewById(R.id.edtPreguntaIA)
        txtRespuesta = findViewById(R.id.txtRespuestaIA)
    }

    fun volver(view: View) {
        finish()

    }

    fun preguntarIA(view: View) {
        val pregunta = edtPregunta.text.toString().trim()

        if (pregunta.isEmpty()) {
            edtPregunta.error = "Escribe con quién vas a jugar"
            edtPregunta.requestFocus()
            return
        }

        txtRespuesta.text = getString(R.string.ia_leyendo)
        leerJuegos(pregunta)
    }

    // Lee los juegos de la cuenta en Firestore y arma un texto con una línea por juego.
    fun leerJuegos(pregunta: String) {
        val uid = FirebaseAuth.getInstance().currentUser!!.uid
        FirebaseFirestore.getInstance()
            .collection("usuarios").document(uid).collection("juegos")
            .get()
            .addOnCompleteListener { tarea ->
                if (!tarea.isSuccessful) {
                    txtRespuesta.text = getString(R.string.ia_error, tarea.exception?.message)
                    return@addOnCompleteListener
                }

                val documentos = tarea.result.documents
                if (documentos.isEmpty()) {
                    txtRespuesta.text = getString(R.string.ia_sin_juegos)
                    return@addOnCompleteListener
                }

                var listaJuegos = ""
                for (documento in documentos) {
                    val nombre = documento.getString("nombre")
                    val categoria = documento.getString("categoria")
                    val jugadores = documento.getString("jugadores")
                    val duracion = documento.getLong("duracion") ?: 0L
                    listaJuegos += "- $nombre: $categoria, $jugadores jugadores, $duracion minutos\n"
                }

                pedirRecomendacion(pregunta, listaJuegos)
            }
    }

    // Le pide a Gemini la recomendación usando solo los juegos de la lista.
    fun pedirRecomendacion(pregunta: String, listaJuegos: String) {
        txtRespuesta.text = getString(R.string.ia_pensando)
        val instruccion = getString(R.string.ia_instruccion, pregunta, listaJuegos)

        lifecycleScope.launch {
            try {
                val modelo = Firebase.ai(backend = GenerativeBackend.googleAI())
                    .generativeModel(getString(R.string.modelo_gemini))
                val respuesta = modelo.generateContent(instruccion)
                txtRespuesta.text = respuesta.text
            } catch (e: Exception) {
                txtRespuesta.text = getString(R.string.ia_error, e.message)
            }
        }
    }
}