package com.example.restaurantapp.model

class Mesa(private val platos: List<Plato>) {
    fun totalSinPropina(): Int = platos.sumOf { it.subtotal()}
    fun propina10(): Int = (totalSinPropina() * 0.10).toInt()
    fun totalConPropina(): Int = totalSinPropina() + propina10()
}