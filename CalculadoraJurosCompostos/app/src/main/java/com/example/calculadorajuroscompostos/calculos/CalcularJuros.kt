package com.example.calculadorajuroscompostos.calculos

import kotlin.math.pow

fun calcularTaxaComposta(tempo: Double, taxa: Double): Double {
    var taxaMatematica = (1 + taxa / 100).pow(tempo)
    return (taxaMatematica - 1) * 100
}

fun calcularMontante(capital: Double, juros: Double): Double {
    return capital * ((juros / 100) + 1)
}