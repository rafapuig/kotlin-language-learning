package operations.intermediate


import coroutines.log
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds

/**
 * Operador [debounce]
 *
 * Es un operador intermedio que:
 *
 * - Retrasa la emisión de un valor, recibido via el upstream flow,
 * durante un cierto tiempo.
 *
 * - Si llega un nuevo valor antes de que pase ese tiempo,
 * descarta el valor anterior recibido y aun sin emitir.
 *
 * - Solo emite el último valor recibido
 * después de que haya pasado el periodo de silencio (inactividad).
 *
 * Es decir:
 * espera a que el upstream flow deje de emitir por un tiempo,
 * y entonces emite el último valor.
 *
 * Se usa cuando no quieres reaccionar a cada emisión,
 * sino solo a la última emisión después de que la actividad aguas arriba pare por un tiempo.
 *
 * Ejemplos típicos:
 * - Búsqueda en tiempo real mientras el usuario escribe (esperar a que deje de teclear).
 * - Manejar eventos rápidos de sensores.
 * - Evitar sobrecargar la UI con actualizaciones constantes.
 */

/**
 * Simulamos la introducción de caracteres por teclado de un usuario
 */
val searchQuery = flow {
    emit("R")
    delay(100.milliseconds)
    emit("Ra")
    delay(200.milliseconds)
    emit("Rafa")
    delay(500.milliseconds)
    emit("Rafael")
}

@OptIn(FlowPreview::class)
fun main() = runBlocking {
    searchQuery
        .onEach { log("👓 Caja de texto: $it") }
        // Filtra un valor emitido aguas arriba
        // si llega otro nuevo antes del timeout
        // emite el último valor recibido si han pasado 250 milisegundos
        // sin recibir / emitir nada nuevo
        .debounce(250.milliseconds)
        .onEach { log("⏰ Ha pasado el tiempo de inactividad !!") }
        .collect {
            log("🔎 Buscando $it ...")
        }
}