package com.example.poo

class CuentaBancaria(val titular: String) {
    // El saldo inicia en 0.0 y es 'var' porque cambiará su valor
    var saldo: Double = 0.0

    // Método para sumar dinero al saldo actual
    fun depositar(cantidad: Double) {
        saldo += cantidad
        println("Depósito de $cantidad realizado. Nuevo saldo de $titular: $saldo")
    }

    // Método para retirar dinero solo si hay fondos suficientes
    fun retirar(cantidad: Double) {
        if (cantidad <= saldo) {
            saldo -= cantidad
            println("Retiro exitoso de $cantidad. Saldo restante: $saldo")
        } else {
            // Mensaje de error si la cantidad a retirar supera el saldo
            println("Error: Fondos insuficientes para retirar $cantidad. Saldo actual: $saldo")
        }
    }


    // Método para imprimir el saldo actual del titular
    fun mostrarSaldo() {
        println("Saldo actual de $titular: $saldo")
    }
}

fun main() {
    // Prueba de la cuenta con los datos de la guía
    val cuenta = CuentaBancaria("Maria Garcia")

    cuenta.depositar(1000.0)
    cuenta.retirar(400.0)
    cuenta.retirar(800.0) // No debe permitirlo por falta de fondos
    cuenta.mostrarSaldo()
}
