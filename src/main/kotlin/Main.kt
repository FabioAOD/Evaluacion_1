package org.example
import kotlin.math.roundToInt
fun main() {
    println("Bienvenido a BookSmart ")

    val catalogo = GestorPrestamos.inicializarCatalogo()

    while(true) {
        println("\n=== Menú Principal ===")
        println("1) Ver catálogo")
        println("2) Prestar un libro")
        println("3) Devolver un libro")
        println("4) Salir")
        print("Selecciona una opción: ")

        when(readLine()?.toIntOrNull()) {
            1 -> {
                println("\nCatálogo de libros:")
                catalogo.forEachIndexed { i, libro ->
                    println("${i+1}) ${libro.descripcion()} - ${libro.precioBase.roundToInt()} CLP")
                }
            }
            2 -> {
                println("\nCatálogo de libros disponibles para préstamo:")
                catalogo.forEachIndexed { i, libro ->
                    println("${i+1}) ${libro.descripcion()} - ${libro.precioBase.roundToInt()} CLP")
                }
                print("Número del libro a prestar: ")
                val index = readLine()?.toIntOrNull()?.minus(1)
                if(index != null && index in catalogo.indices) {
                    println("Tipos de usuario:")
                    println("1) Estudiante (10% descuento)")
                    println("2) Docente (15% descuento)")
                    println("3) Externo (0% descuento)")
                    print("Tipo de usuario: ")
                    val tipo = when(readLine()?.toIntOrNull()) {
                        1 -> "Estudiante"
                        2 -> "Docente"
                        else -> "Externo"
                    }
                    GestorPrestamos.procesarPrestamo(catalogo[index], tipo)
                } else println("Opción inválida")
            }
            3 -> {
                if(GestorPrestamos.librosPrestados.isEmpty()) {
                    println("No hay libros prestados actualmente.")
                } else {
                    println("\nLibros actualmente prestados:")
                    GestorPrestamos.librosPrestados.forEachIndexed { i, libro ->
                        println("${i+1}) ${libro.descripcion()} - ${libro.costoFinal().roundToInt()} CLP")
                    }
                    print("Número del libro a devolver: ")
                    val index = readLine()?.toIntOrNull()?.minus(1)
                    if(index != null && index in GestorPrestamos.librosPrestados.indices) {
                        println("Tipos de usuario:")
                        println("1) Estudiante (10% descuento)")
                        println("2) Docente (15% descuento)")
                        println("3) Externo (0% descuento)")
                        print("Tipo de usuario: ")
                        val tipo = when(readLine()?.toIntOrNull()) {
                            1 -> "Estudiante"
                            2 -> "Docente"
                            else -> "Externo"
                        }
                        print("Días de retraso: ")
                        val dias = readLine()?.toIntOrNull() ?: 0
                        GestorPrestamos.procesarDevolucion(GestorPrestamos.librosPrestados[index], tipo, dias)
                    } else println("Opción inválida")
                }
            }
            4 -> {
                println("¡Hasta luego!")
                return
            }
            else -> println("Opción inválida")
        }
    }
}
