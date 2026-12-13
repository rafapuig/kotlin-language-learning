package functional.intro.operation.structure.selector.functiontype

import functional.intro.operation.structure.selector.functiontype.findMaxBy

data class Person(val name: String, val age: Int)

val friends = arrayOf(
    _root_ide_package_.functional.intro.operation.structure.selector.functiontype.Person("Raul", 29),
    _root_ide_package_.functional.intro.operation.structure.selector.functiontype.Person("Ramon", 31)
)


/**
 * Cambiamos la interface funcional por una función
 * El parámetro extract es de tipo función (T) -> K
 */
fun <T, K : Comparable<K>> Array<T>.findMaxBy(extract: (T) -> K): T? {
    var maxElement: T = this.firstOrNull() ?: return null
    var maxKey = extract(maxElement)
    for (elem in slice(1 until size)) {
        val key = extract(elem)
        if (key > maxKey) {
            maxElement = elem
            maxKey = key
        }
    }
    return maxElement
}


fun findMaxPersonByAge() {
    /**
     * El tipo T se infiere mediante el receiver friends que es Array<Person> luego T es Person
     * El tipo K se infiere a partir de la lambda it.age es Int
     */
    val oldest = _root_ide_package_.functional.intro.operation.structure.selector.functiontype.friends.findMaxBy { it.age }
    println("Más Viejo = $oldest")
}


fun findMaxPersonByName() {
    val maxPerson = _root_ide_package_.functional.intro.operation.structure.selector.functiontype.friends.findMaxBy { it.name }
    println("Último por orden alfabético = $maxPerson")
}


fun main() {
    _root_ide_package_.functional.intro.operation.structure.selector.functiontype.findMaxPersonByAge()
    _root_ide_package_.functional.intro.operation.structure.selector.functiontype.findMaxPersonByName()
}