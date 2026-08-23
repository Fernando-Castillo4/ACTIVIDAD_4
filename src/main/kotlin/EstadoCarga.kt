sealed class EstadoCarga {
    object Cargando : EstadoCarga()

    data class Exito(
        val producto: Producto
    ): EstadoCarga()

    data class Error(
        var message: String
    ): EstadoCarga()
}