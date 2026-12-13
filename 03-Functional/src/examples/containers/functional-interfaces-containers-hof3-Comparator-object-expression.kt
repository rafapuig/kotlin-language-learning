package functional.intro.operation.structure.comparator.objectexpression

import functional.intro.operation.structure.comparator.objectexpression.findMax

data class Person(val name: String, val age: Int)

val friends = arrayOf(
    _root_ide_package_.functional.intro.operation.structure.comparator.objectexpression.Person(
        "Raul",
        29
    ), _root_ide_package_.functional.intro.operation.structure.comparator.objectexpression.Person("Ramon", 31)
)

/**
 * Función findMax
 * Recibe un comparador de personas y lo utiliza como estrategia para compararlas
 */
fun Array<functional.intro.operation.structure.comparator.objectexpression.Person>.findMax(comparator: Comparator<functional.intro.operation.structure.comparator.objectexpression.Person>): functional.intro.operation.structure.comparator.objectexpression.Person? {
    if (isEmpty()) return null
    var max: functional.intro.operation.structure.comparator.objectexpression.Person = this[0]
    for (person in this.slice(1 until size)) {
        if (comparator.compare(person, max) > 0) {
            max = person
        }
    }
    return max
}


fun findMaxByAge() {
    /**
     * Creamos un comparador mediante una expresión objeto
     * que compara dos personas usando la edad
     */
    val byAgeComparator: Comparator<functional.intro.operation.structure.comparator.objectexpression.Person> = object : Comparator<functional.intro.operation.structure.comparator.objectexpression.Person> {
        override fun compare(p1: functional.intro.operation.structure.comparator.objectexpression.Person, p2: functional.intro.operation.structure.comparator.objectexpression.Person): Int {
            return compareValues(p1.age, p2.age)
        }
    }

    val oldest = _root_ide_package_.functional.intro.operation.structure.comparator.objectexpression.friends.findMax(byAgeComparator)
    println("Más Viejo = $oldest")
}


fun findMaxByName() {
    /**
     * Creamos un comparador mediante una expresión objeto
     * que compara dos personas usando el nombre
     *
     * Podemos usar un expresión-body en la función compare
     * y la inferencia de tipos en la declaración de la variable byNameComparator
     * para reducir algo el código
     */
    val byNameComparator = object : Comparator<functional.intro.operation.structure.comparator.objectexpression.Person> {
        override fun compare(p1: functional.intro.operation.structure.comparator.objectexpression.Person, p2: functional.intro.operation.structure.comparator.objectexpression.Person) =
            compareValues(p1.name, p2.name)
    }

    val max = _root_ide_package_.functional.intro.operation.structure.comparator.objectexpression.friends.findMax(byNameComparator)
    println("Último alfabéticamente = $max")
}


fun main() {
    _root_ide_package_.functional.intro.operation.structure.comparator.objectexpression.findMaxByAge()
    _root_ide_package_.functional.intro.operation.structure.comparator.objectexpression.findMaxByName()
}