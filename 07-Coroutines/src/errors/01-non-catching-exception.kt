package coroutines.errors

import coroutines.log
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

/**
 * Este código no funciona. La excepción no es controlada por el bloque catch.
 * Envolver la llamada a una función builder de corrutinas como launch o async
 * en un try-catch no funciona.
 * Los builders crean una nueva corrutina y las exceptions que se producen
 * dentro de esa corrutina con se capturan en el bloque catch del código que la crea.
 */

fun main() = runBlocking<Unit> {
    try {
        launch {
            throw UnsupportedOperationException("Ups!")
        }
    } catch (e: UnsupportedOperationException) {
        log("Controlada $e") // No se captura, no se maneja
    }
}