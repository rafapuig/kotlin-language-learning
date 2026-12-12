# Soluciones: Corrutinas en Kotlin

## Ejercicio 1. Hilos y corrutinas

### Solución con hilos

```kotlin
fun main() {
    val tarea1 = Thread {
        println("Comienza la tarea 1")
        Thread.sleep(2000)
        println("Finaliza la tarea 1")
    }

    val tarea2 = Thread {
        println("Comienza la tarea 2")
        Thread.sleep(3000)
        println("Finaliza la tarea 2")
    }

    val tarea3 = Thread {
        println("Comienza la tarea 3")
        Thread.sleep(1000)
        println("Finaliza la tarea 3")
    }

    tarea1.start()
    tarea2.start()
    tarea3.start()

    println("Las tres tareas se han iniciado")

    tarea1.join()
    tarea2.join()
    tarea3.join()

    println("Todas las tareas han terminado")
}
```

### Solución con corrutinas

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    launch {
        println("Comienza la tarea 1")
        delay(2000)
        println("Finaliza la tarea 1")
    }

    launch {
        println("Comienza la tarea 2")
        delay(3000)
        println("Finaliza la tarea 2")
    }

    launch {
        println("Comienza la tarea 3")
        delay(1000)
        println("Finaliza la tarea 3")
    }

    println("Las tres tareas se han iniciado")
}
```

El ámbito de `runBlocking` espera automáticamente a que terminen todas sus corrutinas hijas.

En ambos programas, las tres tareas se ejecutan concurrentemente. El tiempo total será aproximadamente de tres segundos.

---

## Ejercicio 2. Simulación de tareas con launch

```kotlin
import kotlinx.coroutines.*

suspend fun cargarConfiguracion() {
    println("Cargando configuración...")

    delay(2000)

    println("Configuración cargada.")
}

suspend fun descargarInformacion() {
    println("Descargando información...")

    delay(4000)

    println("Información descargada.")
}

suspend fun comprobarActualizaciones() {
    println("Comprobando actualizaciones...")

    delay(3000)

    println("Comprobación finalizada.")
}

fun main() = runBlocking {
    println("Iniciando aplicación...")

    launch {
        cargarConfiguracion()
    }

    launch {
        descargarInformacion()
    }

    launch {
        comprobarActualizaciones()
    }

    println("Realizando operaciones de inicio...")
}
```

Las tres operaciones se inician mediante `launch`.

No necesitamos utilizar `join()` porque `runBlocking` espera automáticamente a que terminen todas las corrutinas que dependen de su ámbito.

---

## Ejercicio 3. Funciones suspend

```kotlin
import kotlinx.coroutines.*

suspend fun obtenerNombre(): String {
    println("Consultando nombre...")

    delay(2000)

    println("Nombre obtenido.")

    return "Ana"
}

suspend fun obtenerEdad(): Int {
    println("Consultando edad...")

    delay(3000)

    println("Edad obtenida.")

    return 25
}

suspend fun obtenerCiudad(): String {
    println("Consultando ciudad...")

    delay(1000)

    println("Ciudad obtenida.")

    return "Valencia"
}

fun main() = runBlocking {
    val nombre = obtenerNombre()
    val edad = obtenerEdad()
    val ciudad = obtenerCiudad()

    println()
    println("Información del usuario:")
    println("Nombre: $nombre")
    println("Edad: $edad")
    println("Ciudad: $ciudad")
}
```

Las funciones se ejecutan secuencialmente.

El tiempo total será aproximadamente de seis segundos: dos segundos para obtener el nombre, tres para la edad y uno para la ciudad.

---

## Ejercicio 4. Operaciones concurrentes con async y await

```kotlin
import kotlinx.coroutines.*

suspend fun obtenerNombre(): String {
    println("Consultando nombre...")
    delay(2000)
    return "Ana"
}

suspend fun obtenerEdad(): Int {
    println("Consultando edad...")
    delay(3000)
    return 25
}

suspend fun obtenerCiudad(): String {
    println("Consultando ciudad...")
    delay(1000)
    return "Valencia"
}

fun main() = runBlocking {
    val nombreDeferred = async {
        obtenerNombre()
    }

    val edadDeferred = async {
        obtenerEdad()
    }

    val ciudadDeferred = async {
        obtenerCiudad()
    }

    println("Esperando los resultados...")

    val nombre = nombreDeferred.await()
    val edad = edadDeferred.await()
    val ciudad = ciudadDeferred.await()

    println()
    println("Información del usuario:")
    println("Nombre: $nombre")
    println("Edad: $edad")
    println("Ciudad: $ciudad")
}
```

Las tres operaciones se inician concurrentemente.

Aunque invocamos `await()` primero sobre el nombre, las otras operaciones continúan ejecutándose mientras esperamos.

El tiempo total será aproximadamente de tres segundos, ya que las operaciones se solapan y la más lenta tarda tres segundos.

---

## Ejercicio 5. Calculadora de estadísticas

```kotlin
import kotlinx.coroutines.*

val numeros = listOf(12, 8, 25, 4, 17, 30, 9, 15, 21, 6)

suspend fun calcularSuma(): Int {
    delay(1000)
    return numeros.sum()
}

suspend fun calcularMedia(): Double {
    delay(1500)
    return numeros.average()
}

suspend fun calcularMaximo(): Int {
    delay(2000)
    return numeros.max()
}

suspend fun calcularMinimo(): Int {
    delay(1000)
    return numeros.min()
}

fun main() = runBlocking {
    val suma = async {
        calcularSuma()
    }

    val media = async {
        calcularMedia()
    }

    val maximo = async {
        calcularMaximo()
    }

    val minimo = async {
        calcularMinimo()
    }

    println("Calculando estadísticas...")

    println()
    println("Resultados:")
    println("Suma: ${suma.await()}")
    println("Media: ${media.await()}")
    println("Máximo: ${maximo.await()}")
    println("Mínimo: ${minimo.await()}")
}
```

Las cuatro operaciones se ejecutan concurrentemente.

Cada operación devuelve su resultado mediante `Deferred`, y utilizamos `await()` para obtenerlo.

---

## Ejercicio 6. Dispatchers

```kotlin
import kotlinx.coroutines.*
import java.io.File

suspend fun realizarCalculo() = withContext(Dispatchers.Default) {
    println("Iniciando cálculo en ${Thread.currentThread().name}")

    var resultado = 0L

    for (numero in 1..100_000_000) {
        resultado += numero % 10
    }

    println("Cálculo finalizado: $resultado")
}

suspend fun leerArchivo() = withContext(Dispatchers.IO) {
    println("Leyendo archivo en ${Thread.currentThread().name}")

    val archivo = File("datos.txt")

    if (archivo.exists()) {
        val contenido = archivo.readText()
        println("Contenido del archivo: $contenido")
    } else {
        println("El archivo no existe.")
    }

    println("Lectura finalizada.")
}

suspend fun consultarServicio() {
    println("Consultando servicio externo...")

    delay(3000)

    println("Consulta finalizada.")
}

fun main() = runBlocking {
    val tareaCalculo = launch {
        realizarCalculo()
    }

    val tareaArchivo = launch {
        leerArchivo()
    }

    val tareaServicio = launch {
        consultarServicio()
    }

    joinAll(tareaCalculo, tareaArchivo, tareaServicio)

    println("Todas las operaciones han terminado.")
}
```

La operación de cálculo se ejecuta en `Dispatchers.Default`, adecuado para tareas que consumen CPU.

La lectura del archivo se realiza en `Dispatchers.IO`, ya que utiliza una operación bloqueante.

La consulta simulada utiliza `delay()`, que suspende la corrutina sin bloquear el hilo. Por tanto, no necesita cambiar de dispatcher.

---

## Ejercicio 7. Cambio de contexto con withContext

```kotlin
import kotlinx.coroutines.*
import java.io.File

data class Estadisticas(
    val lineas: Int,
    val palabras: Int,
    val caracteres: Int
)

suspend fun procesarArchivo(ruta: String): Estadisticas {
    val contenido = withContext(Dispatchers.IO) {
        println("Leyendo archivo en ${Thread.currentThread().name}")

        val archivo = File(ruta)

        if (!archivo.exists()) {
            throw IllegalArgumentException("El archivo no existe.")
        }

        archivo.readText()
    }

    return withContext(Dispatchers.Default) {
        println("Procesando texto en ${Thread.currentThread().name}")

        val lineas = if (contenido.isEmpty()) {
            0
        } else {
            contenido.lines().size
        }

        val palabras = contenido
            .trim()
            .split(Regex("\\s+"))
            .count { it.isNotEmpty() }

        val caracteres = contenido.length

        Estadisticas(
            lineas = lineas,
            palabras = palabras,
            caracteres = caracteres
        )
    }
}

fun main() = runBlocking {
    try {
        val estadisticas = procesarArchivo("datos.txt")

        println()
        println("Estadísticas del archivo:")
        println("Líneas: ${estadisticas.lineas}")
        println("Palabras: ${estadisticas.palabras}")
        println("Caracteres: ${estadisticas.caracteres}")

    } catch (exception: IllegalArgumentException) {
        println("Error: ${exception.message}")
    }
}
```

La función `procesarArchivo()` cambia de contexto dos veces:

1. Utiliza `Dispatchers.IO` para leer el archivo.
2. Utiliza `Dispatchers.Default` para procesar el texto.

Cuando termina cada bloque de `withContext`, la ejecución continúa en el contexto que tenía la corrutina antes de invocarlo.

---

## Ejercicio 8. Ámbitos y concurrencia estructurada

```kotlin
import kotlinx.coroutines.*

suspend fun obtenerVentas(): Double {
    println("Consultando ventas...")
    delay(2000)
    return 15000.0
}

suspend fun obtenerGastos(): Double {
    println("Consultando gastos...")
    delay(3000)
    return 5000.0
}

suspend fun obtenerImpuestos(): Double {
    println("Consultando impuestos...")
    delay(1000)
    return 2000.0
}

suspend fun generarInforme(): Double = coroutineScope {
    val ventas = async {
        obtenerVentas()
    }

    val gastos = async {
        obtenerGastos()
    }

    val impuestos = async {
        obtenerImpuestos()
    }

    val totalVentas = ventas.await()
    val totalGastos = gastos.await()
    val totalImpuestos = impuestos.await()

    totalVentas - totalGastos - totalImpuestos
}

fun main() = runBlocking {
    println("Generando informe...")

    val beneficio = generarInforme()

    println()
    println("Informe generado.")
    println("Beneficio: $beneficio €")
}
```

Utilizamos `coroutineScope` para crear un ámbito estructurado.

Las tres consultas se inician mediante `async` y se ejecutan concurrentemente.

El ámbito no finaliza hasta que todas las corrutinas hijas han terminado.

---

## Ejercicio 9. Cancelación de corrutinas

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    val descarga = launch {
        println("Descargando archivo...")

        try {
            for (parte in 1..10) {
                delay(1000)

                println("Parte $parte de 10 completada.")
            }

            println("Descarga completada.")

        } finally {
            println("Descarga cancelada.")
        }
    }

    delay(4500)

    println("Cancelando descarga...")

    descarga.cancel()
    descarga.join()

    println("Programa finalizado.")
}
```

El bloque `finally` se ejecuta cuando la corrutina termina, también cuando se cancela.

Para distinguir entre una finalización normal y una cancelación, podemos comprobar el estado de la corrutina:

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    val descarga = launch {
        println("Descargando archivo...")

        try {
            for (parte in 1..10) {
                delay(1000)
                println("Parte $parte de 10 completada.")
            }

            println("Descarga completada.")

        } finally {
            if (!isActive) {
                println("Descarga cancelada.")
            }
        }
    }

    delay(4500)

    println("Cancelando descarga...")

    descarga.cancelAndJoin()

    println("Programa finalizado.")
}
```

---

## Ejercicio 10. Control de excepciones

### Solución con supervisorScope

```kotlin
import kotlinx.coroutines.*

data class Producto(
    val id: Int,
    val nombre: String,
    val precio: Double
)

suspend fun consultarProducto(id: Int): Producto {
    delay(2000)

    if (id <= 0) {
        throw IllegalArgumentException("El identificador debe ser positivo.")
    }

    return Producto(
        id = id,
        nombre = "Producto $id",
        precio = id * 10.0
    )
}

fun main() = runBlocking {
    supervisorScope {
        val consultas = listOf(1, 2, -1, 4).map { id ->
            async {
                consultarProducto(id)
            }
        }

        for (consulta in consultas) {
            try {
                val producto = consulta.await()

                println(
                    "Producto: ${producto.nombre}, " +
                    "precio: ${producto.precio} €"
                )

            } catch (exception: IllegalArgumentException) {
                println("Error al consultar el producto: ${exception.message}")
            }
        }
    }
}
```

Utilizamos `supervisorScope` para evitar que el fallo de una consulta provoque automáticamente la cancelación de las demás.

Cada `async` tiene su propio `Deferred`. Al invocar `await()`, si la operación ha fallado, se propaga su excepción y podemos capturarla individualmente.

---

## Ejercicio 11. Acceso concurrente a un recurso compartido

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.sync.*

class CuentaBancaria(
    saldoInicial: Double
) {
    private var saldo = saldoInicial

    private val mutex = Mutex()

    suspend fun ingresar(cantidad: Double) {
        mutex.withLock {
            delay(10)

            saldo += cantidad
        }
    }

    suspend fun retirar(cantidad: Double) {
        mutex.withLock {
            delay(10)

            if (saldo >= cantidad) {
                saldo -= cantidad
            } else {
                println("Retirada rechazada: saldo insuficiente.")
            }
        }
    }

    suspend fun consultarSaldo(): Double {
        return mutex.withLock {
            saldo
        }
    }
}

fun main() = runBlocking {
    val cuenta = CuentaBancaria(1000.0)

    val tareas = List(10) {
        launch {
            cuenta.ingresar(100.0)
        }
    } + List(10) {
        launch {
            cuenta.retirar(50.0)
        }
    }

    tareas.joinAll()

    println("Saldo final: ${cuenta.consultarSaldo()} €")
}
```

El `Mutex` garantiza que solamente una corrutina pueda modificar el saldo en cada momento.

El saldo final será:

```text
Saldo final: 1500.0 €
```

La operación de consulta también utiliza el `Mutex` para acceder al saldo de forma segura.

---

## Ejercicio 12. Productor y consumidor mediante Channel

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.channels.*

fun main() = runBlocking {
    val canal = Channel<Int>()

    val productor = launch {
        for (pedido in 1..10) {
            println("Generando pedido $pedido")

            canal.send(pedido)

            println("Pedido $pedido enviado")

            delay(500)
        }

        println("Todos los pedidos han sido enviados.")

        canal.close()
    }

    val consumidor = launch {
        for (pedido in canal) {
            println("Recibido pedido $pedido")

            delay(2000)

            println("Pedido $pedido procesado")
        }

        println("No quedan pedidos pendientes.")
    }

    joinAll(productor, consumidor)

    println("Programa finalizado.")
}
```

El canal permite que el productor y el consumidor se comuniquen sin compartir directamente una variable.

Como el canal tiene capacidad cero, el productor debe esperar a que el consumidor reciba cada pedido antes de continuar con el siguiente envío.

### Ampliación: dos consumidores

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.channels.*

fun main() = runBlocking {
    val canal = Channel<Int>()

    val productor = launch {
        for (pedido in 1..10) {
            println("Generando pedido $pedido")
            canal.send(pedido)
        }

        canal.close()
    }

    val consumidores = List(2) { indice ->
        launch {
            for (pedido in canal) {
                println("Consumidor ${indice + 1}: procesando pedido $pedido")

                delay(2000)

                println("Consumidor ${indice + 1}: pedido $pedido terminado")
            }
        }
    }

    productor.join()
    consumidores.joinAll()

    println("Todos los pedidos han sido procesados.")
}
```

Los dos consumidores reciben pedidos del mismo canal.

Cada pedido será recibido por uno de ellos, no por ambos.

---

## Ejercicio 13. Proyecto: Simulador de una tienda online

```kotlin
import kotlinx.coroutines.*

data class Producto(
    val id: Int,
    val nombre: String,
    val precio: Double
)

suspend fun obtenerProducto(id: Int): Producto {
    println("Consultando información del producto...")

    delay(1500)

    return Producto(
        id = id,
        nombre = "Teclado mecánico",
        precio = 79.99
    )
}

suspend fun comprobarDisponibilidad(id: Int): Boolean {
    println("Comprobando disponibilidad...")

    delay(2000)

    return true
}

suspend fun calcularGastosEnvio(codigoPostal: String): Double {
    println("Calculando gastos de envío...")

    delay(1000)

    return 4.99
}

suspend fun procesarPago(importe: Double): Boolean {
    println("Procesando pago...")

    delay(2000)

    return true
}

suspend fun generarConfirmacion(producto: Producto): String {
    delay(500)

    return "Pedido confirmado para ${producto.nombre}."
}

suspend fun realizarCompra(
    idProducto: Int,
    codigoPostal: String
) = coroutineScope {

    val productoDeferred = async {
        obtenerProducto(idProducto)
    }

    val disponibilidadDeferred = async {
        comprobarDisponibilidad(idProducto)
    }

    val envioDeferred = async {
        calcularGastosEnvio(codigoPostal)
    }

    val producto = productoDeferred.await()
    val disponible = disponibilidadDeferred.await()
    val gastosEnvio = envioDeferred.await()

    println()
    println("Producto: ${producto.nombre}")
    println("Precio: ${producto.precio} €")
    println("Disponibilidad: ${if (disponible) "Disponible" else "No disponible"}")
    println("Gastos de envío: $gastosEnvio €")

    if (!disponible) {
        println("No hay unidades disponibles. Compra cancelada.")
        return@coroutineScope
    }

    val importeTotal = producto.precio + gastosEnvio

    println()
    println("Importe total: $importeTotal €")

    val pagoCorrecto = procesarPago(importeTotal)

    if (pagoCorrecto) {
        val confirmacion = generarConfirmacion(producto)

        println()
        println(confirmacion)
        println("¡Gracias por tu compra!")
    } else {
        println("No se ha podido completar el pago.")
    }
}

fun main() = runBlocking {
    println("=== TIENDA ONLINE ===")
    println()

    try {
        realizarCompra(
            idProducto = 1,
            codigoPostal = "46001"
        )
    } catch (exception: Exception) {
        println("Error durante la compra: ${exception.message}")
    }
}
```

Las consultas iniciales se ejecutan concurrentemente mediante `async`.

El pago solamente se realiza cuando se dispone de toda la información necesaria y se ha comprobado que el producto está disponible.

---

## Ejercicio 14. Proyecto: Gestor de descargas

```kotlin
import kotlinx.coroutines.*
import kotlin.time.*

data class Archivo(
    val nombre: String,
    val tamano: Int,
    val velocidad: Int
)

suspend fun descargarArchivo(archivo: Archivo): String {
    val inicio = TimeSource.Monotonic.markNow()

    println("Iniciando descarga de ${archivo.nombre}")

    val partes = archivo.tamano

    for (parte in 1..partes) {
        delay(1000L * 1024 / archivo.velocidad)

        val porcentaje = parte * 100 / partes

        println("${archivo.nombre}: $porcentaje %")
    }

    val tiempo = inicio.elapsedNow()

    return "${archivo.nombre}: descarga completada en $tiempo"
}

fun main() = runBlocking {
    val archivos = listOf(
        Archivo("documento.pdf", 5, 2),
        Archivo("imagen.zip", 8, 4),
        Archivo("video.mp4", 12, 3)
    )

    val inicio = TimeSource.Monotonic.markNow()

    val descargas = archivos.map { archivo ->
        async {
            descargarArchivo(archivo)
        }
    }

    val resultados = descargas.awaitAll()

    println()
    println("=== DESCARGAS FINALIZADAS ===")

    resultados.forEach {
        println(it)
    }

    println()
    println("Tiempo total: ${inicio.elapsedNow()}")
}
```

En esta simulación, `tamano` representa el número de megabytes que se descargan y `velocidad` los megabytes por segundo.

Cada megabyte se representa mediante una parte de la descarga.

Las tres descargas se inician concurrentemente mediante `async`.

---

## Ejercicio 15. Proyecto: Sistema de procesamiento de tareas

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.channels.*

data class Tarea(
    val id: Int,
    val descripcion: String,
    val tiempoProcesamiento: Long
)

fun main() = runBlocking {
    val canal = Channel<Tarea>()

    val tareas = listOf(
        Tarea(1, "Procesar pedido", 2000),
        Tarea(2, "Generar informe", 3000),
        Tarea(3, "Enviar notificación", 1000),
        Tarea(4, "Actualizar inventario", 2500),
        Tarea(5, "Generar factura", 1500),
        Tarea(6, "Enviar correo", 2000),
        Tarea(7, "Actualizar catálogo", 3000),
        Tarea(8, "Procesar devolución", 1000),
        Tarea(9, "Comprobar pagos", 2500),
        Tarea(10, "Cerrar pedidos", 1500)
    )

    var tareasProcesadas = 0

    val productor = launch {
        for (tarea in tareas) {
            println("Generando tarea ${tarea.id}: ${tarea.descripcion}")

            canal.send(tarea)
        }

        println("Todas las tareas han sido enviadas.")

        canal.close()
    }

    val consumidores = List(3) { indice ->
        launch {
            for (tarea in canal) {
                println(
                    "Consumidor ${indice + 1}: " +
                    "procesando tarea ${tarea.id} - ${tarea.descripcion}"
                )

                delay(tarea.tiempoProcesamiento)

                println(
                    "Consumidor ${indice + 1}: " +
                    "tarea ${tarea.id} completada"
                )

                tareasProcesadas++
            }
        }
    }

    productor.join()

    consumidores.joinAll()

    println()
    println("=== RESULTADO ===")
    println("Tareas procesadas: $tareasProcesadas")
}
```

El canal permite distribuir las tareas entre los tres consumidores.

Cada consumidor procesa una tarea cada vez, pero los tres pueden trabajar concurrentemente.

La variable `tareasProcesadas` se incrementa desde diferentes corrutinas. En este ejemplo, cada incremento se realiza después de un `delay`, pero eso no garantiza por sí solo la seguridad de una variable compartida en cualquier situación.

Una alternativa más robusta sería utilizar un `AtomicInteger` o proteger el incremento mediante un `Mutex`.

### Ampliación: cancelación por tiempo máximo

Podemos limitar el tiempo de ejecución utilizando `withTimeout`.

Por ejemplo, podemos envolver el procesamiento en un bloque con un límite de diez segundos:

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.channels.*

fun main() = runBlocking {
    val canal = Channel<Int>()

    try {
        withTimeout(10_000) {
            val productor = launch {
                for (numero in 1..20) {
                    canal.send(numero)
                    delay(200)
                }

                canal.close()
            }

            val consumidores = List(3) { indice ->
                launch {
                    for (tarea in canal) {
                        println("Consumidor ${indice + 1}: tarea $tarea")

                        delay(2000)
                    }
                }
            }

            productor.join()
            consumidores.joinAll()
        }

    } catch (exception: TimeoutCancellationException) {
        println("Se ha superado el tiempo máximo de ejecución.")
    }

    println("Programa finalizado.")
}
```

Cuando se supera el tiempo establecido, `withTimeout` cancela la ejecución de su bloque y de las corrutinas que dependen de él.

---

# Observaciones finales

Al resolver los ejercicios conviene tener presentes las siguientes diferencias:

| Necesidad | Elemento recomendado |
|---|---|
| Iniciar una tarea sin obtener un resultado | `launch` |
| Iniciar una tarea que devuelve un resultado | `async` |
| Esperar a una corrutina | `join()` |
| Esperar y obtener un resultado | `await()` |
| Esperar a varias corrutinas | `joinAll()` |
| Obtener los resultados de varias corrutinas | `awaitAll()` |
| Suspender una corrutina durante un tiempo | `delay()` |
| Cambiar temporalmente de contexto | `withContext()` |
| Crear un ámbito estructurado | `coroutineScope` |
| Supervisar corrutinas hijas de forma independiente | `supervisorScope` |
| Cancelar una corrutina | `cancel()` |
| Cancelar y esperar a que termine | `cancelAndJoin()` |
| Proteger un recurso compartido | `Mutex` |
| Comunicar corrutinas | `Channel` |

Es importante recordar que `delay()` suspende una corrutina, mientras que `Thread.sleep()` bloquea el hilo.

También debemos recordar que `runBlocking` está pensado principalmente para servir de puente entre código secuencial y código con corrutinas, por ejemplo, en programas de consola y pruebas. En una aplicación Android no debemos utilizarlo para ejecutar operaciones desde el hilo principal.