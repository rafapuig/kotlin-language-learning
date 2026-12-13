package conventions.collections.belonging

import conventions.collections.belonging.contains

data class Point(val x: Int, val y: Int)

data class Rectangle(val upperLeft: conventions.collections.belonging.Point, val lowerRight: conventions.collections.belonging.Point)

operator fun conventions.collections.belonging.Rectangle.contains(p: conventions.collections.belonging.Point) =
    p.y in upperLeft.y..lowerRight.y && // Comprueba si y está en el rango
            p.x in upperLeft.x..lowerRight.x // y la coordenada x también está dentro de un rango


fun main() {
    val rectangle = _root_ide_package_.conventions.collections.belonging.Rectangle(
        _root_ide_package_.conventions.collections.belonging.Point(
            10,
            10
        ), _root_ide_package_.conventions.collections.belonging.Point(40, 50)
    )


    // Hacemos uso de la convención in como operador para comprobar si el punto pertenece al rectángulo
    println(_root_ide_package_.conventions.collections.belonging.Point(25, 25) contains rectangle)

    // El equivalente al uso de el operador in es la llamada al metodo contains
    println(rectangle.contains(_root_ide_package_.conventions.collections.belonging.Point(20, 30)))
}