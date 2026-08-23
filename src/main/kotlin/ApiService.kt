import kotlinx.coroutines.delay

class ApiService {
    suspend fun buscarProducto(id: Int): Producto?{
        println("Cosultando al servidor")

        delay(2000)

        val productos = listOf(
            Producto(1, "Teclado", 50000.0),
            Producto(2, "Mouse logi", 10000.0),
            Producto(3, "Notebook HP", 50000.0),
            Producto(4, "Monitor 27", 150000.0)
        )

        return productos.find{
            it.id == id
        }
    }
}