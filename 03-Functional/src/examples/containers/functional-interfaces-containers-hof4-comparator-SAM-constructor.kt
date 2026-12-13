package functional.intro.operation.structure.comparator.sam.contructor

data class Person(val name: String, val age: Int)

val friends = arrayOf(
    _root_ide_package_.functional.intro.operation.structure.comparator.sam.contructor.Person(
        "Raul",
        29
    ), _root_ide_package_.functional.intro.operation.structure.comparator.sam.contructor.Person("Ramon", 31)
)


fun Array<functional.intro.operation.structure.comparator.sam.contructor.Person>.findMax(comparator: Comparator<functional.intro.operation.structure.comparator.sam.contructor.Person>): functional.intro.operation.structure.comparator.sam.contructor.Person? {
    if (isEmpty()) return null
    var max: functional.intro.operation.structure.comparator.sam.contructor.Person = first()
    for (person in slice(1..<size)) {
        if (comparator.compare(person, max) > 0) {
            max = person
        }
    }
    return max
}


fun findMaxByAge() {
    /**
     * Para crear el objeto comparador usamos un SAM constructor
     */
    val byAgeComparator = Comparator<Person> { p1, p2 ->
        compareValues(p1.age, p2.age)
    }

    val oldest = friends.findMax(byAgeComparator)
    println("Más Viejo = $oldest")
}

fun findMaxByName() {
    /**
     * Para crear el objeto comparador usamos un SAM constructor implícito
     * hemos hecho explícito el tipo de la variable donde almacenamos su referencia
     */
    val byNameComparator: Comparator<Person> = { p1, p2 ->
        compareValues(p1.name, p2.name)
    }

    val max = friends.findMax(byNameComparator)
    println("Último alfabéticamente = $max")
}


fun main() {
    findMaxByAge()
    findMaxByName()
}