package functional.intro.operation.structure.comparator.implementers

import functional.intro.operation.structure.comparator.implementers.findMax

data class Person(val name: String, val age: Int)

val friends = arrayOf(
    _root_ide_package_.functional.intro.operation.structure.comparator.implementers.Person(
        "Raul",
        29
    ), _root_ide_package_.functional.intro.operation.structure.comparator.implementers.Person("Ramon", 31)
)

/**
 * Creamos un Singleton
 * que implementa la interface Comparator<Person>
 * La función compare realiza la comparación a partir de la edad de las personas
 */
object ByAgeComparator : Comparator<functional.intro.operation.structure.comparator.implementers.Person> {
    override fun compare(p1: functional.intro.operation.structure.comparator.implementers.Person, p2: functional.intro.operation.structure.comparator.implementers.Person): Int {
        return compareValues(p1.age, p2.age)
    }
}

/**
 * Creamos otro Singleton
 * que implementa la interface Comparator<Person>
 * La función compare realiza la comparación a partir del nombre de las personas
 */

object ByNameComparator : Comparator<functional.intro.operation.structure.comparator.implementers.Person> {
    override fun compare(p1: functional.intro.operation.structure.comparator.implementers.Person, p2: functional.intro.operation.structure.comparator.implementers.Person) =
        compareValues(p1.name, p1.name)
}

/**
 * Estos singletons representan distintas estrategias para comparar objetos Person
 * Como implementan la misma interface son intercambiables entre si
 *
 * La función findMax que espera una referencia a un objeto que implemente Comparable<Person>
 * se la podrá llamar pasando como argumento el objeto ByAgeComparator o el ByNameComparator
 */

/**
 * La función de extensión findMax
 * Codifica el algoritmo para seleccionar el primer elemento del contenedor (el array)
 * y realizar el bucle para ir pasando por el resto de elementos
 * para comparar cada elemento con el máximo entre los ya recorridos
 *
 * La comparación la delega en un objeto que implemente Comparator<Person>
 * De este objeto lo único que debe conocer es su interface para poder interactuar con él,
 * pero no el tipo de objeto concreto que es
 *
 * Cuando el código de la función findMax llame al método compare del objeto
 * le proporcionará las dos personas a comparar
 * y dependiendo del tipo concreto del objeto se compararán de una manera u otra
 * ya que cada objeto comparador tiene su propia implementación del metodo compare
 * es decir, su propia estrategia
 */
fun Array<functional.intro.operation.structure.comparator.implementers.Person>.findMax(comparator: Comparator<functional.intro.operation.structure.comparator.implementers.Person>): functional.intro.operation.structure.comparator.implementers.Person? {
    if (isEmpty()) return null
    var max: functional.intro.operation.structure.comparator.implementers.Person = this[0]
    for (person in slice(1 until size)) {
        // Delegación en el objeto comparador para resolver quien es mayor
        if (comparator.compare(person, max) > 0) {
            max = person
        }
    }
    return max
}

fun findMaxByAge() {
    /**
     * Cuando llamamos a la función findMax pasamos como argumento
     * una referencia a un objeto que implemente Comparador<Person>
     * Si pasamos el singleton ByAgeComparator
     * Se compararán las personas de array por edad
     * y el máximo será el de mayor edad
     */
    val oldest = _root_ide_package_.functional.intro.operation.structure.comparator.implementers.friends.findMax(
        _root_ide_package_.functional.intro.operation.structure.comparator.implementers.ByAgeComparator
    )
    println("Más Viejo = $oldest")
}

fun findMaxByName() {
    /**
     * Cuando llamamos a la función findMax pasamos como argumento
     * una referencia a un objeto que implemente Comparador<Person>
     * Si pasamos el singleton ByNameComparator
     * Se compararán las personas de array por nombre
     * y el máximo será aquel cuyo nombre va en último lugar en orden alfabético
     */
    val max = _root_ide_package_.functional.intro.operation.structure.comparator.implementers.friends.findMax(
        _root_ide_package_.functional.intro.operation.structure.comparator.implementers.ByNameComparator
    )
    println("Último alfabéticamente = $max")
}


fun main() {
    _root_ide_package_.functional.intro.operation.structure.comparator.implementers.findMaxByAge()
    _root_ide_package_.functional.intro.operation.structure.comparator.implementers.findMaxByName()
}