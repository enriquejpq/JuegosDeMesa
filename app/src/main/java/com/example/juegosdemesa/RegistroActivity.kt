package com.example.juegosdemesa

import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthUserCollisionException

class RegistroActivity : AppCompatActivity() {

    lateinit var edtNombre: EditText
    lateinit var edtCorreo: EditText
    lateinit var edtContrasena: EditText
    lateinit var edtRepetir: EditText
    lateinit var rgTipoJuego: RadioGroup
    lateinit var chkTerminos: CheckBox

    lateinit var auth: FirebaseAuth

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

        auth = FirebaseAuth.getInstance()
    }

    fun irALogin(view: View) {
        finish()
    }

    fun crearCuenta(view: View) {
        val nombre = edtNombre.text.toString().trim()
        val correo = edtCorreo.text.toString().trim()
        val contrasena = edtContrasena.text.toString().trim()
        val repetir = edtRepetir.text.toString().trim()

        if (nombre.isEmpty()) {
            edtNombre.error = "Ingresa tu nombre"
            edtNombre.requestFocus()
            return
        }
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
        if (contrasena != repetir) {
            edtRepetir.error = "Las contraseñas no coinciden"
            edtRepetir.requestFocus()
            return
        }
        if (!chkTerminos.isChecked) {
            Toast.makeText(this, "Debes aceptar los términos y condiciones", Toast.LENGTH_SHORT)
                .show()
            return
        }

        val idElegido = rgTipoJuego.checkedRadioButtonId
        val rbElegido: RadioButton = findViewById(idElegido)
        val tipoJuego = rbElegido.text.toString()

        auth.createUserWithEmailAndPassword(correo, contrasena)
            .addOnCompleteListener(this) { tarea ->
                if (tarea.isSuccessful) {
                    auth.signOut()
                    Toast.makeText(this, "Cuenta creada, $nombre. Prefieres: $tipoJuego", Toast.LENGTH_LONG).show()
                    finish()
                } else if (tarea.exception is FirebaseAuthUserCollisionException) {
                    edtCorreo.error = "Este correo ya tiene una cuenta"
                    edtCorreo.requestFocus()
                } else {
                    Toast.makeText(this, "No se pudo crear la cuenta: ${tarea.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
    }
}