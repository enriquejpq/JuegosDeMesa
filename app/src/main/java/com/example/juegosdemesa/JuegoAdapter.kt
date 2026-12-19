package com.example.juegosdemesa

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

// El adaptador toma la lista de juegos y arma una fila (item_juego) por cada uno.
class JuegoAdapter(private val juegos: List<Juego>) :
    RecyclerView.Adapter<JuegoAdapter.JuegoViewHolder>() {

    // El ViewHolder guarda los componentes de UNA fila, buscados una sola vez.
    class JuegoViewHolder(vista: View) : RecyclerView.ViewHolder(vista) {
        val txtNombre: TextView = vista.findViewById(R.id.txtNombreItem)
        val txtInfo: TextView = vista.findViewById(R.id.txtInfoItem)
        val txtVeces: TextView = vista.findViewById(R.id.txtVecesItem)
        val btnSumar: Button = vista.findViewById(R.id.btnSumarItem)
    }

    // Crea una fila nueva a partir de item_juego.xml.
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JuegoViewHolder {
        val vista = LayoutInflater.from(parent.context).inflate(R.layout.item_juego, parent, false)
        return JuegoViewHolder(vista)
    }

    // Llena la fila número "position" con los datos de su juego.
    override fun onBindViewHolder(holder: JuegoViewHolder, position: Int) {
        val juego = juegos[position]

        holder.txtNombre.text = juego.nombre
        holder.txtInfo.text = "${juego.categoria} · ${juego.jugadores} jugadores · ${juego.duracion} min"
        holder.txtVeces.text = "Jugado ${juego.vecesJugado} veces"

        // Botón +1: suma una partida SOLO a este juego y muestra el número nuevo.
        holder.btnSumar.setOnClickListener {
            juego.vecesJugado = juego.vecesJugado + 1
            holder.txtVeces.text = "Jugado ${juego.vecesJugado} veces"

            val uid = FirebaseAuth.getInstance().currentUser!!.uid
            FirebaseFirestore.getInstance()
                .collection("usuarios").document(uid).collection("juegos")
                .document(juego.id)
                .update("vecesJugado", juego.vecesJugado)
        }

        // Tocar la fila completa: abre el Detalle con todos los datos de este juego.
        holder.itemView.setOnClickListener {
            val contexto = holder.itemView.context
            val intent = Intent(contexto, DetalleActivity::class.java)
            intent.putExtra("id", juego.id)
            intent.putExtra("nombre", juego.nombre)
            intent.putExtra("categoria", juego.categoria)
            intent.putExtra("jugadores", juego.jugadores)
            intent.putExtra("duracion", juego.duracion)
            intent.putExtra("notas", juego.notas)
            intent.putExtra("veces", juego.vecesJugado)
            contexto.startActivity(intent)
        }
    }

    // Cuántas filas tiene la lista.
    override fun getItemCount(): Int {
        return juegos.size
    }
}
