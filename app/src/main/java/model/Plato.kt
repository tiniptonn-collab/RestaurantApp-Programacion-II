package com.example.restaurantapp.model

class Plato(
    val nombre: String,
    val precio: Int,
    var cantidad: Int = 0
) {
    fun subtotal(): Int = precio * cantidad
}