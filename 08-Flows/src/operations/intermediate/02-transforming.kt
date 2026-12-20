package operations.intermediate

import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.transform
import kotlinx.coroutines.runBlocking

/**
 * Operador intermedio [transform]
 *
 * Lo usamos en situaciones en las que
 * por cada elemento emitido por el upstream flow
 * queremos poder emitir más de un elemento
 * en el downstream flow
 *
 * La lambda de transform (el parámetro de tipo función)
 * recibe un valor del tipo de elementos del upstream flow
 * y un receptor implícito de tipo FlowCollector para poder llamar a emit
 */

fun main() {

    val names = flowOf(
        "Consuelo Teria",
        "Belen Tilla",
        "Victor Nado",
        "Pedro Gado"
    )

    /**
     * Por cada valor del upstream flow
     * se puede emit 0, 1, 2, ... n valores
     * al downstream flow

     */
    val upperAndLowercasedNames = names.transform {
        emit(it.uppercase())
        emit(it.lowercase())
    }

    runBlocking {
        upperAndLowercasedNames.collect { name ->
            println(name)
        }
    }

}