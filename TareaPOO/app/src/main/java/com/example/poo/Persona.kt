package com.example.poo

// Definición de la clase Persona con sus propiedades
class Persona(val nombre: String, val edad: Int, val ciudad: String) {

    // Método para imprimir el saludo
    fun saludar() {
        println("Hola, me llamo $nombre y tengo $edad años.")
    }

    // Método que verifica si es mayor de edad (18 años o más)
    fun esMayorDeEdad(): Boolean {
        return edad >= 18
    }
}
fun main(){
    // Creación de las dos instancias solicitadas
    val persona1 = Persona("Ana", 20, "Guadalajara")
    val persona2 = Persona("Luis", 15, "León")

    // Ejecución de métodos para Persona 1
    persona1.saludar()
    println("${persona1.nombre} es mayor de edad: ${persona1.esMayorDeEdad()}")

    // Ejecución de métodos para Persona 2
    persona2.saludar()
    println("${persona2.nombre} es mayor de edad: ${persona2.esMayorDeEdad()}")
}

