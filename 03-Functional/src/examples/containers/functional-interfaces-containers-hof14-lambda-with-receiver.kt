package functional.intro.operation.structure.selector.functiontype.lambda.with.receiver

import functional.intro.operation.structure.selector.functiontype.lambda.with.receiver.findMaxBy

data class Person(val name: String, val age: Int)

val friends = arrayOf(
    _root_ide_package_.functional.intro.operation.structure.selector.functiontype.lambda.with.receiver.Person(
        "Raul",
        29
    ),
    _root_ide_package_.functional.intro.operation.structure.selector.functiontype.lambda.with.receiver.Person(
        "Ramon",
        31
    )
)


/**
 * Cambiamos la interface funcional por una función
 * El parámetro extract es de tipo función T.() -> K (una función aplicada a un receiver de tipo T)
 */
fun <T, K : Comparable<K>> Array<T>.findMaxBy(extract: T.() -> K): T? {
    var max: T = firstOrNull() ?: return null
    for (elem in slice(1..lastIndex)) {
        if (elem.extract() > max.extract()) {
            max = elem
        }
    }
    return max
}


fun findMaxPersonByAge() {
    /**
     * El tipo T se infiere mediante el receiver friends que es Array<Person> luego T es Person
     * El tipo K se infiere a partir de la lambda con receiver this.age es Int
     */
    val oldest = _root_ide_package_.functional.intro.operation.structure.selector.functiontype.lambda.with.receiver.friends.findMaxBy { this.age }
    println("Más Viejo = $oldest")
}


fun findMaxPersonByName() {
    /**
     * No es necesario el uso del calificador this
     * (y this.name se puede simplificar como name)
     */
    val maxPerson = _root_ide_package_.functional.intro.operation.structure.selector.functiontype.lambda.with.receiver.friends.findMaxBy { name }
    println("Último por orden alfabético = $maxPerson")
}


fun main() {
    _root_ide_package_.functional.intro.operation.structure.selector.functiontype.lambda.with.receiver.findMaxPersonByAge()
    _root_ide_package_.functional.intro.operation.structure.selector.functiontype.lambda.with.receiver.findMaxPersonByName()
}