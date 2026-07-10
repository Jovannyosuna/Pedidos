package com.tuapellido.sistemapedidos

enum class EstatusPedido { PENDIENTE, ENVIADO, ENTREGADO, CANCELADO }
enum class CategoriaProducto { ELECTRONICA, ROPA, HOGAR, LIBROS }

data class Cliente(
    val id: Int,
    val nombre: String,
    val email: String
)

data class Producto(
    val id: Int,
    val nombre: String,
    val precio: Double,
    val categoria: CategoriaProducto
)

data class LineaPedido(
    val producto: Producto,
    val cantidad: Int
) {
    val totalLinea: Double get() = producto.precio * cantidad
}

data class Pedido(
    val id: Int,
    val cliente: Cliente,
    val items: List<LineaPedido>, // Lista inmutable
    val estatus: EstatusPedido
) {
    val montoTotal: Double get() = items.sumOf { it.totalLinea }
}

fun main() {
    //Clientes
    val cliente1 = Cliente(1, "Alan Turing", "alan@turing.com")
    val cliente2 = Cliente(2, "Grace Hopper", "grace@hopper.com")
    val cliente3 = Cliente(3, "Ada Lovelace", "ada@lovelace.com")

    //Productos
    val laptop = Producto(101, "Laptop Pro", 1200.0, CategoriaProducto.ELECTRONICA)
    val mouse = Producto(102, "Mouse Inalámbrico", 25.0, CategoriaProducto.ELECTRONICA)
    val playera = Producto(103, "Playera Minimalista", 15.0, CategoriaProducto.ROPA)
    val termo = Producto(104, "Termo Acero Inoxidable", 30.0, CategoriaProducto.HOGAR)
    val libroKotlin = Producto(105, "Kotlin in Action", 45.0, CategoriaProducto.LIBROS)

    val todosLosProductos = listOf(laptop, mouse, playera, termo, libroKotlin)

    // 3. Pedidos
    val pedidos = listOf(
        Pedido(
            id = 1001,
            cliente = cliente1,
            items = listOf(LineaPedido(laptop, 1), LineaPedido(mouse, 2)),
            estatus = EstatusPedido.ENTREGADO
        ),
        Pedido(
            id = 1002,
            cliente = cliente2,
            items = listOf(LineaPedido(playera, 3), LineaPedido(termo, 1)),
            estatus = EstatusPedido.PENDIENTE
        ),
        Pedido(
            id = 1003,
            cliente = cliente3,
            items = listOf(LineaPedido(libroKotlin, 2), LineaPedido(mouse, 1)),
            estatus = EstatusPedido.ENTREGADO
        ),
        Pedido(
            id = 1004,
            cliente = cliente1,
            items = listOf(LineaPedido(termo, 2)),
            estatus = EstatusPedido.CANCELADO
        )
    )
    println("=== 1. Mostrar todos los pedidos registrados ===")
    pedidos.forEach { println("Pedido #${it.id} - Cliente: ${it.cliente.nombre} - Total: \$${it.montoTotal} - [${it.estatus}]") }

    println("\n=== 2. Mostrar todos los productos disponibles ===")
    todosLosProductos.forEach { println("${it.nombre} (${it.categoria}): \$${it.precio}") }

    println("\n=== 3. Filtrar pedidos por estatus (Ej: ENTREGADO) ===")
    val pedidosEntregados = pedidos.filter { it.estatus == EstatusPedido.ENTREGADO }
    pedidosEntregados.forEach { println("Pedido #${it.id} entregado a ${it.cliente.nombre}") }

    println("\n=== 4. Filtrar productos por categoría (Ej: ELECTRONICA) ===")
    val electronica = todosLosProductos.filter { it.categoria == CategoriaProducto.ELECTRONICA }
    electronica.forEach { println("- ${it.nombre}") }

    println("\n=== 5. Buscar productos por nombre (Ej: 'Kotlin') ===")
    val productosFiltrados = todosLosProductos.filter { it.nombre.contains("Kotlin", ignoreCase = true) }
    productosFiltrados.forEach { println("Encontrado: ${it.nombre} - \$${it.precio}") }

    println("\n=== 6. Ordenar productos por precio de menor a mayor ===")
    val productosOrdenados = todosLosProductos.sortedBy { it.precio }
    productosOrdenados.forEach { println("\$${it.precio} -> ${it.nombre}") }

    println("\n=== 7. Ordenar pedidos por monto total ===")
    val pedidosOrdenados = pedidos.sortedBy { it.montoTotal }
    pedidosOrdenados.forEach { println("Pedido #${it.id}: \$${it.montoTotal}") }

    println("\n=== 8. Calcular el total vendido considerando solo pedidos entregados ===")
    val totalVendidoEntregados = pedidos
        .filter { it.estatus == EstatusPedido.ENTREGADO }
        .sumOf { it.montoTotal }
    println("Total recaudado de pedidos entregados: \$${totalVendidoEntregados}")

    println("\n=== 9. Calcular cuántos pedidos existen por estatus ===")
    val conteoPorEstatus = pedidos.groupBy { it.estatus }.mapValues { it.value.size }
    conteoPorEstatus.forEach { (estatus, cantidad) -> println("$estatus: $cantidad") }

    println("\n=== 10. Mostrar los productos con precio mayor a una cantidad definida (\$40) ===")
    val umbralPrecio = 40.0
    todosLosProductos.filter { it.precio > umbralPrecio }
        .forEach { println("${it.nombre} cuesta \$${it.precio} (Mayor a \$$umbralPrecio)") }

    println("\n=== 11. Mostrar el cliente asociado a cada pedido ===")
    pedidos.forEach { println("El pedido #${it.id} pertenece a: ${it.cliente.nombre} (${it.cliente.email})") }

    println("\n=== 12. Generar una lista resumida con el nombre del cliente, total del pedido y estatus ===")
    val listaResumida = pedidos.map {
        "Cliente: ${it.cliente.nombre} | Total: \$${it.montoTotal} | Estado: ${it.estatus}"
    }
    listaResumida.forEach { println(it) }
}