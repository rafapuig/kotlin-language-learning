package coroutines.intro2

import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

@JvmInline
value class UserID(val value: Int)
data class UserData(val id: UserID, val name: String)
data class Credentials(val username: String, val password: String)

/**
 * __Función suspendedora de corrutinas__ (se puede pausar)
 *
 * Puede hacer que en algún momento de la ejecución de la función la corrutina se suspenda
 * es decir, que deje el hilo en el que se está ejecutando libre para que otras corrutinas
 * puedan iniciarse o continuar si habían quedado suspendidas
 *
 * [delay] hace esto (suspender la corrutina)
 * en lugar de bloquear el hilo como hace [Thread.sleep]
 */
suspend fun login(credentials: Credentials): UserID {
    println("Intentando autenticar a ${credentials.username}...")
    // Tiempo esperando a un servicio de autenticación de red
    delay(1000.milliseconds)
    println("\nAutenticado")
    return UserID(1)
}

suspend fun loadUserData(userID: UserID): UserData {
    println("Cargando datos del usuario ${userID.value}...")
    // Tiempo esperando a una Conexión a una BBDD
    delay(2.seconds)
    println("\nDatos del usuario ${userID.value} obtenidos")
    return UserData(userID, "Perico Palotes")
}

/**
 * Esta función no necesita pausarse
 * porque no llama a ninguna función suspendedora de corrutinas
 */
fun showData(userData: UserData) {
    println("Usuario ${userData.id.value}: ${userData.name}")
}

/**
 * Solamente las funciones suspendedoras pueden llamar a otras funciones suspendedoras
 * Por tanto, para poder llamar a login y loadUserData
 * showUserInfo tiene que ser declarada como suspend
 */
suspend fun showUserInfo(credentials: Credentials) {
    val userID = login(credentials)
    val userData = loadUserData(userID)
    showData(userData)
}

/**
 * Solamente las funciones suspendedoras pueden llamar a otras funciones suspendedoras
 * Por eso, [main] tiene que ser `suspend` para poder llamar a [showUserInfo]
 */
suspend fun main() {
        showUserInfo(Credentials("perico", "palotes"))
}