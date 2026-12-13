package functional.intro.operation.structure.selector.lambdas.implicit.outside

import functional.intro.operation.structure.selector.lambdas.implicit.outside.findMaxBy

data class Person(val name: String, val age: Int)

/**
 * Cambiamos el nombre del metodo por invoke
 */
fun interface KeyExtractor<T, K : Comparable<K>> {
    fun invoke(element: T): K
}

fun <T,K: Comparable<K>> Array<T>.findMaxBy(extractor: functional.intro.operation.structure.selector.lambdas.implicit.outside.KeyExtractor<T, K>): T? {
    if (isEmpty()) return null
    var maxElement: T = this[0]
    var maxKey : K = extractor.invoke(maxElement)
    for (elem in slice(1 until size)) {
        val key = extractor.invoke(elem)
        if (key > maxKey) {
            maxElement = elem
            maxKey = extractor.invoke(elem)
        }
    }
    return maxElement
}

val friends = arrayOf(
    _root_ide_package_.functional.intro.operation.structure.selector.lambdas.implicit.outside.Person(
        "Raul",
        29
    ), _root_ide_package_.functional.intro.operation.structure.selector.lambdas.implicit.outside.Person("Ramon", 31)
)


fun findMaxPersonByAge() {
    /**
     * Podemos usar el parámetro implícito de nombre it, ya que la lambda solo tiene un parámetro
     */
    val oldest = _root_ide_package_.functional.intro.operation.structure.selector.lambdas.implicit.outside.friends.findMaxBy { it.age }
    println("Más Viejo = $oldest")
}


fun findMaxPersonByName() {
    val maxPerson = _root_ide_package_.functional.intro.operation.structure.selector.lambdas.implicit.outside.friends.findMaxBy { it.name }
    println("Máximo = $maxPerson")
}


fun main() {
    _root_ide_package_.functional.intro.operation.structure.selector.lambdas.implicit.outside.findMaxPersonByAge()
    _root_ide_package_.functional.intro.operation.structure.selector.lambdas.implicit.outside.findMaxPersonByName()
}