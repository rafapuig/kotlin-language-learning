package hot.shared.broadcasting

import coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

fun main1() = runBlocking<Unit> {
    // Crear el objeto que realiza las emisiones
    val publisher = Publisher()

    // Comenzar a emitir (en difusión / broadcast)
    publisher.beginBroadcastingX(this)

    // Esperamos 600 milisegundos antes de empezar a escuchar
    delay(600.milliseconds)

    // Empezamos a escuchar mediante la recolección
    // de elementos emitidos por el SharedFlow
    // (Equivale a añadir un subscriptor)
    log("El receptor A empieza a escuchar la difusión")
    publisher.messageFlow.collect {
        log("Numero: $it")
    }
}

fun main2() = runBlocking<Unit> {

    with(Publisher()) {

        /** Iniciamos la difusión */
        log("Iniciando la difusión...")

        beginBroadcasting() //equivale a: this@runBlocking.beginBroadcasting()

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


fun main() {
    log("Creando el objeto emisor / difusor ...")
    main1()
    //main2()
}
