package com.example.juegosdemesa

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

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

        txtRespuesta.text = "Para \"$pregunta\" te recomiendo:\n\n" + getString(R.string.ia_respuesta_ejemplo)
    }
}