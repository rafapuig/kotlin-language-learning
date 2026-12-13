package coroutines.errors

import coroutines.log
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

/**
 * Una forma de resolverlo es mover el bloque try-catch
 * dentro de la lambda (función suspensora) asociada
 * con launch (argumento del parámetro block).
 *
 * En este caso, la exception no sale de los límites
 * de la corrutina y no cruza la frontera entre corrutinas.
 */
fun main() = runBlocking<Unit> {

    launch {
        try {
            throw UnsupportedOperationException("Ups!")
        } catch (e: UnsupportedOperationException) {
            log("Controlada $e") // Si se captura, se maneja
        }
    }
}
