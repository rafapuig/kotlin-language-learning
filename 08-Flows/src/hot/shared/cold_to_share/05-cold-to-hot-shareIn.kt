package hot.shared.cold_to_share

import coroutines.log
import kotlinx.coroutines.cancelChildren
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.shareIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.seconds

/**
 * Podemos convertir un cold flow en un SharedFlow (hot flow)
 * mediante la función de extension [shareIn]
 */

/**
 * Usar la opción de -Dkotlinx.coroutines.debug en la JVM
 */
fun main() = runBlocking {

    /**
     * Convertimos el cold flow en un SharedFlow
     */
    val sharedTemps = temperaturesFlow.shareIn(
        this@runBlocking, // scope para la corrutina donde llamar a emit
        // Inicia el upstream flow (el cold flow) cuando se subscribe el primer subscritor
        SharingStarted.Lazily,
        replay = 2 // Número de valores en la caché de replay para los siguientes subscriptores
    )


    log("Iniciamos el primer subscriptor...")
    // Primer subscriptor (provocará que se inicie la emisión del SharedFlow)
    launch {
        sharedTemps.collect {temperature ->
            val celsius = Celsius(temperature.toDouble())
            log("A: $celsius")
        }
    }

    log("Esperamos 2 segundos antes de iniciar el segundo subscriptor...")
    delay(2.seconds)

    // Segundo subscriptor (recibe emisiones anteriores en la caché replay)
    launch {
        sharedTemps.collect {temperature ->
            val celsius = Celsius(temperature.toDouble())
            val fahrenheit = celsius.toFahrenheit()
            log("B: $celsius -> $fahrenheit")
        }
    }

    log("Esperando a que pasen 5 segundos...")
    delay(5.seconds)

    log("Cancelando las corrutinas hijas que están recolectando mediciones de temperatura...")
    coroutineContext.cancelChildren()

}
