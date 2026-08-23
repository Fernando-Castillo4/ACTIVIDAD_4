import kotlinx.coroutines.*


fun main() = runBlocking {
    println("=== TECHSTORE ===")

    val AS = ApiService()

    val idBuscado = 1

    println("Cargando producto...")

    val producto = AS.buscarProducto(idBuscado)

    delay(2000)
    if (producto != null){
        println("Producto encontrado: ${producto.nombre}")
        println("Precio $${producto.precio}")
    }else{
        println("Error: Producto no encontrado")
    }

}