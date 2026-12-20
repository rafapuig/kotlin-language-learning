package operations.intermediate.buffering

import coroutines.log
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

/**
 * Simula el acceso a una base de datos lenta
 * para obtener un flow de IDs de usuario
 */
fun getAllUserIds() = flow {
    repeat(5) {
        //log("Obteniendo el ID de usuario $it ...")
        delay(200.milliseconds) // Simular la latencia de la base de datos
        //log("User ID $it obtenido !!!")

        log("📤Emitiendo el ID: $it ...")
        emit(it) // Se suspende si no se puede entregar al consumidor (o el buffer está lleno)
        log("🗄️ID: $it emitido !")
    }
}

/**
 * Cada ID de usuario está asociado con un perfil
 * al cual se accede a traves de un servicio de red
 * que es incluso más lento que la base de datos
 */
suspend fun getProfileFromNetwork(id: Int) = run {
    //log("Obteniendo el perfil del ID: $id ...")
    delay(1.seconds) // Simular la latencia del API de red
    "🧑‍💼 Profile[$id]"
}

