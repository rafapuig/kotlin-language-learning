# Corrutinas en Kotlin

## 1. Concurrencia y asincronía

En programación, cuando desarrollamos una aplicación, normalmente ejecutamos las instrucciones de forma secuencial: cada instrucción comienza cuando ha terminado la anterior.

Sin embargo, hay situaciones en las que resulta interesante realizar varias tareas de manera concurrente o ejecutar determinadas operaciones sin bloquear el resto del programa.

Por ejemplo:

- Descargar información de Internet mientras seguimos utilizando la aplicación.
- Leer un archivo mientras se realizan otras operaciones.
- Consultar una base de datos sin bloquear la interfaz gráfica.
- Realizar varios cálculos independientes al mismo tiempo.

Para comprender cómo podemos abordar estas situaciones, debemos distinguir dos conceptos.

### Concurrencia

La concurrencia consiste en gestionar varias tareas de manera que sus ejecuciones puedan solaparse en el tiempo.

No implica necesariamente que las tareas se ejecuten simultáneamente. Un procesador puede alternar entre distintas tareas, dando la impresión de que se ejecutan al mismo tiempo.

### Paralelismo

El paralelismo implica que varias tareas se ejecutan realmente al mismo tiempo, utilizando distintos núcleos o unidades de procesamiento.

Por tanto:

- La concurrencia permite gestionar varias tareas que progresan de forma solapada.
- El paralelismo permite ejecutar varias tareas simultáneamente.

### Programación asíncrona

La programación asíncrona permite iniciar una operación que puede tardar en completarse y continuar ejecutando otras instrucciones sin tener que esperar a que finalice.

Por ejemplo, cuando una aplicación solicita información a un servidor, no tiene sentido mantener bloqueada toda la aplicación mientras llega la respuesta.

La operación puede iniciarse y, cuando termine, se procesará el resultado.

Las corrutinas de Kotlin facilitan enormemente la programación concurrente y asíncrona.

---

## 2. Hilos en Kotlin/JVM

Una de las formas tradicionales de ejecutar tareas concurrentemente en la plataforma JVM es mediante hilos (*threads*).

Un hilo representa una secuencia independiente de ejecución dentro de un proceso.

Podemos crear un hilo utilizando la clase `Thread`.

```kotlin
fun main() {
    println("Inicio del programa")

    val thread = Thread {
        println("Comienza la tarea secundaria")

        Thread.sleep(2000)

        println("Finaliza la tarea secundaria")
    }

    thread.start()

    println("El programa continúa ejecutándose")

    thread.join()

    println("Fin del programa")
}
```

En este ejemplo:

1. Creamos un hilo mediante `Thread`.
2. Indicamos el código que queremos ejecutar en ese hilo.
3. Invocamos `start()` para iniciar su ejecución.
4. El programa principal continúa ejecutándose mientras el nuevo hilo realiza su trabajo.
5. Invocamos `join()` para esperar a que termine el hilo secundario.

### El problema de los hilos

Aunque los hilos permiten ejecutar tareas concurrentemente, tienen algunos inconvenientes:

- Crear y gestionar muchos hilos consume recursos.
- Cada hilo necesita memoria para su pila de ejecución.
- Cambiar entre hilos tiene un coste.
- La coordinación entre hilos puede resultar complicada.
- Gestionar correctamente su ciclo de vida puede ser difícil.

Además, cuando una operación necesita esperar, por ejemplo, a que termine una lectura de disco, el hilo puede permanecer bloqueado durante ese tiempo.

Podemos utilizar mecanismos de sincronización para coordinar los hilos, pero esto aumenta la complejidad del programa.

Las corrutinas ofrecen una alternativa más ligera y sencilla para gestionar este tipo de operaciones.

---

## 3. Qué son las corrutinas

Las corrutinas son unidades de ejecución ligeras que permiten escribir código concurrente y asíncrono de una manera secuencial y legible.

A diferencia de los hilos, las corrutinas no necesitan disponer de un hilo exclusivo durante toda su ejecución.

Una corrutina puede suspender temporalmente su ejecución y permitir que otras corrutinas continúen trabajando.

Cuando la operación que estaba esperando termina, la corrutina puede reanudar su ejecución.

### Corrutinas frente a hilos

| Hilos | Corrutinas |
|---|---|
| Son gestionados por el sistema operativo y la JVM. | Son gestionadas por la biblioteca de corrutinas. |
| Tienen un coste de creación y gestión mayor. | Son mucho más ligeras. |
| Un hilo puede permanecer bloqueado. | Una corrutina puede suspenderse sin bloquear el hilo. |
| La gestión de muchos hilos puede resultar costosa. | Podemos gestionar muchas corrutinas con pocos hilos. |
| Su ejecución está asociada a un hilo mientras se ejecuta. | Pueden reanudarse en otro hilo según el dispatcher. |

Es importante entender que las corrutinas no sustituyen a los hilos.

Las corrutinas necesitan hilos para ejecutar sus instrucciones. La diferencia está en cómo se organizan y gestionan las tareas.

### Suspensión frente a bloqueo

Esta es una de las características fundamentales de las corrutinas.

Cuando un hilo se bloquea, deja de estar disponible para ejecutar otras tareas hasta que termina la operación que lo ha bloqueado.

Cuando una corrutina se suspende, deja de ejecutar temporalmente sus instrucciones, pero el hilo que estaba utilizando queda disponible para ejecutar otras tareas.

Por ejemplo:

```kotlin
Thread.sleep(2000)
```

Bloquea el hilo durante dos segundos.

En cambio:

```kotlin
delay(2000)
```

Suspende la corrutina durante dos segundos sin bloquear el hilo.

La función `delay()` pertenece a la biblioteca de corrutinas de Kotlin.

---

## 4. Dependencias y configuración del proyecto

Las corrutinas no forman parte de la biblioteca estándar de Kotlin. Para utilizarlas necesitamos añadir la biblioteca `kotlinx.coroutines`.

En un proyecto Gradle con Kotlin DSL, añadiremos la siguiente dependencia al archivo `build.gradle.kts` del módulo correspondiente:

```kotlin
dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:<version>")
}
```

Debemos sustituir `<version>` por una versión estable de la biblioteca compatible con nuestro proyecto.

Esta dependencia proporciona las principales herramientas para trabajar con corrutinas:

- `runBlocking`
- `launch`
- `async`
- `delay`
- `withContext`
- `CoroutineScope`
- `Dispatchers`
- `Job`

En aplicaciones Android, normalmente también utilizaremos las integraciones específicas de corrutinas proporcionadas por las bibliotecas de Android y Jetpack.

---

## 5. Nuestra primera corrutina: runBlocking y launch

Para crear y ejecutar corrutinas necesitamos disponer de un ámbito de corrutinas (*CoroutineScope*).

Un ámbito define el contexto en el que se ejecutan las corrutinas y permite gestionar su ciclo de vida.

Una de las funciones que permite crear un ámbito es `runBlocking`.

### runBlocking

La función `runBlocking` crea una corrutina y bloquea el hilo que la invoca hasta que termina su ejecución y la de todas sus corrutinas hijas.

Es especialmente útil en programas de consola y ejemplos didácticos para poder utilizar corrutinas desde una función `main` que no es suspendible.

```kotlin
import kotlinx.coroutines.*

fun main() {
    runBlocking {
        println("Inicio de la corrutina")

        delay(2000)

        println("Fin de la corrutina")
    }

    println("Fin del programa")
}
```

En este ejemplo:

1. Se invoca `runBlocking`.
2. Se ejecuta el código contenido en su bloque.
3. La función `delay()` suspende la corrutina durante dos segundos.
4. Cuando termina la suspensión, la ejecución continúa.
5. Al finalizar `runBlocking`, el programa principal puede continuar.

La salida será:

```text
Inicio de la corrutina
Fin de la corrutina
Fin del programa
```

**Importante:** `runBlocking` bloquea el hilo llamante. No debemos utilizarlo indiscriminadamente en aplicaciones con interfaz gráfica, porque podría bloquear el hilo encargado de actualizarla.

### launch

Dentro de un ámbito de corrutinas podemos crear nuevas corrutinas utilizando `launch`.

Esta función inicia una nueva corrutina y devuelve un objeto `Job`, que representa una tarea que podemos gestionar.

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    println("Inicio del programa")

    launch {
        println("Comienza la tarea secundaria")

        delay(2000)

        println("Finaliza la tarea secundaria")
    }

    println("El programa continúa")
}
```

La función `launch` no espera a que termine la corrutina que crea. Devuelve inmediatamente un objeto `Job`.

Sin embargo, existe un detalle importante: `runBlocking` no termina hasta que hayan terminado todas las corrutinas hijas que se hayan creado dentro de su ámbito.

En este ejemplo, aunque no llamemos a `join()`, el programa esperará a que termine la tarea secundaria.

### El objeto Job

El objeto `Job` representa una corrutina y permite controlar su ejecución.

Podemos utilizarlo para:

- Esperar a que termine.
- Cancelar su ejecución.
- Consultar su estado.

Por ejemplo:

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    val job = launch {
        println("Comienza la tarea")

        delay(2000)

        println("Finaliza la tarea")
    }

    println("Esperando a que termine la tarea")

    job.join()

    println("La tarea ha terminado")
}
```

La función `join()` suspende la corrutina que la invoca hasta que termina la corrutina representada por el `Job`.

A diferencia de `Thread.join()`, no bloquea el hilo.

---

## 6. Funciones suspend

Una función suspendible es una función que puede suspender su ejecución sin bloquear el hilo.

En Kotlin, declaramos una función suspendible utilizando la palabra reservada `suspend`.

Por ejemplo:

```kotlin
import kotlinx.coroutines.*

suspend fun realizarTarea() {
    println("Comienza la tarea")

    delay(2000)

    println("Finaliza la tarea")
}

fun main() = runBlocking {
    realizarTarea()
}
```

La función `realizarTarea()` es suspendible porque está declarada con `suspend` y utiliza `delay()`.

### ¿Dónde podemos invocar una función suspend?

Una función suspendible puede invocarse:

- Desde otra función suspendible.
- Desde una corrutina.

Por ejemplo:

```kotlin
import kotlinx.coroutines.*

suspend fun descargarDatos() {
    println("Descargando datos...")

    delay(2000)

    println("Datos descargados")
}

suspend fun procesarDatos() {
    descargarDatos()

    println("Procesando datos...")
}

fun main() = runBlocking {
    procesarDatos()
}
```

Observa que `procesarDatos()` también debe declararse como `suspend`, porque invoca a `descargarDatos()`.

### ¿Qué significa realmente suspend?

La palabra `suspend` no significa que la función vaya a ejecutarse necesariamente en otro hilo.

Tampoco significa que su ejecución vaya a ser automáticamente asíncrona.

Indica que la función puede suspender su ejecución y reanudarla posteriormente.

Por ejemplo, una función suspendible puede realizar una operación que tarde varios segundos y, mientras espera, permitir que otras corrutinas utilicen el hilo.

La función `delay()` es un ejemplo de función suspendible.

---

## 7. Esperar resultados: async y await

Hasta ahora hemos utilizado `launch` para iniciar corrutinas que realizan tareas sin devolver directamente un resultado.

Pero, ¿qué sucede cuando necesitamos obtener el resultado de una operación?

Para ello disponemos de `async` y `await`.

### async

La función `async` crea una nueva corrutina y devuelve un objeto `Deferred`.

Un objeto `Deferred` representa un resultado que estará disponible en el futuro.

Es similar a `Job`, pero además permite obtener el resultado de la ejecución.

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    val deferred = async {
        println("Calculando resultado...")

        delay(2000)

        42
    }

    println("La operación se ha iniciado")

    val resultado = deferred.await()

    println("El resultado es: $resultado")
}
```

En este ejemplo:

1. `async` inicia una corrutina.
2. La corrutina realiza una operación que tarda dos segundos.
3. Mientras tanto, el programa principal puede continuar.
4. Cuando necesitamos el resultado, invocamos `await()`.
5. `await()` suspende la corrutina que lo invoca hasta que el resultado está disponible.

### Diferencia entre launch y async

| launch | async |
|---|---|
| Crea una corrutina. | Crea una corrutina. |
| Devuelve un `Job`. | Devuelve un `Deferred`. |
| No proporciona un resultado. | Proporciona un resultado. |
| Se utiliza para ejecutar tareas. | Se utiliza para ejecutar tareas que devuelven un resultado. |
| Podemos esperar con `join()`. | Podemos obtener el resultado con `await()`. |

### Ejecutar operaciones concurrentemente

Una de las ventajas de `async` es que podemos iniciar varias operaciones y esperar a que todas terminen.

```kotlin
import kotlinx.coroutines.*

suspend fun obtenerNombre(): String {
    delay(2000)
    return "Ana"
}

suspend fun obtenerEdad(): Int {
    delay(3000)
    return 25
}

fun main() = runBlocking {
    val nombre = async {
        obtenerNombre()
    }

    val edad = async {
        obtenerEdad()
    }

    println("Esperando resultados...")

    val resultadoNombre = nombre.await()
    val resultadoEdad = edad.await()

    println("Nombre: $resultadoNombre")
    println("Edad: $resultadoEdad")
}
```

Las dos operaciones comienzan sin esperar a que termine la otra.

Por tanto, el tiempo total de espera será aproximadamente de tres segundos, en lugar de cinco.

Esto es posible porque las operaciones se ejecutan concurrentemente y utilizan `delay()`, que suspende las corrutinas sin bloquear el hilo.

---

## 8. Contextos y dispatchers

Hasta ahora hemos creado corrutinas sin preocuparnos demasiado por el hilo en el que se ejecutaban.

Sin embargo, en aplicaciones reales es importante decidir dónde queremos ejecutar determinadas operaciones.

Por ejemplo:

- Operaciones que requieren mucho procesamiento.
- Operaciones de entrada y salida.
- Operaciones que necesitan ejecutarse en el hilo principal de una aplicación gráfica.

Para ello utilizamos los contextos y los dispatchers.

### CoroutineContext

Cada corrutina dispone de un contexto de ejecución representado por `CoroutineContext`.

El contexto contiene información que determina cómo se ejecuta y gestiona la corrutina.

Entre sus elementos podemos encontrar:

- El dispatcher que determina dónde se ejecuta la corrutina.
- El `Job` que representa su ciclo de vida.
- Otros elementos relacionados con su ejecución.

Podemos consultar el contexto de una corrutina mediante `coroutineContext`.

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    println("Contexto: $coroutineContext")
}
```

### Dispatchers

Un dispatcher determina qué hilo o conjunto de hilos se utiliza para ejecutar las corrutinas.

Kotlin proporciona varios dispatchers predefinidos.

#### Dispatchers.Default

Está pensado para operaciones que requieren capacidad de procesamiento de CPU.

Por ejemplo:

- Realizar cálculos matemáticos.
- Procesar grandes cantidades de datos.
- Ejecutar algoritmos.
- Transformar información.

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    launch(Dispatchers.Default) {
        println("Ejecutando en Default: ${Thread.currentThread().name}")
    }
}
```

#### Dispatchers.IO

Está pensado principalmente para operaciones de entrada y salida que pueden bloquear un hilo.

Por ejemplo:

- Leer archivos.
- Escribir archivos.
- Realizar operaciones bloqueantes de red.
- Acceder a determinados recursos externos mediante API bloqueantes.

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    launch(Dispatchers.IO) {
        println("Ejecutando en IO: ${Thread.currentThread().name}")
    }
}
```

No debemos confundir las operaciones de entrada y salida bloqueantes con las API que ya proporcionan funciones suspendibles.

Una operación de red implementada mediante una API realmente asíncrona no necesita necesariamente utilizar `Dispatchers.IO`.

#### Dispatchers.Main

Está pensado para ejecutar operaciones en el hilo principal de una aplicación.

En Android, este dispatcher permite ejecutar código que interactúa con la interfaz gráfica.

Por ejemplo:

```kotlin
launch(Dispatchers.Main) {
    // Actualizar elementos de la interfaz
}
```

`Dispatchers.Main` necesita una integración que proporcione ese dispatcher.

En Android está disponible gracias a la integración de corrutinas correspondiente.

En un programa de consola convencional no está instalado por defecto, por lo que intentar utilizarlo puede producir una excepción.

#### Dispatchers.Unconfined

Es un dispatcher especial cuyo comportamiento es diferente al de los anteriores.

La corrutina comienza ejecutándose en el hilo que la inicia y continúa en ese mismo hilo hasta que se suspende.

Después de una suspensión, puede reanudarse en el hilo que complete la operación suspendida.

Por tanto, no debemos utilizarlo como un dispatcher general para decidir en qué hilo queremos ejecutar nuestras tareas.

### Herencia del contexto

Cuando creamos una corrutina dentro de otra, normalmente hereda su contexto.

Por ejemplo:

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking(Dispatchers.Default) {
    launch {
        println("Hilo de la corrutina hija: ${Thread.currentThread().name}")
    }
}
```

La corrutina creada mediante `launch` hereda el dispatcher de la corrutina padre.

También podemos especificar otro dispatcher al crear una corrutina:

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    launch(Dispatchers.Default) {
        println("Ejecutando en Default")
    }

    launch(Dispatchers.IO) {
        println("Ejecutando en IO")
    }
}
```

Esto permite ejecutar diferentes tareas utilizando los dispatchers más adecuados.

**Importante:** un dispatcher no representa necesariamente un hilo concreto. Puede utilizar un conjunto de hilos y una misma corrutina puede ejecutarse en diferentes hilos a lo largo de su vida.

---

## 9. Cambio de contexto con withContext

En ocasiones no queremos crear una nueva corrutina, sino cambiar temporalmente el contexto en el que se ejecuta una operación.

Para ello utilizamos `withContext`.

Esta función permite ejecutar un bloque de código con un contexto diferente y devolver su resultado.

```kotlin
import kotlinx.coroutines.*

suspend fun calcularResultado(): Int {
    return withContext(Dispatchers.Default) {
        println("Calculando en: ${Thread.currentThread().name}")

        var resultado = 0

        for (i in 1..100_000_000) {
            resultado += i % 10
        }

        resultado
    }
}

fun main() = runBlocking {
    println("Hilo principal: ${Thread.currentThread().name}")

    val resultado = calcularResultado()

    println("Resultado: $resultado")
    println("Hilo actual: ${Thread.currentThread().name}")
}
```

En este ejemplo:

1. La función `calcularResultado()` invoca `withContext`.
2. El bloque se ejecuta utilizando `Dispatchers.Default`.
3. Cuando termina el cálculo, `withContext` devuelve el resultado.
4. La ejecución continúa en el contexto que tenía la corrutina antes de invocar `withContext`.

La función `withContext` es suspendible, por lo que no bloquea el hilo mientras espera a que termine la operación.

### launch frente a withContext

| launch | withContext |
|---|---|
| Crea una nueva corrutina. | Ejecuta un bloque suspendible con otro contexto. |
| Devuelve un `Job`. | Devuelve el resultado del bloque. |
| Se utiliza para iniciar tareas independientes. | Se utiliza para cambiar temporalmente el contexto. |
| No devuelve directamente el resultado del bloque. | Devuelve el resultado cuando termina. |

---

## 10. Gestión de ámbitos: CoroutineScope y Structured Concurrency

Cuando creamos corrutinas debemos controlar su ciclo de vida.

Una aplicación puede crear muchas corrutinas y necesitamos asegurarnos de que no continúen ejecutándose cuando ya no son necesarias.

Para ello Kotlin utiliza el concepto de ámbito de corrutinas (*CoroutineScope*).

### CoroutineScope

Un `CoroutineScope` representa el ámbito dentro del cual se ejecutan las corrutinas.

Cuando creamos una corrutina mediante `launch` o `async`, normalmente lo hacemos desde un ámbito.

Por ejemplo:

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    launch {
        println("Primera corrutina")
    }

    launch {
        println("Segunda corrutina")
    }
}
```

En este ejemplo, ambas corrutinas pertenecen al ámbito de `runBlocking`.

Cuando termina el bloque de `runBlocking`, todas las corrutinas hijas deben haber terminado.

### Structured Concurrency

La concurrencia estructurada (*Structured Concurrency*) es un principio fundamental de las corrutinas de Kotlin.

Consiste en organizar las corrutinas dentro de una jerarquía de ámbitos y relaciones padre-hijo.

Esto permite controlar su ciclo de vida de una forma predecible.

Sus principales características son:

- Una corrutina puede crear corrutinas hijas.
- El ámbito padre no termina hasta que terminan sus corrutinas hijas.
- La cancelación de una corrutina padre se propaga a sus hijas.
- Los errores de las corrutinas pueden propagarse a sus padres, dependiendo de la estructura y del tipo de ámbito.

### coroutineScope

La función `coroutineScope` permite crear un nuevo ámbito de corrutinas dentro de una función suspendible.

El ámbito no termina hasta que hayan terminado todas las corrutinas hijas.

```kotlin
import kotlinx.coroutines.*

suspend fun realizarTareas() = coroutineScope {
    launch {
        delay(2000)
        println("Primera tarea terminada")
    }

    launch {
        delay(3000)
        println("Segunda tarea terminada")
    }

    println("Se han iniciado las tareas")
}

fun main() = runBlocking {
    realizarTareas()

    println("Todas las tareas han terminado")
}
```

Aunque `realizarTareas()` no espera explícitamente a las corrutinas mediante `join()`, `coroutineScope` garantiza que no terminará hasta que finalicen todas sus corrutinas hijas.

### Diferencia entre runBlocking y coroutineScope

| runBlocking | coroutineScope |
|---|---|
| Bloquea el hilo que lo invoca. | Suspende la corrutina que lo invoca. |
| Puede utilizarse desde una función normal. | Es una función suspendible. |
| Crea un ámbito de corrutinas. | Crea un ámbito de corrutinas. |
| Espera a que terminen sus corrutinas hijas. | Espera a que terminen sus corrutinas hijas. |

### supervisorScope

Existe otro ámbito denominado `supervisorScope`.

Su principal diferencia respecto a `coroutineScope` está relacionada con la propagación de excepciones.

En un `coroutineScope`, una excepción no controlada de una corrutina hija provoca normalmente la cancelación del ámbito y de sus otras corrutinas hijas.

En un `supervisorScope`, el fallo de una corrutina hija no provoca automáticamente la cancelación de las demás.

Esto resulta útil cuando tenemos varias tareas independientes y queremos que el fallo de una no interrumpa las otras.

---

## 11. Cancelación y excepciones

En ocasiones necesitamos cancelar una corrutina porque la operación ya no es necesaria.

Por ejemplo:

- El usuario abandona una pantalla.
- Se cancela una descarga.
- Una operación supera el tiempo permitido.
- Se inicia una nueva operación que sustituye a la anterior.

Las corrutinas permiten cancelar su ejecución mediante el objeto `Job`.

### Cancelar una corrutina

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    val job = launch {
        repeat(10) { numero ->
            println("Ejecutando tarea: $numero")
            delay(500)
        }
    }

    delay(1600)

    println("Cancelando la tarea")

    job.cancel()
    job.join()

    println("Programa finalizado")
}
```

En este ejemplo:

1. Creamos una corrutina que ejecuta diez iteraciones.
2. Cada iteración espera medio segundo.
3. Después de 1,6 segundos solicitamos su cancelación.
4. La corrutina deja de ejecutarse.
5. `join()` espera a que finalice completamente.

### Cancelación cooperativa

La cancelación de las corrutinas es cooperativa.

Esto significa que una corrutina debe llegar a un punto en el que pueda comprobar que ha sido cancelada.

Muchas funciones suspendibles, como `delay()`, comprueban automáticamente el estado de cancelación.

Por eso, en el ejemplo anterior, la corrutina puede cancelarse sin necesidad de escribir ninguna comprobación adicional.

Sin embargo, si realizamos un cálculo intensivo sin utilizar funciones suspendibles, debemos comprobar periódicamente si la corrutina sigue activa.

Podemos utilizar la propiedad `isActive`:

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    val job = launch(Dispatchers.Default) {
        var contador = 0

        while (isActive) {
            contador++
        }

        println("Contador: $contador")
    }

    delay(100)

    println("Cancelando tarea")

    job.cancelAndJoin()
}
```

La propiedad `isActive` permite comprobar si la corrutina continúa activa.

La función `cancelAndJoin()` solicita la cancelación y espera a que termine.

### Manejo de excepciones

Al igual que ocurre con cualquier otro código, una corrutina puede producir excepciones.

Podemos utilizar `try-catch` para gestionarlas:

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    launch {
        try {
            println("Comienza la tarea")

            delay(1000)

            throw IllegalStateException("Se ha producido un error")

        } catch (exception: IllegalStateException) {
            println("Error: ${exception.message}")
        }
    }
}
```

En este ejemplo, la excepción se captura dentro de la propia corrutina.

Es importante no capturar y consumir accidentalmente `CancellationException`, ya que es la excepción que utilizan las corrutinas para implementar la cancelación.

Si necesitamos capturar excepciones de manera genérica, debemos preservar el comportamiento de cancelación:

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    launch {
        try {
            realizarOperacion()
        } catch (exception: CancellationException) {
            throw exception
        } catch (exception: Exception) {
            println("Se ha producido un error: ${exception.message}")
        }
    }
}

suspend fun realizarOperacion() {
    delay(1000)
    throw IllegalStateException("Error en la operación")
}
```

### CoroutineExceptionHandler

También podemos utilizar `CoroutineExceptionHandler` para gestionar determinadas excepciones no controladas de las corrutinas.

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    val handler = CoroutineExceptionHandler { _, exception ->
        println("Se ha producido un error: ${exception.message}")
    }

    val scope = CoroutineScope(SupervisorJob() + handler)

    scope.launch {
        delay(1000)

        throw IllegalStateException("Error inesperado")
    }

    delay(1500)

    scope.cancel()
}
```

En este ejemplo:

1. Creamos un `CoroutineExceptionHandler`.
2. Creamos un ámbito con un `SupervisorJob` y el manejador.
3. Iniciamos una corrutina.
4. La corrutina produce una excepción que no captura.
5. El manejador recibe la excepción y muestra un mensaje.

El uso de `SupervisorJob` permite que el fallo de una corrutina hija no cancele automáticamente a las demás corrutinas del mismo ámbito.

---

## 12. Coordinación y comunicación entre corrutinas

En aplicaciones concurrentes es frecuente que varias corrutinas necesiten coordinarse o compartir información.

Kotlin proporciona diferentes mecanismos para resolver estas situaciones.

### Esperar a varias corrutinas

Cuando utilizamos `launch`, podemos esperar a que varias corrutinas terminen mediante `joinAll()`.

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    val tarea1 = launch {
        delay(2000)
        println("Tarea 1 terminada")
    }

    val tarea2 = launch {
        delay(3000)
        println("Tarea 2 terminada")
    }

    val tarea3 = launch {
        delay(1000)
        println("Tarea 3 terminada")
    }

    joinAll(tarea1, tarea2, tarea3)

    println("Todas las tareas han terminado")
}
```

La función `joinAll()` suspende la corrutina que la invoca hasta que hayan terminado todas las corrutinas indicadas.

Cuando trabajamos con `async`, podemos utilizar `awaitAll()` para esperar a que todas las operaciones devuelvan sus resultados.

```kotlin
import kotlinx.coroutines.*

fun main() = runBlocking {
    val resultados = awaitAll(
        async {
            delay(2000)
            "Resultado 1"
        },
        async {
            delay(1000)
            "Resultado 2"
        },
        async {
            delay(3000)
            "Resultado 3"
        }
    )

    resultados.forEach {
        println(it)
    }
}
```

### Mutex

Cuando varias corrutinas acceden a un mismo recurso compartido, puede ser necesario garantizar que determinadas operaciones se ejecuten de forma exclusiva.

Para ello podemos utilizar `Mutex`.

Un `Mutex` permite que solamente una corrutina acceda simultáneamente a una sección crítica.

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.sync.*

fun main() = runBlocking {
    val mutex = Mutex()
    var contador = 0

    val tareas = List(100) {
        launch {
            repeat(1000) {
                mutex.withLock {
                    contador++
                }
            }
        }
    }

    tareas.joinAll()

    println("Contador final: $contador")
}
```

En este ejemplo:

1. Creamos un contador compartido.
2. Creamos cien corrutinas.
3. Cada corrutina incrementa el contador mil veces.
4. Utilizamos `mutex.withLock` para garantizar que el incremento se realice de forma exclusiva.
5. Esperamos a que terminen todas las corrutinas.
6. Mostramos el resultado.

El resultado será:

```text
Contador final: 100000
```

Sin el `Mutex`, varias corrutinas podrían modificar el contador simultáneamente y obtenerse un resultado incorrecto.

### Channel

Los canales (*Channels*) permiten que diferentes corrutinas intercambien información.

Podemos entender un canal como una estructura que permite enviar y recibir valores de forma segura entre corrutinas.

Para utilizar canales necesitamos importar:

```kotlin
import kotlinx.coroutines.channels.*
```

Veamos un ejemplo:

```kotlin
import kotlinx.coroutines.*
import kotlinx.coroutines.channels.*

fun main() = runBlocking {
    val channel = Channel<Int>()

    launch {
        for (numero in 1..5) {
            println("Enviando: $numero")

            channel.send(numero)

            delay(500)
        }

        channel.close()
    }

    launch {
        for (numero in channel) {
            println("Recibido: $numero")
        }
    }
}
```

En este ejemplo:

1. Creamos un canal de enteros.
2. Una corrutina envía cinco números.
3. Otra corrutina recibe los números.
4. La función `send()` permite enviar información.
5. La recepción mediante `for` permite recorrer los valores que llegan al canal.
6. Cuando terminan los envíos, cerramos el canal mediante `close()`.

Por defecto, un canal creado mediante `Channel()` utiliza una capacidad de cero elementos (*rendezvous*). Esto significa que el envío y la recepción deben coordinarse: `send()` se suspende hasta que otra corrutina recibe el elemento.

Los canales son especialmente útiles cuando queremos separar la producción de información de su consumo.

---

## Resumen

| Elemento | Función |
|---|---|
| `runBlocking` | Crea un ámbito y bloquea el hilo llamante hasta que termina. |
| `launch` | Inicia una corrutina que devuelve un `Job`. |
| `async` | Inicia una corrutina que devuelve un `Deferred`. |
| `Job` | Representa una corrutina y permite gestionar su ciclo de vida. |
| `Deferred` | Representa un resultado que estará disponible en el futuro. |
| `join()` | Espera a que termine una corrutina. |
| `await()` | Espera y obtiene el resultado de una corrutina. |
| `delay()` | Suspende una corrutina durante un tiempo sin bloquear el hilo. |
| `suspend` | Declara una función que puede suspender su ejecución. |
| `CoroutineScope` | Define un ámbito de ejecución para las corrutinas. |
| `coroutineScope` | Crea un ámbito suspendible que espera a sus corrutinas hijas. |
| `supervisorScope` | Crea un ámbito en el que los fallos de las hijas no se propagan automáticamente a las demás. |
| `Dispatchers.Default` | Dispatcher orientado a operaciones de procesamiento. |
| `Dispatchers.IO` | Dispatcher orientado a operaciones de entrada y salida bloqueantes. |
| `Dispatchers.Main` | Dispatcher destinado al hilo principal de aplicaciones con interfaz gráfica. |
| `Dispatchers.Unconfined` | Dispatcher especial que no mantiene una política fija de hilo. |
| `withContext()` | Ejecuta un bloque con un contexto diferente y devuelve su resultado. |
| `cancel()` | Solicita la cancelación de una corrutina. |
| `cancelAndJoin()` | Solicita la cancelación y espera a que termine. |
| `CoroutineExceptionHandler` | Permite gestionar determinadas excepciones no controladas. |
| `joinAll()` | Espera a que terminen varias corrutinas. |
| `awaitAll()` | Espera a que terminen varias operaciones y obtiene sus resultados. |
| `Mutex` | Permite proteger el acceso concurrente a recursos compartidos. |
| `Channel` | Permite intercambiar información entre corrutinas. |