package coroutines.`thread-safety`

import coroutines.log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.yield

fun main() {
    runBlocking {
        /**
         * Inicia una única corrutina en el dispatcher default (que es multi-hilo)
         * para incrementar una variable 10.000 veces.
         *
         * Corre en un hilo arbitrario (puede ir cambiando de hilo, tras cada incremento)
         * La lógica (instrucciones) se ejecutan secuencialmente.
         * Por tanto, el resultado es el esperado: 10.000
         */
        launch(Dispatchers.Default) {
            var x = 0
            repeat(10_000) {
                x++
                log("Incrementado")
                yield() // suspender la corrutina da la oportunidad de retomarla en otro hilo del pool
            }
            println(String.format("%,d", x))
        }
    }
}