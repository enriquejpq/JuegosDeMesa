package com.example.juegosdemesa

data class Juego(
    val id: String,
    val nombre: String,
    val categoria: String,
    val jugadores: String,
    val duracion: Int,
    val notas: String,
    var vecesJugado: Int
)