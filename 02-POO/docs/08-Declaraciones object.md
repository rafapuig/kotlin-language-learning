# Declaraciones y expresiones `object` en Kotlin

## 1. Introducción

En Kotlin podemos crear objetos directamente, sin necesidad de definir previamente una clase y crear después una instancia de ella.

Para ello utilizamos la palabra reservada `object`.

Kotlin proporciona dos construcciones principales:

- **Declaraciones `object`:** permiten definir un objeto con nombre que se crea automáticamente y del que existe una única instancia.
- **Expresiones `object`:** permiten crear objetos anónimos, es decir, objetos para los que no necesitamos declarar previamente una clase con nombre.

Además, las declaraciones `object` pueden aparecer dentro de otras clases u objetos, y las expresiones `object` pueden extender clases o implementar interfaces.

Vamos a estudiar estas posibilidades por separado.

---

## 2. Declaraciones `object`

Una declaración `object` define directamente un objeto con nombre.

Su sintaxis básica es:

```kotlin
object ObjectName {
    // Properties and functions
}
```

Por ejemplo:

```kotlin
object AppConfig {
    val applicationName = "Mi aplicación"
    val version = "1.0"

    fun showInfo() {
        println("Aplicación: $applicationName")
        println("Versión: $version")
    }
}
```

En este ejemplo hemos declarado un objeto llamado `AppConfig` que contiene dos propiedades y una función.

Podemos utilizar directamente sus miembros a través del nombre del objeto:

```kotlin
fun main() {
    println(AppConfig.applicationName)
    println(AppConfig.version)

    AppConfig.showInfo()
}
```

No necesitamos crear una instancia de `AppConfig` ni invocar un constructor.

Tampoco podemos hacer lo siguiente:

```kotlin
val config = AppConfig()
```

Esto produciría un error porque `AppConfig` no es una clase de la que podamos crear instancias, sino el nombre de un objeto que ya existe.

### 2.1. Declaraciones `object` frente a clases

Para entender mejor esta diferencia, podemos comparar una clase convencional con una declaración `object`.

Con una clase:

```kotlin
class User {
    var name = ""
}

fun main() {
    val firstUser = User()
    val secondUser = User()

    firstUser.name = "Ana"
    secondUser.name = "Luis"

    println(firstUser.name)
    println(secondUser.name)
}
```

Cada llamada a `User()` crea un objeto independiente.

En cambio, con una declaración `object`:

```kotlin
object User {
    var name = ""
}

fun main() {
    User.name = "Ana"

    println(User.name)
}
```

No creamos instancias. Trabajamos directamente con el único objeto declarado.

| Clase | Declaración `object` |
|---|---|
| Define un tipo del que podemos crear objetos. | Define directamente un objeto. |
| Podemos crear múltiples instancias. | Existe una única instancia. |
| Necesitamos invocar un constructor. | No necesitamos crear el objeto. |
| Cada instancia tiene su propio estado. | Todos los accesos hacen referencia al mismo estado. |

---

## 3. Propiedades y funciones de un objeto

Una declaración `object` puede contener los mismos tipos de miembros que una clase convencional:

- Propiedades `val` y `var`.
- Funciones.
- Bloques `init`.
- Declaraciones de otras clases y objetos.

Por ejemplo:

```kotlin
object ScoreManager {
    var score = 0
        private set

    fun addPoints(points: Int) {
        score += points
    }

    fun reset() {
        score = 0
    }
}

fun main() {
    ScoreManager.addPoints(10)
    ScoreManager.addPoints(5)

    println("Puntuación: ${ScoreManager.score}")

    ScoreManager.reset()

    println("Puntuación después de reiniciar: ${ScoreManager.score}")
}
```

La propiedad `score` tiene un setter privado. Por tanto, podemos consultar su valor desde fuera del objeto, pero no modificarlo directamente.

La modificación se realiza mediante las funciones proporcionadas por el propio objeto.

Este mecanismo permite centralizar un estado compartido y controlar cómo se modifica.

---

## 4. Inicialización de las declaraciones `object`

Una declaración `object` se inicializa cuando se accede a ella por primera vez.

Podemos utilizar un bloque `init` para ejecutar instrucciones durante su inicialización.

```kotlin
object Database {
    init {
        println("Inicializando la base de datos...")
    }

    fun connect() {
        println("Conectando con la base de datos...")
    }
}

fun main() {
    println("Inicio de la aplicación")

    Database.connect()
    Database.connect()
}
```

La salida será:

```text
Inicio de la aplicación
Inicializando la base de datos...
Conectando con la base de datos...
Conectando con la base de datos...
```

Observamos que:

1. La primera vez que accedemos a `Database`, se inicializa el objeto.
2. Se ejecuta su bloque `init`.
3. Las siguientes veces que accedemos a él no vuelve a inicializarse.

La inicialización de una declaración `object` se realiza una sola vez. En la plataforma JVM, este proceso es seguro frente a accesos concurrentes.

Esto resulta especialmente útil cuando queremos que un objeto mantenga un estado compartido durante la ejecución de la aplicación.

---

## 5. Objetos anidados

Kotlin permite declarar un objeto dentro de una clase o de otro objeto.

A estos objetos los denominamos **objetos anidados** (*nested objects*).

Por ejemplo:

```kotlin
class Game {
    object Settings {
        const val MAX_PLAYERS = 4
        var soundEnabled = true

        fun showSettings() {
            println("Jugadores máximos: $MAX_PLAYERS")
            println("Sonido activado: $soundEnabled")
        }
    }
}

fun main() {
    println(Game.Settings.MAX_PLAYERS)

    Game.Settings.soundEnabled = false

    Game.Settings.showSettings()
}
```

En este ejemplo:

- `Game` es una clase.
- `Settings` es un objeto declarado dentro de `Game`.
- Podemos acceder a `Settings` utilizando el nombre de la clase contenedora.

La característica importante es que el objeto anidado está asociado a la clase contenedora, pero no a una instancia concreta de ella.

Por tanto, no necesitamos crear un objeto `Game` para acceder a `Settings`.

Esto es válido:

```kotlin
Game.Settings.showSettings()
```

Pero no necesitamos hacer esto:

```kotlin
val game = Game()
game.Settings.showSettings()
```

De hecho, no podemos acceder al objeto anidado a través de una instancia de `Game`.

### 5.1. Objetos anidados dentro de otros objetos

También podemos declarar un objeto dentro de otro objeto:

```kotlin
object Application {
    object Logger {
        fun log(message: String) {
            println("[LOG] $message")
        }
    }
}

fun main() {
    Application.Logger.log("Aplicación iniciada")
}
```

Podemos anidar declaraciones `object` para organizar funcionalidades relacionadas.

### 5.2. Diferencia entre objetos anidados y objetos asociados a instancias

Es importante no confundir un objeto anidado con un miembro de una instancia.

Por ejemplo:

```kotlin
class Player {
    var name = ""

    object Rules {
        const val MAX_HEALTH = 100
    }
}
```

El objeto `Rules` no pertenece a cada jugador individual. Existe una única declaración `Rules` asociada a la clase `Player`.

Por tanto, todos los jugadores comparten el mismo objeto:

```kotlin
fun main() {
    val firstPlayer = Player()
    val secondPlayer = Player()

    firstPlayer.name = "Ana"
    secondPlayer.name = "Luis"

    println(Player.Rules.MAX_HEALTH)
}
```

No debemos confundir este mecanismo con las clases internas (`inner`), que estudiaremos más adelante y que sí pueden mantener una referencia a una instancia de la clase exterior.

---

## 6. El patrón Singleton

El patrón Singleton es un patrón de diseño que garantiza que una clase tenga una única instancia y proporciona un punto de acceso a ella.

En Java, normalmente necesitamos implementar este comportamiento mediante una clase con constructor privado y una instancia estática.

Por ejemplo:

```java
public class Database {

    private static final Database INSTANCE = new Database();

    private Database() {
    }

    public static Database getInstance() {
        return INSTANCE;
    }

    public void connect() {
        System.out.println("Conectando con la base de datos...");
    }
}
```

Para utilizarlo:

```java
public class Main {

    public static void main(String[] args) {
        Database database = Database.getInstance();

        database.connect();
    }
}
```

En Kotlin podemos conseguir el mismo objetivo de una forma mucho más sencilla:

```kotlin
object Database {
    fun connect() {
        println("Conectando con la base de datos...")
    }
}

fun main() {
    Database.connect()
}
```

La propia declaración `object` proporciona una única instancia, por lo que no necesitamos implementar manualmente el patrón.

**Una declaración `object` es una forma directa de implementar el patrón Singleton en Kotlin.**

No obstante, debemos recordar que no todos los objetos declarados mediante `object` tienen necesariamente como finalidad implementar un patrón de diseño. También podemos utilizarlos simplemente para agrupar funcionalidades y mantener un estado compartido.

### 6.1. ¿Cuándo puede resultar útil?

Podemos utilizar declaraciones `object` para representar elementos que conceptualmente deben existir una sola vez:

- Configuración global de una aplicación.
- Gestores de puntuaciones.
- Registro de eventos (*logging*).
- Acceso compartido a determinados servicios.
- Constantes y funciones relacionadas.

Por ejemplo:

```kotlin
object GameSettings {
    const val MAX_PLAYERS = 4
    const val MAX_LEVEL = 20

    var soundEnabled = true
    var musicEnabled = true
}
```

Podemos acceder a sus propiedades desde cualquier lugar:

```kotlin
fun main() {
    println("Jugadores máximos: ${GameSettings.MAX_PLAYERS}")

    GameSettings.soundEnabled = false
}
```

Debemos tener cuidado con el uso indiscriminado de objetos globales con estado mutable. Un estado compartido por toda la aplicación puede dificultar el mantenimiento y las pruebas si no se controla adecuadamente.

---

## 7. Expresiones `object`: objetos anónimos

Hasta ahora hemos utilizado declaraciones `object` para crear objetos con nombre.

Kotlin también permite crear objetos anónimos mediante expresiones `object`.

Un objeto anónimo es un objeto que se crea sin declarar previamente una clase con nombre.

Su sintaxis básica es:

```kotlin
val objectReference = object {
    // Properties and functions
}
```

Por ejemplo:

```kotlin
fun main() {
    val user = object {
        val name = "Ana"
        val age = 25

        fun showInfo() {
            println("Nombre: $name")
            println("Edad: $age")
        }
    }

    println(user.name)
    println(user.age)

    user.showInfo()
}
```

En este caso:

1. Creamos un objeto anónimo mediante una expresión `object`.
2. El objeto contiene dos propiedades y una función.
3. Guardamos su referencia en la variable `user`.
4. Podemos acceder a sus miembros utilizando esa referencia.

No hemos declarado ninguna clase `User`, pero tenemos un objeto que contiene el estado y el comportamiento que necesitamos.

El compilador conoce el tipo anónimo del objeto y permite acceder a sus miembros a través de la referencia.

### 7.1. Crear varios objetos anónimos

Cada vez que evaluamos una expresión `object`, se crea un nuevo objeto.

Por ejemplo:

```kotlin
fun main() {
    val firstUser = object {
        val name = "Ana"
    }

    val secondUser = object {
        val name = "Luis"
    }

    println(firstUser.name)
    println(secondUser.name)

    println(firstUser === secondUser)
}
```

La salida será:

```text
Ana
Luis
false
```

Aunque las dos expresiones tienen una estructura aparentemente idéntica, cada una crea un objeto diferente.

Esto es importante para distinguir las expresiones `object` de las declaraciones `object`:

- Una declaración `object` define un objeto con nombre que se inicializa una sola vez.
- Una expresión `object` crea un nuevo objeto anónimo cada vez que se ejecuta.

### 7.2. Acceso a variables del contexto exterior

Las expresiones `object` pueden acceder a variables y parámetros que se encuentran en el ámbito en el que se crean.

Por ejemplo:

```kotlin
fun createUser(name: String): Any {
    return object {
        val userName = name

        fun showInfo() {
            println("Usuario: $userName")
        }
    }
}
```

El objeto anónimo puede utilizar el parámetro `name` de la función en la que se ha creado.

Esto permite construir objetos que utilizan información disponible en el contexto de creación.

Hay que tener en cuenta que el tipo de retorno declarado en este ejemplo es `Any`. Por tanto, quien invoque `createUser` no podrá acceder directamente a `userName` ni a `showInfo` a través del resultado sin realizar alguna otra operación.

---

## 8. Expresiones `object` con supertipos

Las expresiones `object` no se limitan a crear objetos independientes.

También permiten crear objetos anónimos que heredan de una clase o implementan una o varias interfaces.

La sintaxis general es:

```kotlin
val objectReference = object : SuperType {
    // Implementations and additional members
}
```

Si queremos extender una clase, debemos invocar su constructor:

```kotlin
val objectReference = object : SuperClass() {
    // Overrides and additional members
}
```

Podemos utilizar ambas posibilidades para crear objetos que se ajusten a un tipo ya existente, sin necesidad de declarar una clase con nombre.

### 8.1. Expresiones `object` que implementan interfaces

Una interfaz define un contrato que las clases u objetos que la implementan deben cumplir.

Aunque estudiaremos las interfaces en profundidad más adelante, podemos adelantar su sintaxis mediante un ejemplo sencillo.

Supongamos que tenemos esta interfaz:

```kotlin
interface ClickListener {
    fun onClick()
}
```

Podemos crear un objeto anónimo que la implemente:

```kotlin
fun main() {
    val listener = object : ClickListener {
        override fun onClick() {
            println("Se ha producido un clic")
        }
    }

    listener.onClick()
}
```

Analicemos la expresión:

```kotlin
object : ClickListener {
    override fun onClick() {
        println("Se ha producido un clic")
    }
}
```

- `object` indica que vamos a crear un objeto anónimo.
- `: ClickListener` indica que implementa la interfaz `ClickListener`.
- `override` indica que estamos proporcionando la implementación de una función declarada en la interfaz.

El objeto resultante puede utilizarse allí donde se espere un `ClickListener`.

Por ejemplo:

```kotlin
interface ClickListener {
    fun onClick()
}

fun registerListener(listener: ClickListener) {
    println("Listener registrado")
    listener.onClick()
}

fun main() {
    registerListener(object : ClickListener {
        override fun onClick() {
            println("Se ha producido un clic")
        }
    })
}
```

En este caso no necesitamos declarar una clase específica que implemente `ClickListener`. Creamos directamente el objeto que necesitamos y lo pasamos como argumento.

Este mecanismo resulta especialmente útil cuando necesitamos proporcionar una implementación puntual de una interfaz.

### 8.2. Expresiones `object` que heredan de clases

También podemos crear objetos anónimos que extiendan una clase.

Para ello, la clase que queremos extender debe permitir la herencia. En Kotlin, las clases son `final` por defecto, por lo que debemos utilizar `open` para permitir que otra clase herede de ellas.

Por ejemplo:

```kotlin
open class Animal {
    open fun makeSound() {
        println("Sonido de animal")
    }
}
```

Podemos crear un objeto anónimo que herede de `Animal` y sobrescriba su función:

```kotlin
fun main() {
    val animal = object : Animal() {
        override fun makeSound() {
            println("El animal hace un sonido")
        }
    }

    animal.makeSound()
}
```

La expresión:

```kotlin
object : Animal() {
    override fun makeSound() {
        println("El animal hace un sonido")
    }
}
```

crea un objeto anónimo cuya clase deriva de `Animal`.

No necesitamos declarar una clase con nombre para proporcionar esta implementación particular.

### 8.3. Extender una clase e implementar interfaces

Una expresión `object` también puede extender una clase e implementar una o varias interfaces simultáneamente.

Por ejemplo:

```kotlin
open class Animal {
    open fun makeSound() {
        println("Sonido de animal")
    }
}

interface Movable {
    fun move()
}

fun main() {
    val animal = object : Animal(), Movable {
        override fun makeSound() {
            println("El animal hace un sonido")
        }

        override fun move() {
            println("El animal se está moviendo")
        }
    }

    animal.makeSound()
    animal.move()
}
```

En este ejemplo:

- El objeto anónimo hereda de `Animal`.
- También implementa la interfaz `Movable`.
- Proporciona las implementaciones necesarias de las funciones correspondientes.

La sintaxis permite indicar primero la clase base y después las interfaces que se implementan.

Este ejemplo es un anticipo de los contenidos de herencia e interfaces que estudiaremos más adelante.

---

## 9. Comparación con Java

Java no dispone de una construcción equivalente a las declaraciones `object` de Kotlin.

Para implementar un objeto único, normalmente necesitamos definir una clase y controlar su creación mediante un constructor privado y un miembro estático.

En Kotlin, una declaración `object` permite expresar directamente esa intención.

En cuanto a los objetos anónimos, Java también permite crearlos, pero su sintaxis es diferente.

Por ejemplo, en Java podemos crear una clase anónima que implemente una interfaz:

```java
Runnable task = new Runnable() {
    @Override
    public void run() {
        System.out.println("Ejecutando tarea...");
    }
};
```

En Kotlin podemos hacer algo equivalente mediante una expresión `object`:

```kotlin
val task = object : Runnable {
    override fun run() {
        println("Ejecutando tarea...")
    }
}
```

En ambos casos estamos creando un objeto que implementa una interfaz sin necesidad de declarar una clase con nombre.

Hay que destacar que las expresiones `object` de Kotlin son más generales: también permiten crear objetos anónimos sin supertipos, extender clases e implementar varias interfaces.

---

## 10. Resumen

En Kotlin, la palabra reservada `object` permite crear objetos sin necesidad de declarar una clase convencional y construir después una instancia.

Debemos distinguir dos construcciones:

### Declaraciones `object`

- Definen objetos con nombre.
- Proporcionan una única instancia.
- No necesitan invocar un constructor.
- Pueden contener propiedades, funciones y bloques `init`.
- Pueden aparecer dentro de clases y de otros objetos.
- Permiten implementar directamente el patrón Singleton.

### Expresiones `object`

- Crean objetos anónimos.
- Cada evaluación crea un nuevo objeto.
- Pueden contener propiedades y funciones.
- Pueden acceder a variables del contexto en el que se crean.
- Pueden extender una clase.
- Pueden implementar una o varias interfaces.
- Permiten proporcionar implementaciones puntuales sin declarar clases con nombre.

La siguiente construcción que estudiaremos será `companion object`, que permite asociar un objeto a una clase y acceder a sus miembros utilizando el nombre de esa clase.