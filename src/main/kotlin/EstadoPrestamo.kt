package org.example

sealed class EstadoPrestamo {
    object Pendiente : EstadoPrestamo() {
        override fun toString() = "Pendiente"
    }
    object EnPrestamo : EstadoPrestamo() {
        override fun toString() = "En Préstamo"
    }
    object Devuelto : EstadoPrestamo() {
        override fun toString() = "Devuelto"
    }
    data class Error(val mensaje: String) : EstadoPrestamo() {
        override fun toString() = "Error: $mensaje"
    }
}
