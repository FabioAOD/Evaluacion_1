package org.example
open class Libro(val titulo: String, val autor: String, val precioBase: Double) {
    open fun costoFinal(): Double = precioBase
    open fun descripcion(): String = "$titulo por $autor"
}

class LibroFisico(
    titulo: String,
    autor: String,
    precioBase: Double,
    val diasPrestamo: Int,
    val esReferencia: Boolean = false
) : Libro(titulo, autor, precioBase) {
    override fun descripcion(): String = "$titulo (Físico)"
}

class LibroDigital(
    titulo: String,
    autor: String,
    precioBase: Double,
    val diasPrestamo: Int,
    val drm: Boolean = false
) : Libro(titulo, autor, precioBase) {
    override fun descripcion(): String = "$titulo (Digital${if(drm) " con DRM" else " sin DRM"})"
}
