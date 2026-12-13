# Companion Object en Kotlin

## 1. Introducción

En Java podemos declarar miembros `static` dentro de una clase. Estos miembros pertenecen a la propia clase y no a cada una de sus instancias.

Por ejemplo:

```java
public class User {
    private String name;

    public User(String name) {
        this.name = name;
    }

    public static User createGuest() {
        return new User("Invitado");
    }
}
```

Podemos invocar el método `createGuest()` directamente mediante el nombre de la clase:

```java
User guest = User.createGuest();
```

En Kotlin no existe la palabra reservada `static` para declarar propiedades o funciones dentro de una clase.

En su lugar, podemos utilizar una construcción denominada **`companion object`**.

Un `companion object` es un objeto asociado a una clase que permite agrupar propiedades y funciones que queremos utilizar sin necesidad de crear una instancia de esa clase.

Por ejemplo:

```kotlin
class User private constructor(val name: String) {

    companion object {
        fun createGuest(): User {
            return User("Invitado")
        }
    }
}

fun main() {
    val guest = User.createGuest()

    println("Usuario: ${guest.name}")
}
```

Observamos que podemos invocar `createGuest()` utilizando directamente el nombre de la clase:

```kotlin
User.createGuest()
```

No necesitamos crear previamente un objeto `User`.

Aunque su uso recuerda a los miembros `static` de Java, debemos tener presente que un `companion object` es realmente un objeto, no un conjunto de miembros estáticos.

---

## 2. Declaración de un Companion Object

La sintaxis básica de un `companion object` es:

```kotlin
class ClassName {
    companion object {
        // Properties and functions
    }
}
```

Podemos declarar propiedades y funciones dentro de él:

```kotlin
class Game {
    companion object {
        const val MAX_PLAYERS = 4

        var currentPlayers = 0

        fun showInfo() {
            println("Jugadores máximos: $MAX_PLAYERS")
            println("Jugadores actuales: $currentPlayers")
        }
    }
}
```

Para acceder a sus miembros utilizamos el nombre de la clase:

```kotlin
fun main() {
    println(Game.MAX_PLAYERS)

    Game.currentPlayers = 2

    Game.showInfo()
}
```

No necesitamos crear una instancia de `Game`.

### 2.1. ¿Por qué se denomina Companion Object?

La palabra *companion* significa acompañante.

El objeto acompañante está asociado a la clase en la que se declara y proporciona un lugar donde agrupar funcionalidades relacionadas con ella, pero que no necesitan pertenecer a cada una de sus instancias.

Por ejemplo:

- Valores constantes relacionados con la clase.
- Métodos de creación de objetos.
- Funciones auxiliares relacionadas con la clase.
- Información compartida por todas sus instancias.

Una clase solamente puede declarar un `companion object`.

---

## 3. Propiedades y funciones del Companion Object

Los miembros declarados dentro de un `companion object` pertenecen al propio objeto acompañante.

No pertenecen individualmente a cada instancia de la clase contenedora.

Por ejemplo:

```kotlin
class Counter {
    var value = 0

    companion object {
        var totalCounters = 0
    }

    init {
        totalCounters++
    }

    fun increment() {
        value++
    }
}

fun main() {
    val firstCounter = Counter()
    val secondCounter = Counter()

    firstCounter.increment()
    firstCounter.increment()

    secondCounter.increment()

    println("Primer contador: ${firstCounter.value}")
    println("Segundo contador: ${secondCounter.value}")
    println("Contadores creados: ${Counter.totalCounters}")
}
```

La salida será:

```text
Primer contador: 2
Segundo contador: 1
Contadores creados: 2
```

Observamos dos tipos de propiedades:

- `value` pertenece a cada instancia de `Counter`. Cada contador tiene su propio valor.
- `totalCounters` pertenece al objeto acompañante. Todas las instancias comparten el mismo valor.

Por tanto, el `companion object` permite mantener información compartida por todas las instancias de una clase.

---

## 4. Acceso mediante el nombre de la clase

Una de las características más importantes del `companion object` es que podemos acceder a sus miembros utilizando directamente el nombre de la clase contenedora.

Por ejemplo:

```kotlin
class MathUtils {
    companion object {
        fun square(number: Int): Int {
            return number * number
        }
    }
}

fun main() {
    val result = MathUtils.square(5)

    println("Resultado: $result")
}
```

La llamada:

```kotlin
MathUtils.square(5)
```

es posible porque Kotlin permite acceder a los miembros del objeto acompañante mediante el nombre de la clase.

También podemos acceder al propio objeto acompañante:

```kotlin
val utils = MathUtils.Companion
```

Si no hemos asignado un nombre al `companion object`, Kotlin utiliza automáticamente el nombre `Companion`.

Por tanto, estas dos expresiones hacen referencia al mismo objeto:

```kotlin
MathUtils.square(5)

MathUtils.Companion.square(5)
```

La primera es la forma habitual y más sencilla de utilizar sus miembros.

La segunda permite acceder explícitamente al objeto acompañante.

---

## 5. Companion Object con nombre

Hasta ahora hemos declarado los objetos acompañantes sin proporcionarles un nombre.

Sin embargo, Kotlin permite asignarles uno:

```kotlin
class User {
    companion object Factory {
        fun createGuest(): User {
            return User()
        }
    }
}
```

En este caso, el nombre del objeto acompañante es `Factory`.

Podemos acceder a sus miembros mediante el nombre de la clase:

```kotlin
val guest = User.createGuest()
```

También podemos utilizar el nombre del propio objeto acompañante:

```kotlin
val guest = User.Factory.createGuest()
```

Ambas expresiones son equivalentes.

Si no especificamos un nombre, Kotlin utiliza `Companion` por defecto.

Por tanto:

```kotlin
class User {
    companion object {
        fun createGuest(): User {
            return User()
        }
    }
}
```

permite utilizar:

```kotlin
User.createGuest()
User.Companion.createGuest()
```

### 5.1. ¿Cuándo utilizar un nombre?

Podemos asignar un nombre cuando queremos identificar explícitamente la finalidad del objeto acompañante.

Por ejemplo:

```kotlin
class User {
    companion object Factory {
        fun createGuest(): User {
            return User()
        }

        fun createAdministrator(): User {
            return User()
        }
    }
}
```

El nombre `Factory` deja claro que el objeto acompañante agrupa métodos relacionados con la creación de instancias.

No obstante, en la mayoría de los casos el nombre predeterminado `Companion` es suficiente.

---

## 6. Acceso a miembros privados de la clase contenedora

Una característica especialmente interesante es que el `companion object` puede acceder a los miembros privados de la clase que lo contiene.

Esto permite implementar métodos de creación que utilicen constructores o propiedades privadas.

Por ejemplo:

```kotlin
class User private constructor(
    val name: String,
    val role: String
) {
    companion object {
        fun createGuest(): User {
            return User("Invitado", "Guest")
        }

        fun createAdministrator(): User {
            return User("Administrador", "Admin")
        }
    }
}
```

El constructor de `User` es privado, por lo que no podemos crear objetos directamente desde fuera de la clase:

```kotlin
val user = User("Ana", "Admin")
```

Esta instrucción produciría un error porque el constructor no es accesible.

Sin embargo, los métodos del `companion object` sí pueden invocarlo:

```kotlin
fun main() {
    val guest = User.createGuest()
    val administrator = User.createAdministrator()

    println("${guest.name}: ${guest.role}")
    println("${administrator.name}: ${administrator.role}")
}
```

De esta forma, podemos controlar cómo se crean los objetos y evitar que el código externo invoque directamente el constructor.

Este mecanismo resulta especialmente útil para implementar métodos factoría.

---

## 7. Métodos factoría mediante Companion Object

Un método factoría es una función que se encarga de crear y devolver objetos.

En Kotlin podemos implementarlos fácilmente dentro de un `companion object`.

Por ejemplo:

```kotlin
class Rectangle private constructor(
    val width: Double,
    val height: Double
) {
    val area: Double
        get() = width * height

    companion object {
        fun createSquare(side: Double): Rectangle {
            require(side > 0) {
                "El lado debe ser positivo"
            }

            return Rectangle(side, side)
        }

        fun createRectangle(
            width: Double,
            height: Double
        ): Rectangle {
            require(width > 0 && height > 0) {
                "Las dimensiones deben ser positivas"
            }

            return Rectangle(width, height)
        }
    }
}

fun main() {
    val square = Rectangle.createSquare(5.0)
    val rectangle = Rectangle.createRectangle(4.0, 6.0)

    println("Área del cuadrado: ${square.area}")
    println("Área del rectángulo: ${rectangle.area}")
}
```

En este ejemplo:

- El constructor es privado.
- No podemos crear rectángulos directamente desde fuera de la clase.
- `createSquare()` crea un cuadrado.
- `createRectangle()` crea un rectángulo.
- Ambos métodos devuelven objetos de tipo `Rectangle`.

Los métodos factoría permiten ofrecer diferentes formas de crear objetos y centralizar las comprobaciones necesarias.

---

## 8. Implementación de interfaces

Un `companion object` también puede implementar interfaces.

Aunque estudiaremos las interfaces en profundidad en su apartado correspondiente, podemos adelantar esta posibilidad.

Por ejemplo:

```kotlin
interface Factory<T> {
    fun create(): T
}
```

Podemos hacer que el objeto acompañante de una clase implemente esa interfaz:

```kotlin
class User private constructor(val name: String) {

    companion object : Factory<User> {
        override fun create(): User {
            return User("Invitado")
        }
    }
}

fun main() {
    val user = User.create()

    println("Usuario: ${user.name}")
}
```

En este ejemplo:

- `Factory<User>` define un contrato para crear objetos de tipo `User`.
- El `companion object` implementa ese contrato.
- Su función `create()` proporciona la implementación necesaria.

Lo interesante es que el propio objeto acompañante puede utilizarse allí donde se espere una implementación de `Factory<User>`.

Por ejemplo:

```kotlin
interface Factory<T> {
    fun create(): T
}

class User private constructor(val name: String) {
    companion object : Factory<User> {
        override fun create(): User {
            return User("Invitado")
        }
    }
}

fun createUser(factory: Factory<User>): User {
    return factory.create()
}

fun main() {
    val user = createUser(User)

    println("Usuario: ${user.name}")
}
```

En este caso, `User` representa el objeto acompañante cuando se utiliza como argumento.

Este ejemplo es un anticipo del uso de interfaces y de los objetos como valores.

---

## 9. Inicialización del Companion Object

El `companion object` es un objeto y, por tanto, tiene su propio proceso de inicialización.

Podemos utilizar un bloque `init` para ejecutar instrucciones cuando se inicializa:

```kotlin
class Application {
    companion object {
        init {
            println("Inicializando el objeto acompañante")
        }

        fun start() {
            println("Iniciando la aplicación")
        }
    }
}

fun main() {
    println("Inicio del programa")

    Application.start()
    Application.start()
}
```

La salida será:

```text
Inicio del programa
Inicializando el objeto acompañante
Iniciando la aplicación
Iniciando la aplicación
```

El bloque `init` se ejecuta una sola vez cuando se inicializa el objeto acompañante.

En la plataforma JVM, la inicialización del objeto acompañante está vinculada a la inicialización de la clase contenedora.

No debemos confundir este proceso con la inicialización de las instancias de la clase:

```kotlin
class User {
    init {
        println("Creando una instancia de User")
    }

    companion object {
        init {
            println("Inicializando Companion")
        }
    }
}
```

El bloque `init` de la clase se ejecuta cada vez que creamos una instancia.

El bloque `init` del `companion object` se ejecuta una sola vez.

---

## 10. Comparación con `static` en Java

En Java podemos declarar propiedades y métodos estáticos utilizando la palabra reservada `static`.

Por ejemplo:

```java
public class MathUtils {

    public static final double PI = 3.141592653589793;

    public static int square(int number) {
        return number * number;
    }
}
```

Podemos acceder a ellos directamente mediante el nombre de la clase:

```java
int result = MathUtils.square(5);
```

En Kotlin no existe la palabra reservada `static` para declarar miembros dentro de una clase.

En su lugar, podemos utilizar un `companion object`:

```kotlin
class MathUtils {
    companion object {
        const val PI = 3.141592653589793

        fun square(number: Int): Int {
            return number * number
        }
    }
}
```

Y acceder a sus miembros de la misma manera:

```kotlin
val result = MathUtils.square(5)
```

Aunque sintácticamente el acceso es parecido, existe una diferencia conceptual importante:

- En Java, los miembros `static` pertenecen a la clase.
- En Kotlin, los miembros del `companion object` pertenecen a un objeto asociado a la clase.

Por tanto, `companion object` no es exactamente lo mismo que `static`.

### 10.1. Diferencias principales

| Java | Kotlin |
|---|---|
| `static` declara miembros asociados a la clase. | `companion object` declara un objeto asociado a la clase. |
| Los métodos estáticos se invocan mediante el nombre de la clase. | Los miembros del companion se pueden invocar mediante el nombre de la clase. |
| Los miembros estáticos no necesitan una instancia. | Los miembros del companion tampoco necesitan una instancia de la clase contenedora. |
| No existe un objeto independiente que agrupe los miembros estáticos. | El companion es un objeto real que puede tener propiedades y funciones propias. |

### 10.2. Interoperabilidad con Java

Cuando Kotlin se compila para la JVM, los miembros del `companion object` no se convierten automáticamente en miembros estáticos de la clase contenedora.

Desde Java, normalmente accedemos a ellos a través del objeto acompañante:

```java
int result = MathUtils.Companion.square(5);
```

Si el `companion object` tiene un nombre propio, utilizaremos ese nombre en lugar de `Companion`.

Kotlin proporciona la anotación `@JvmStatic` para generar también un método estático en la clase contenedora y facilitar su utilización desde Java.

Por ejemplo:

```kotlin
class MathUtils {
    companion object {
        @JvmStatic
        fun square(number: Int): Int {
            return number * number
        }
    }
}
```

Ahora podemos invocar el método desde Java directamente:

```java
int result = MathUtils.square(5);
```

`@JvmStatic` es una característica de interoperabilidad con Java. No cambia el hecho de que, en Kotlin, la función sigue perteneciendo al objeto acompañante.

---

## 11. Diferencias entre `object` y `companion object`

Aunque ambos utilizan la palabra reservada `object`, tienen finalidades diferentes.

Una declaración `object` define un objeto con nombre independiente.

Un `companion object` define un objeto asociado a una clase.

Por ejemplo:

```kotlin
object AppConfig {
    const val VERSION = "1.0"
}

class User {
    companion object {
        const val MAX_NAME_LENGTH = 30
    }
}
```

Podemos acceder a ambos directamente:

```kotlin
fun main() {
    println(AppConfig.VERSION)
    println(User.MAX_NAME_LENGTH)
}
```

Sin embargo, su relación con las clases es diferente.

| Declaración `object` | `companion object` |
|---|---|
| Define un objeto con nombre. | Define un objeto asociado a una clase. |
| Puede declararse de forma independiente. | Se declara dentro de una clase. |
| Puede utilizarse directamente por su nombre. | Sus miembros pueden utilizarse mediante el nombre de la clase contenedora. |
| Puede contener propiedades y funciones. | Puede contener propiedades y funciones. |
| Puede utilizarse para implementar Singleton. | También representa una única instancia asociada a la clase. |

Un `companion object` es, por tanto, una modalidad especial de declaración `object`.

No debemos confundirlo con una declaración `object` independiente ni pensar que es simplemente otra forma de escribir `static`.

---

## 12. Resumen

- `companion object` permite declarar un objeto asociado a una clase.
- Podemos incluir propiedades y funciones dentro del objeto acompañante.
- Sus miembros pueden utilizarse directamente mediante el nombre de la clase.
- Si no asignamos un nombre al objeto acompañante, Kotlin utiliza `Companion`.
- También podemos asignarle un nombre propio.
- El objeto acompañante puede acceder a los miembros privados de la clase contenedora.
- Podemos utilizarlo para implementar métodos factoría y controlar la creación de instancias.
- También puede implementar interfaces.
- Su inicialización se realiza una sola vez.
- En Kotlin, `companion object` no equivale exactamente a los miembros `static` de Java, aunque permite conseguir una sintaxis de acceso similar.
- La anotación `@JvmStatic` facilita el acceso desde Java generando métodos estáticos en la clase contenedora.

**Idea fundamental:** mientras que una declaración `object` define un objeto independiente, un `companion object` define un objeto asociado a una clase. Sus miembros pueden utilizarse mediante el nombre de esa clase, sin necesidad de crear una instancia.