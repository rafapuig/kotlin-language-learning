package cold

import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.runBlocking

val cities = listOf(
    "Valencia",
    "Madrid",
    "Sevilla",
    "Bilbao",
    "Barcelona",
)

/**
 * Iterable cuenta con un metodo de extensión que crea un cold flow
 * que produce (emite) valores a partir de iterar los elementos
 */
val citiesFlow = _root_ide_package_.cold.cities.asFlow()


fun main() = runBlocking {
    _root_ide_package_.cold.citiesFlow.collect {
        println(it)
    }
}

