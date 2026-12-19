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
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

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
        val minJugadores = edtMinJugadores.text.toString().trim().toIntOrNull()
        val maxJugadores = edtMaxJugadores.text.toString().trim().toIntOrNull()
        val duracion = edtDuracion.text.toString().trim().toIntOrNull()
        val notas = edtNotas.text.toString().trim()

        if (nombre.isEmpty()) {
            edtNombreJuego.error = "Ingresa el nombre del juego"
            edtNombreJuego.requestFocus()
            return
        }
        if (minJugadores == null || minJugadores < 1) {
            edtMinJugadores.error = "Ingresa un número de jugadores válido"
            edtMinJugadores.requestFocus()
            return
        }
        if (maxJugadores == null || maxJugadores < minJugadores) {
            edtMaxJugadores.error = "Ingresa un número igual o mayor que el mínimo"
            edtMaxJugadores.requestFocus()
            return
        }
        if (duracion == null || duracion < 1) {
            edtDuracion.error = "Ingresa la duración en minutos"
            edtDuracion.requestFocus()
            return
        }
        if (notas.isEmpty()) {
            edtNotas.error = "Escribe una nota sobre el juego"
            edtNotas.requestFocus()
            return
        }

        val rbElegido: RadioButton = findViewById(rgCategoria.checkedRadioButtonId)
        val categoria = rbElegido.text.toString()

        val datos = hashMapOf(
            "nombre" to nombre,
            "categoria" to categoria,
            "jugadores" to "$minJugadores a $maxJugadores",
            "duracion" to duracion,
            "notas" to notas,
            "vecesJugado" to 0
        )

        val uid = FirebaseAuth.getInstance().currentUser!!.uid
        FirebaseFirestore.getInstance()
            .collection("usuarios").document(uid).collection("juegos")
            .add(datos)
            .addOnCompleteListener { tarea ->
                if (tarea.isSuccessful) {
                    Toast.makeText(this, "Juego guardado", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, "No se pudo guardar: ${tarea.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
    }
}