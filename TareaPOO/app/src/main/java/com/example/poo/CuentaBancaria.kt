package com.example.poo

class CuentaBancaria(val titular: String) {

    var saldo: Double = 0.0


    fun depositar(cantidad: Double) {
        saldo += cantidad
        println("Depósito de $cantidad realizado. Nuevo saldo de $titular: $saldo")
    }


    fun retirar(cantidad: Double) {
        if (cantidad <= saldo) {
            saldo -= cantidad
            println("Retiro exitoso de $cantidad. Saldo restante: $saldo")
        } else {

            println("Error: Fondos insuficientes para retirar $cantidad. Saldo actual: $saldo")
        }
    }



    fun mostrarSaldo() {
        println("Saldo actual de $titular: $saldo")
    }
}

fun main() {

    val cuenta = CuentaBancaria("Maria Garcia")

    cuenta.depositar(1000.0)
    cuenta.retirar(400.0)
    cuenta.retirar(800.0)
    cuenta.mostrarSaldo()
}
