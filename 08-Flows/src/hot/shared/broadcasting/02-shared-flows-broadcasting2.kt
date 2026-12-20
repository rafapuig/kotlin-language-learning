package hot.shared.broadcasting

import coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

/**
 * En este ejemplo vemos como el SharedFlow
 * puede tener varios recolectores (subscriptores)
 * recolectando valores emitidos por el flow
 */

fun main() = runBlocking<Unit> {

    log("Creando el objeto emisor / difusor ...")

    with(Publisher()) {

        /** Iniciamos la difusión */
        //this@runBlocking.beginBroadcasting()
        beginBroadcasting()

        /**
         * Añadimos un segundo subscriptor en su propia corrutina
         * (lo ponemos antes porque collect no retorna nunca porque un
         * shared flow nunca termina)
         */

        launch {
            log("El receptor B empieza a escuchar la difusión")
            messageFlow.collect {
                log("B: Recolectado $it")
            }
        }

        /** Esperamos 600 ms */
        delay(600.milliseconds)


        /** Nos ponemos a escuchar pasados 600 ms  */
        /**
         * El primer valor emitido lo perderemos porque se emite a los 500 ms de empezar
         * y empezamos a recolectar a partir de los 600 ms
         */
        log("El receptor A empieza a escuchar la difusión")
        messageFlow.collect {
            log("A: Recolectado $it")
        }

    }

}
