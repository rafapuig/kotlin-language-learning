# 7. Constantes en Kotlin

En programación, una constante es un valor que permanece invariable durante la ejecución de un programa.

Kotlin permite declarar constantes mediante la palabra reservada `const`, que se utiliza junto con `val`.

Es importante distinguir entre una variable de solo lectura (`val`) y una constante (`const val`), ya que no son exactamente lo mismo.

## 7.1. Declaración de constantes con `const val`

La sintaxis para declarar una constante es:

```kotlin
const val CONSTANT_NAME: Type = value
```

Por ejemplo:

```kotlin
const val PI: Double = 3.141592653589793
const val MAX_USERS: Int = 100
const val APP_NAME: String = "Mi aplicación"

fun main() {
    println("Aplicación: $APP_NAME")
    println("Valor de PI: $PI")
    println("Máximo de usuarios: $MAX_USERS")
}
```

La palabra `const` indica que el valor es una constante conocida en tiempo de compilación (*compile-time constant*).

Esto significa que su valor debe poder determinarse durante la compilación, sin necesidad de ejecutar el programa.

## 7.2. Diferencias entre `val` y `const val`

Aunque ambas declaraciones impiden modificar posteriormente el valor, existen diferencias importantes.

| Característica | `val` | `const val` |
|---|---|---|
| Permite reasignación | No | No |
| Se conoce en tiempo de compilación | No necesariamente | Sí |
| Puede inicializarse mediante una llamada a una función | Sí | No |
| Puede declararse dentro de una función | Sí | No |
| Puede utilizarse con cualquier tipo | Sí | No |

Por ejemplo, podemos declarar una variable de solo lectura utilizando `val` cuyo valor se obtiene mediante una operación:

```kotlin
fun main() {
    val currentYear = 2026
    val nextYear = currentYear + 1

    println("Próximo año: $nextYear")
}
```

Sin embargo, no podemos utilizar una expresión que necesite ejecutarse durante el programa para inicializar una constante:

```kotlin
fun calculateValue(): Int {
    return 100
}

// Error: una constante debe inicializarse en tiempo de compilación
const val VALUE: Int = calculateValue()
```

En cambio, sí podemos utilizar una expresión constante:

```kotlin
const val BASE_VALUE: Int = 100
const val DOUBLE_VALUE: Int = BASE_VALUE * 2
```

## 7.3. ¿Dónde podemos declarar constantes?

Las constantes `const val` deben declararse en el nivel superior de un archivo Kotlin o dentro de una declaración `object` o `companion object`.

No pueden declararse dentro de una función.

Por ejemplo, una declaración válida en el nivel superior sería:

```kotlin
const val TAX_RATE: Double = 0.21

fun main() {
    val price: Double = 100.0
    val totalPrice: Double = price * (1 + TAX_RATE)

    println("Precio final: $totalPrice")
}
```

También podemos agrupar constantes relacionadas dentro de un `object`:

```kotlin
object GameConfig {
    const val SCREEN_WIDTH: Int = 1920
    const val SCREEN_HEIGHT: Int = 1080
    const val MAX_LIVES: Int = 3
}

fun main() {
    println("Ancho: ${GameConfig.SCREEN_WIDTH}")
    println("Alto: ${GameConfig.SCREEN_HEIGHT}")
    println("Vidas máximas: ${GameConfig.MAX_LIVES}")
}
```

Este último ejemplo introduce `object`, un mecanismo de Kotlin que permite agrupar miembros relacionados. Lo estudiaremos con más detalle cuando abordemos la programación orientada a objetos.

## 7.4. ¿Qué tipos pueden utilizarse con `const val`?

Las constantes deben utilizar tipos que permitan representar valores conocidos durante la compilación.

En Kotlin podemos utilizar:

- `Byte`
- `Short`
- `Int`
- `Long`
- `Float`
- `Double`
- `Boolean`
- `Char`
- `String`

Por ejemplo:

```kotlin
const val MAX_SCORE: Int = 1000
const val DEFAULT_VOLUME: Double = 0.75
const val DEBUG_MODE: Boolean = false
const val INITIAL_LETTER: Char = 'A'
const val WELCOME_MESSAGE: String = "Bienvenido"
```

No podemos utilizar `const val` con tipos como `List`, `Array` o clases definidas por nosotros.

## 7.5. Convenciones para nombrar constantes

Por convención, los nombres de las constantes se escriben utilizando letras mayúsculas y separando las palabras mediante guiones bajos (*UPPER_SNAKE_CASE*).

Por ejemplo:

```kotlin
const val MAX_CONNECTIONS: Int = 10
const val DEFAULT_LANGUAGE: String = "es"
const val WINDOW_WIDTH: Int = 1280
const val WINDOW_HEIGHT: Int = 720
```

Esta convención permite distinguir visualmente las constantes de las variables habituales.

## 7.6. ¿Cuándo debemos utilizar constantes?

Es conveniente utilizar constantes para representar valores que:

- No deben cambiar durante la ejecución del programa.
- Se utilizan en diferentes partes del código.
- Representan configuraciones o límites de la aplicación.
- Tienen un significado importante dentro del programa.

Por ejemplo:

```kotlin
const val MAX_ATTEMPTS: Int = 3
const val MIN_PASSWORD_LENGTH: Int = 8

fun main() {
    var attempts: Int = 0

    attempts++

    println("Intento $attempts de $MAX_ATTEMPTS")
}
```

De esta forma, si necesitamos modificar el número máximo de intentos, solamente tendremos que cambiar el valor de la constante.

## 7.7. Resumen

| Declaración | Significado |
|---|---|
| `val` | Declara una variable de solo lectura. |
| `var` | Declara una variable que permite modificar su valor. |
| `const val` | Declara una constante cuyo valor se conoce en tiempo de compilación. |

Ejemplo:

```kotlin
const val MAX_PLAYERS: Int = 4
const val GAME_NAME: String = "Aventura Kotlin"

fun main() {
    val playerName: String = "Laura"
    var score: Int = 0

    score += 100

    println("Juego: $GAME_NAME")
    println("Jugador: $playerName")
    println("Puntuación: $score")
    println("Máximo de jugadores: $MAX_PLAYERS")
}
```

**Recuerda:**

- `var` permite modificar el valor de una variable.
- `val` impide reasignar una variable después de su inicialización.
- `const val` declara una constante conocida en tiempo de compilación.
- Las constantes no pueden declararse dentro de funciones.
- Por convención, los nombres de las constantes se escriben en mayúsculas y con guiones bajos.