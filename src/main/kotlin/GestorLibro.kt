package org.example
import kotlin.math.roundToInt
object GestorPrestamos {

    val librosPrestados = mutableListOf<Libro>()

    fun inicializarCatalogo(): List<Libro> {
        return listOf(
            LibroFisico("Introducción a la Psicología", "David G. Myers", 18990.0, 7),
            LibroFisico("Psicología del Desarrollo", "John Santrock", 15990.0, 7),
            LibroDigital("Cognición y Emoción", "Richard J. Davidson", 20990.0, 10, drm = false),
            LibroDigital("Psicología Social", "Elliot Aronson", 8990.0, 10, drm = true),
            LibroDigital("Neuropsicología Clínica", "Barbara A. Wilson", 14990.0, 10),
            LibroDigital("Psicología de la Personalidad", "Jerry M. Burger", 12990.0, 10),
            LibroDigital("Psicología Educativa", "Anita Woolfolk", 11990.0, 10),
            LibroFisico("Psicopatología", "James N. Butcher", 10990.0, 7)
        )
    }

    fun calcularMulta(diasRetraso: Int): Double = if (diasRetraso > 0) diasRetraso * 500.0 else 0.0

    private fun calcularDescuento(subtotal: Double, tipoUsuario: String): Double {
        return when(tipoUsuario) {
            "Estudiante" -> subtotal * 0.10
            "Docente" -> subtotal * 0.15
            else -> 0.0
        }
    }

    fun procesarPrestamo(libro: Libro, tipoUsuario: String) {
        println("Procesando préstamo...")
        Thread.sleep(2000)
        librosPrestados.add(libro)
        val subtotal = libro.costoFinal()
        val descuento = calcularDescuento(subtotal, tipoUsuario)
        val total = (subtotal - descuento).roundToInt()
        println("\nLibro prestado: ${libro.descripcion()}")
        println("Usuario: $tipoUsuario")
        println("Estado: En Préstamo")
        println("Subtotal: ${subtotal.roundToInt()} CLP")
        println("Descuento aplicado: ${descuento.roundToInt()} CLP")
        println("Total a pagar: $total CLP")
    }

    fun procesarDevolucion(libro: Libro, tipoUsuario: String, diasRetraso: Int) {
        println("Procesando devolución de '${libro.titulo}'...")
        Thread.sleep(2000)
        librosPrestados.remove(libro)
        val subtotal = libro.costoFinal()
        val descuento = calcularDescuento(subtotal, tipoUsuario)
        val multa = calcularMulta(diasRetraso)
        val total = (subtotal - descuento + multa).roundToInt()
        println("Devolución realizada exitosamente.")
        println("Subtotal: ${subtotal.roundToInt()} CLP")
        println("Descuento aplicado: ${descuento.roundToInt()} CLP")
        println("Multa por retraso: ${multa.roundToInt()} CLP")
        println("Total a pagar: $total CLP")
        println("Estado final: Devuelto")
    }
}
