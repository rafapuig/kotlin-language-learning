package cold.under_the_hood.functional.channel_flow

import coroutines.log
import kotlinx.coroutines.*
import kotlinx.coroutines.channels.ProducerScope
import kotlinx.coroutines.channels.consumeEach
import kotlinx.coroutines.channels.produce
import kotlin.time.Duration.Companion.milliseconds

interface Flow<out T> {
    suspend fun collect(collector: FlowCollector<T>)
}

fun interface FlowCollector<in T> {
    suspend fun emit(value: T)
}


/**
 * Version casera de channelFlow
 */
@OptIn(ExperimentalCoroutinesApi::class)
fun <T> channelFlow(
    block: suspend ProducerScope<T>.() -> Unit
): Flow<T> = object : Flow<T> {

    override suspend fun collect(collector: FlowCollector<T>) {

        coroutineScope {

            val channel = produce {
                block()
            }

            channel.consumeEach { value ->
                collector.emit(value)
            }
            //Equivale a
            /*for (value in channel) {
                collector.emit(value)
            }*/

        }
    }
}


fun main() {

    val block: suspend ProducerScope<String>.() -> Unit = {

        launch {
            delay(200.milliseconds)
            log("Emitiendo A ...")
            send("A")
        }

        launch {
            delay(200.milliseconds)
            log("Emitiendo B ...")
            send("B")
        }
    }

    /**
     * Usamos una lambda con receptor implícito de tipo ProducerScope<T>
     */
    val flow = channelFlow {

        log("Emitiendo letras concurrentemente ...")

        this.block() // Se podría omitir la referencia explícita a this

        launch {
            delay(200.milliseconds)
            log("Emitiendo C ...")
            this@channelFlow.send("C")
        }

        launch {
            delay(200.milliseconds)
            log("Emitiendo D ...")
            send("D") // Al enviar un String el compilador deduce el tipo T del flow
        }
    }


    runBlocking {

        flow.collect { value ->
            log("Recolectado: $value")
            delay(100.milliseconds)
        }

    }

}