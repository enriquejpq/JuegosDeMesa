package com.example.juegosdemesa

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    lateinit var edtCorreo: EditText
    lateinit var edtContrasena: EditText

    lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        auth = FirebaseAuth.getInstance()

        if (auth.currentUser != null) {
            startActivity(Intent(this, ListaActivity::class.java))
            finish()
            return
        }

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        edtCorreo = findViewById(R.id.edtCorreoLogin)
        edtContrasena = findViewById(R.id.edtContrasenaLogin)
    }

    fun ingresar(view: View) {
        val correo = edtCorreo.text.toString().trim()
        val contrasena = edtContrasena.text.toString()

        if (correo.isEmpty()) {
            edtCorreo.error = "Ingresa tu correo"
            edtCorreo.requestFocus()
            return
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            edtCorreo.error = "El correo no es válido"
            edtCorreo.requestFocus()
            return
        }
        if (contrasena.length < 6) {
            edtContrasena.error = "La contraseña debe tener al menos 6 caracteres"
            edtContrasena.requestFocus()
            return
        }

        auth.signInWithEmailAndPassword(correo, contrasena)
            .addOnCompleteListener(this) { tarea ->
                if (tarea.isSuccessful) {
                    Toast.makeText(this, "¡Bienvenido/a, $correo!", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this, ListaActivity::class.java))
                    finish()
                } else {
                    Toast.makeText(this, "Correo o contraseña incorrectos", Toast.LENGTH_LONG).show()
                }
            }
    }

    fun irARegistro(view: View) {
        startActivity(Intent(this, RegistroActivity::class.java))
    }
}