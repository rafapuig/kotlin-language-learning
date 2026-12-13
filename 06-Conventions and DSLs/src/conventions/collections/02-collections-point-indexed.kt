package conventions.collections

import conventions.collections.get

class Point(var x: Int, var y: Int)

operator fun conventions.collections.Point.get(index: Int) = when(index) {
    0 -> x
    1 -> y
    else -> throw IndexOutOfBoundsException("Indice $index de coordenadas inválido")
}

operator fun conventions.collections.Point.set(index: Int, value: Int) {
    when(index) {
        0 -> x = value
        1 -> y = value
        else -> throw IndexOutOfBoundsException("Indice $index de coordenadas inválido")
    }
}

fun main() {
    val point = _root_ide_package_.conventions.collections.Point(5, 9)
    println(point[0])
    println(point[1])
}