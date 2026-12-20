package operations.terminal

import coroutines.log
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.runBlocking
import operations.temperatureFlow

private suspend fun collectDemo() {
    temperatureFlow
        .onEach { log("Leida temperatura: ${it}ºC") }
        .catch {
            log("Capturada la exception: $it")
        }
        .take(5)
        .collect() // atajo para collect{}
}

suspend fun collectIndexedDemo() {
    temperatureFlow
        .take(5)
        .collectIndexed { index, temperature ->
            log("Lectura[${index+1}] ${temperature}ºC")
        }
}



fun main() = runBlocking {
    //collectDemo()
    //collectIndexedDemo()
}