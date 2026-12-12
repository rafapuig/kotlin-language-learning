package coroutines.intro3

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

@JvmInline
value class UserID(val value: Int)
data class UserData(val id: UserID, val name: String)
data class Credentials(val username: String, val password: String)

/**
 * Función suspendedora de corrutinas (se puede pausar)
 * Puede hacer que en algún momento de la ejecución de la función la corrutina se suspenda
 * es decir, que deje el hilo en el que se está ejecutando libre para que otras corrutinas
 * puedan iniciarse o continuar si habían quedado suspendidas
 */
suspend fun login(credentials: Credentials): UserID {
    println("Intentando autenticar a ${credentials.username}...")
    // Tiempo esperando a un servicio de autenticación de red
    delay(3000.milliseconds)
    println("\nAutenticado")
    return UserID(1)
}

private suspend fun loadUserData(userID: UserID): UserData {
    println("Cargando datos del usuario ${userID.value}...")
    // Tiempo esperando a una Conexión a una BBDD
    delay(4.seconds)
    println("\nDatos del usuario ${userID.value} obtenidos")
    return UserData(userID, "Perico Palotes")
}

private fun showData(userData: UserData) {
    println("Usuario ${userData.id.value}: ${userData.name}")
}

private suspend fun showUserInfo(credentials: Credentials) {
    val userID = login(credentials)
    val userData = loadUserData(userID)
    showData(userData)
}

fun main(): Unit = runBlocking {

    /**
     * La función launch crea una corrutina
     * dentro de una corrutina se puede llamar a funciones suspendedoras
     */
    val job = launch {
        showUserInfo(Credentials("perico", "palotes"))
    }

    /**
     * Creamos otra corrutina que simula la UI
     * cada `.` representaría un frame de refresco de la UI a una tasa de 5 FPS
     */
    launch {
        do {
            print(".")
            delay(200.milliseconds)
        } while (job.isActive)
    }
}