package cold.concurrent

import coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.random.Random
import kotlin.time.Duration.Companion.milliseconds

private suspend fun getRandomNumber(): Int {
    log("Generando un numero aleatorio...")
    delay(500.milliseconds)
    return Random.nextInt(0, 10_000)
}

/**
 * Lo que necesitamos en un builder de flows que permita construir
 * un flow que permita emisiones desde diferentes corrutinas.
 * El flow builder [channelFlow]
 *
 * En este tipo de flows no se usa el metodo emit
 * se usa el metodo [send] para ofrecer valores que pueden usar distintas corrutinas
 *
 * En este caso el receptor implícito no es FlowCollector (emit)
 * es un ProducerScope (send)
 *
 * Este scope [ProducerScope] proporciona un ámbito de corrutina (coroutine scope)
 * donde lanzar nuevas corrutinas.
 */
private val randomNumbers = channelFlow {

    // Este mensaje lo ejecuta una corrutina distinta a la del recolector
    log("Generando 5 números aleatorios concurrentemente")

    repeat(5) {
        this@channelFlow.launch {
            this@channelFlow.send(getRandomNumber())
        }
    }
}


private val randomNumbersAbridged = channelFlow {
    repeat(5) {
        // Lanzamos una nueva corrutina
        launch {
            // Dentro de esta llamamos a send para emitir un valor
            send(getRandomNumber())
        }
    }
}


/**
 * Usar la opción de -Dkotlinx.coroutines.debug en la JVM
 */
fun main() = runBlocking {
    /**
     * El metodo collect del flow sigue igual
     * y usa un FlowCollector que le pasamos con un SAM implícito
     * Pero ahora termina alrededor de los 500 milisegundos
     * porque los valores aleatorios se han generado concurrentemente
     */
    randomNumbers.collect {
        log(it)
    }
}