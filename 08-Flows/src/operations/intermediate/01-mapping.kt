package operations.intermediate

import coroutines.log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking

fun main() {

    val names = flow {
        emit("Consuelo Teria")
        emit("Belen Tilla")
        emit("Victor Nado")
        emit("Pedro Gado")
    }

    /**
     * Aplicamos el operador map al upstream flow [names]
     * y nos devuelve el downstream
     * que emitirá un elemento modificado a mayúsculas
     * por cada elemento recibido mediante el upstream flow.
     */
    val uppercasedNames = names.map {
        it.uppercase()
    }

    runBlocking {
        uppercasedNames.collect { name ->
            log(name)
        }
    }

}