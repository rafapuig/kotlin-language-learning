package functional.intro.operation.structure.comparator.selector.lambdas.explicit.outside

import functional.intro.operation.structure.comparator.selector.lambdas.explicit.outside.findMaxBy
import functional.intro.operation.structure.selector.lambdas.implicit.outside.findMaxPersonByAge

data class Person(val name: String, val age: Int)

fun interface KeyExtractor<T, K : Comparable<K>> {
    fun extract(element: T): K
}

fun <T,K: Comparable<K>> Array<T>.findMaxBy(extractor: functional.intro.operation.structure.comparator.selector.lambdas.explicit.outside.KeyExtractor<T, K>): T? {
    if (isEmpty()) return null
    var maxElement: T = this[0]
    with(extractor) {
        var maxKey : K = extract(maxElement)
        for (elem in slice(1 until size)) {
            val key = extract(elem)
            if (key > maxKey) {
                maxElement = elem
                maxKey = extract(elem)
            }
        }
    }
    return maxElement
}

val friends = arrayOf(
    _root_ide_package_.functional.intro.operation.structure.comparator.selector.lambdas.explicit.outside.Person(
        "Raul",
        29
    ),
    _root_ide_package_.functional.intro.operation.structure.comparator.selector.lambdas.explicit.outside.Person(
        "Ramon",
        31
    )
)


fun findMaxPersonByAge() {
    /**
     * Una trailing lambda la podemos sacar fuera de los paréntesis de llamada a la función findMaxBy
     */
    val oldest = _root_ide_package_.functional.intro.operation.structure.comparator.selector.lambdas.explicit.outside.friends.findMaxBy { person -> person.age }
    println("Más Viejo = $oldest")
}


fun findMaxPersonByName() {
    /**
     * Una trailing lambda la podemos sacar fuera de los paréntesis de llamada a la función findMaxBy
     */
    val maxPerson = _root_ide_package_.functional.intro.operation.structure.comparator.selector.lambdas.explicit.outside.friends.findMaxBy { person -> person.name }
    println("Máximo = $maxPerson")
}


fun main() {
    _root_ide_package_.functional.intro.operation.structure.selector.lambdas.implicit.outside.findMaxPersonByAge()
    _root_ide_package_.functional.intro.operation.structure.comparator.selector.lambdas.explicit.outside.findMaxPersonByName()
}