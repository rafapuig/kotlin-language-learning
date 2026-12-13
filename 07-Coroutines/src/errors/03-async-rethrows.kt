package coroutines.errors

import coroutines.log
import kotlinx.coroutines.async
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.yield

/**
 * Si una corrutina creada por async lanza una excepción,
 * la llamada a await para esperar su resultado relanza la excepción.
 * Es debido a que si se produce la excepción en la corrutina
 * el metodo await no puede devolver un valor con sentido.
 * Para capturar la excepción se envuelve la llamada a await mediante
 * un try-catch.
 *
 * Al ejecutar este código se observa el mensaje debido a que se capturó
 * la excepción mediante el bloque try-catch.
 * Peeeeero, también se imprime el error en la consola como si no se hubiera
 * controlado al mismo tiempo y el programa se detiene.
 *
 */
fun main() = runBlocking {

    /**
     * Async propaga la excepción a la corrutina padre (creada por runBlocking)
     *
     * Una corrutina hija siempre propaga una excepción no capturada por esta
     * hacia su corrutina padre.
     */
    val deferredInt = async {
        throw UnsupportedOperationException("Ups!")
    }

    try {
        val i = deferredInt.await() // Relanza la excepción
        log(i)
    } catch (e: UnsupportedOperationException) {
        log("Controlada $e")
    }

    // Damos paso a la corrutina async creada, le cedemos el hilo coroutines.main
    yield()

    log("Final del programa") // no se llega a mostrar por la excepción producida.
}