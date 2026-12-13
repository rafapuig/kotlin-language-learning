# Enumeraciones (`enum class`) en Kotlin

## 1. Introducción a las enumeraciones

En programación es habitual trabajar con propiedades que solamente pueden adoptar un conjunto limitado y conocido de valores.

Por ejemplo:

- Los días de la semana.
- Los meses del año.
- Los estados de un pedido.
- Los niveles de dificultad de un juego.
- Los tipos de usuario.
- Las direcciones de movimiento.

Podríamos representar estos valores mediante cadenas de texto:

```kotlin
val day = "MONDAY"
```

Sin embargo, esta solución presenta algunos inconvenientes:

- Podemos escribir accidentalmente un valor incorrecto, como `"MONDEY"`.
- No existe una comprobación en tiempo de compilación que garantice que el valor pertenece al conjunto esperado.
- Podemos utilizar valores diferentes para representar el mismo concepto.
- Resulta más difícil controlar los posibles valores que puede adoptar una variable.

Otra posibilidad sería utilizar números enteros:

```kotlin
val day = 1
```

Pero tendríamos que recordar qué representa cada número.

Kotlin proporciona las **enumeraciones**, que permiten definir un conjunto cerrado de constantes con nombre.

Para declararlas utilizamos `enum class`.

## 2. Declaración de una enumeración

La sintaxis básica es:

```kotlin
enum class Day {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY
}
```

Hemos definido una enumeración denominada `Day` que contiene siete constantes.

Cada constante representa uno de los posibles valores de la enumeración.

Podemos declarar variables de este tipo:

```kotlin
fun main() {
    val day: Day = Day.MONDAY

    println(day)
}
```

Salida:

```text
MONDAY
```

Observamos que para acceder a una constante utilizamos el nombre de la enumeración, seguido de un punto y el nombre de la constante.

```kotlin
Day.MONDAY
Day.TUESDAY
Day.WEDNESDAY
```

Una variable de tipo `Day` solamente puede contener una de las constantes definidas en esa enumeración.

Por ejemplo:

```kotlin
fun main() {
    val day = Day.FRIDAY

    println(day)
}
```

El compilador infiere automáticamente que `day` es de tipo `Day`.

### 2.1. Las enumeraciones son tipos

Una enumeración define un tipo propio, por lo que podemos utilizarla como tipo de una propiedad, parámetro o valor de retorno de una función.

```kotlin
enum class TrafficLight {
    RED,
    YELLOW,
    GREEN
}

class TrafficSignal(
    var color: TrafficLight
) {
    fun changeColor(newColor: TrafficLight) {
        color = newColor
    }
}

fun main() {
    val signal = TrafficSignal(TrafficLight.RED)

    signal.changeColor(TrafficLight.GREEN)

    println(signal.color)
}
```

Salida:

```text
GREEN
```

En este ejemplo, la propiedad `color` solamente puede contener uno de los valores definidos en `TrafficLight`.

No podemos asignarle una cadena de texto o un número entero:

```kotlin
// Error de compilación
// signal.color = "GREEN"

// Error de compilación
// signal.color = 1
```

Esta es una de las principales ventajas de las enumeraciones: proporcionan seguridad de tipos.

## 3. Las constantes de una enumeración son objetos

Una enumeración no es simplemente una lista de nombres o números.

Cada constante representa una instancia única de la clase enumerada.

Por ejemplo:

```kotlin
enum class Direction {
    NORTH,
    SOUTH,
    EAST,
    WEST
}
```

Podemos comparar sus constantes:

```kotlin
fun main() {
    val firstDirection = Direction.NORTH
    val secondDirection = Direction.NORTH

    println(firstDirection == secondDirection)
    println(firstDirection === secondDirection)
}
```

Salida:

```text
true
true
```

Las dos variables hacen referencia a la misma instancia de `Direction.NORTH`.

Las constantes de una enumeración son únicas y se crean como parte de la propia enumeración.

No podemos crear nuevas instancias mediante un constructor como hacemos con una clase convencional:

```kotlin
// No es posible crear una instancia de esta manera.
// val direction = Direction()
```

Tampoco podemos declarar nuevas constantes de una enumeración durante la ejecución del programa.

El conjunto de constantes está definido en la declaración de la enumeración.

## 4. Propiedades y constructores en las enumeraciones

Las enumeraciones también pueden tener propiedades y constructores.

Esto permite asociar información adicional a cada constante.

Por ejemplo, podemos representar los días de la semana e indicar si son laborables:

```kotlin
enum class Day(
    val workingDay: Boolean
) {
    MONDAY(true),
    TUESDAY(true),
    WEDNESDAY(true),
    THURSDAY(true),
    FRIDAY(true),
    SATURDAY(false),
    SUNDAY(false)
}
```

Cada constante proporciona el valor que necesita el constructor.

Podemos acceder a la propiedad de cada constante como hacemos con cualquier otro objeto:

```kotlin
fun main() {
    val day = Day.SATURDAY

    println(day)
    println(day.workingDay)
}
```

Salida:

```text
SATURDAY
false
```

El constructor de una enumeración se utiliza para inicializar sus constantes.

No podemos utilizarlo para crear nuevas instancias durante la ejecución.

### 4.1. Varias propiedades

Podemos asociar varios valores a cada constante.

Por ejemplo, una enumeración que represente los meses del año puede almacenar el número de días de cada mes:

```kotlin
enum class Month(
    val number: Int,
    val days: Int
) {
    JANUARY(1, 31),
    FEBRUARY(2, 28),
    MARCH(3, 31),
    APRIL(4, 30),
    MAY(5, 31),
    JUNE(6, 30),
    JULY(7, 31),
    AUGUST(8, 31),
    SEPTEMBER(9, 30),
    OCTOBER(10, 31),
    NOVEMBER(11, 30),
    DECEMBER(12, 31)
}
```

Podemos consultar cualquiera de sus propiedades:

```kotlin
fun main() {
    val month = Month.FEBRUARY

    println("Mes: ${month.name}")
    println("Número: ${month.number}")
    println("Días: ${month.days}")
}
```

Salida:

```text
Mes: FEBRUARY
Número: 2
Días: 28
```

En este ejemplo hemos simplificado el calendario y febrero siempre tiene 28 días. En una aplicación real tendríamos que contemplar los años bisiestos.

## 5. Funciones miembro en las enumeraciones

Como las enumeraciones son clases, también pueden contener funciones miembro.

Podemos incorporar comportamientos relacionados con las constantes que representan.

Por ejemplo:

```kotlin
enum class Day(
    val workingDay: Boolean
) {
    MONDAY(true),
    TUESDAY(true),
    WEDNESDAY(true),
    THURSDAY(true),
    FRIDAY(true),
    SATURDAY(false),
    SUNDAY(false);

    fun isWeekend(): Boolean {
        return !workingDay
    }
}
```

Observa que hemos añadido un punto y coma después de la última constante.

En Kotlin, cuando una enumeración contiene miembros adicionales después de sus constantes, debemos separar ambas partes mediante un punto y coma.

Podemos utilizar la función de la siguiente manera:

```kotlin
fun main() {
    val day = Day.SUNDAY

    println(day.isWeekend())
}
```

Salida:

```text
true
```

La función `isWeekend()` está disponible para todas las constantes de `Day`.

También podemos utilizar las propiedades de la propia constante para implementar comportamientos más complejos.

## 6. Propiedades y funciones específicas de cada constante

Una característica interesante de las enumeraciones de Kotlin es que cada constante puede proporcionar una implementación diferente de una función.

Para ello, declaramos la función como abstracta en la enumeración y la implementamos en cada constante.

Por ejemplo, podemos definir una enumeración que represente operaciones matemáticas:

```kotlin
enum class Operation {
    ADD {
        override fun calculate(first: Double, second: Double): Double {
            return first + second
        }
    },

    SUBTRACT {
        override fun calculate(first: Double, second: Double): Double {
            return first - second
        }
    },

    MULTIPLY {
        override fun calculate(first: Double, second: Double): Double {
            return first * second
        }
    },

    DIVIDE {
        override fun calculate(first: Double, second: Double): Double {
            return first / second
        }
    };

    abstract fun calculate(
        first: Double,
        second: Double
    ): Double
}
```

Cada constante proporciona su propia implementación de `calculate()`.

Podemos utilizarla de esta manera:

```kotlin
fun main() {
    val first = 20.0
    val second = 5.0

    val operation = Operation.MULTIPLY

    val result = operation.calculate(first, second)

    println("Resultado: $result")
}
```

Salida:

```text
Resultado: 100.0
```

En este caso, la operación ejecutada depende de la constante seleccionada.

Es importante recordar que cada constante sigue siendo una instancia de la enumeración, pero puede proporcionar una implementación específica de los miembros abstractos.

En este ejemplo no hemos comprobado la división entre cero; sería necesario incorporar esa validación si queremos utilizar la enumeración en una calculadora real.

## 7. Propiedades y funciones comunes de las enumeraciones

Kotlin proporciona algunas propiedades y funciones que podemos utilizar con cualquier enumeración.

Las más importantes son:

- `name`
- `ordinal`
- `entries`
- `valueOf()`

Vamos a estudiarlas.

### 7.1. Propiedad `name`

La propiedad `name` devuelve el nombre de la constante tal como aparece en la declaración de la enumeración.

```kotlin
enum class Direction {
    NORTH,
    SOUTH,
    EAST,
    WEST
}

fun main() {
    val direction = Direction.NORTH

    println(direction.name)
}
```

Salida:

```text
NORTH
```

La propiedad `name` devuelve una cadena de texto.

No debemos confundirla con el propio objeto de la enumeración.

```kotlin
val direction = Direction.NORTH

println(direction)
println(direction.name)
```

Ambas instrucciones muestran `NORTH`, pero una imprime el objeto y la otra su nombre textual.

### 7.2. Propiedad `ordinal`

La propiedad `ordinal` devuelve la posición de la constante dentro de la declaración de la enumeración.

La primera constante ocupa la posición `0`, la segunda la posición `1`, y así sucesivamente.

```kotlin
enum class Direction {
    NORTH,
    SOUTH,
    EAST,
    WEST
}

fun main() {
    println(Direction.NORTH.ordinal)
    println(Direction.SOUTH.ordinal)
    println(Direction.EAST.ordinal)
    println(Direction.WEST.ordinal)
}
```

Salida:

```text
0
1
2
3
```

Debemos tener cuidado con esta propiedad.

El ordinal representa la posición de la constante en la declaración, no un identificador permanente.

Si cambiamos el orden de las constantes, sus ordinales también cambiarán.

Por tanto, no es recomendable utilizar `ordinal` para almacenar identificadores persistentes en bases de datos, archivos o comunicaciones entre sistemas.

Si necesitamos un identificador estable, es preferible definir una propiedad propia.

Por ejemplo:

```kotlin
enum class Status(
    val code: Int
) {
    PENDING(10),
    APPROVED(20),
    REJECTED(30)
}
```

Ahora podemos utilizar `code` como identificador explícito, sin depender de la posición de las constantes.

### 7.3. Propiedad `entries`

La propiedad `entries` permite obtener todas las constantes de una enumeración.

Devuelve una colección de tipo `EnumEntries`, que contiene las constantes en el orden en que han sido declaradas.

```kotlin
enum class Direction {
    NORTH,
    SOUTH,
    EAST,
    WEST
}

fun main() {
    for (direction in Direction.entries) {
        println(direction)
    }
}
```

Salida:

```text
NORTH
SOUTH
EAST
WEST
```

Esta propiedad resulta especialmente útil cuando queremos recorrer todas las constantes.

También podemos consultar su tamaño:

```kotlin
println(Direction.entries.size)
```

Salida:

```text
4
```

Podemos acceder a una constante mediante su posición:

```kotlin
val direction = Direction.entries[2]

println(direction)
```

Salida:

```text
EAST
```

Debemos recordar que los índices comienzan en cero y que acceder a una posición inexistente provoca una excepción.

La propiedad `entries` está disponible desde Kotlin 1.9.

En versiones anteriores era habitual utilizar `values()`, que estudiaremos a continuación.

### 7.4. Función `values()`

Las enumeraciones disponen también de la función `values()`, que devuelve un array con todas sus constantes.

```kotlin
enum class Direction {
    NORTH,
    SOUTH,
    EAST,
    WEST
}

fun main() {
    val directions = Direction.values()

    for (direction in directions) {
        println(direction)
    }
}
```

Salida:

```text
NORTH
SOUTH
EAST
WEST
```

Aunque sigue estando disponible, en Kotlin moderno es preferible utilizar `entries` cuando necesitamos recorrer o consultar las constantes.

La diferencia principal es:

| `entries` | `values()` |
|---|---|
| Devuelve `EnumEntries`. | Devuelve un array. |
| Introducida en Kotlin 1.9. | Disponible desde versiones anteriores. |
| Colección especializada de constantes. | Array de constantes. |

### 7.5. Función `valueOf()`

La función `valueOf()` permite obtener una constante de una enumeración a partir de su nombre textual.

Por ejemplo:

```kotlin
enum class Direction {
    NORTH,
    SOUTH,
    EAST,
    WEST
}

fun main() {
    val direction = Direction.valueOf("EAST")

    println(direction)
}
```

Salida:

```text
EAST
```

El texto debe coincidir exactamente con el nombre de una constante, incluyendo mayúsculas y minúsculas.

Por ejemplo:

```kotlin
Direction.valueOf("EAST")
```

es válido, mientras que:

```kotlin
Direction.valueOf("East")
```

provoca una excepción `IllegalArgumentException`.

Si el texto procede de una entrada del usuario, conviene validar su contenido antes de utilizar `valueOf()`.

Podemos hacerlo mediante una comprobación:

```kotlin
fun main() {
    val input = "EAST"

    val direction = Direction.entries.firstOrNull {
        it.name == input
    }

    if (direction != null) {
        println("Dirección: $direction")
    } else {
        println("Dirección no válida")
    }
}
```

En este ejemplo utilizamos `firstOrNull()` para buscar una constante cuyo nombre coincida con el texto recibido.

El resultado será la constante encontrada o `null` si no existe.

## 8. Enumeraciones y expresiones `when`

Una de las combinaciones más útiles de Kotlin es utilizar enumeraciones junto con `when`.

Como el compilador conoce todas las constantes posibles de una enumeración, puede comprobar si hemos contemplado todos los casos.

Por ejemplo:

```kotlin
enum class TrafficLight {
    RED,
    YELLOW,
    GREEN
}

fun main() {
    val light = TrafficLight.RED

    val message = when (light) {
        TrafficLight.RED -> "Detenerse"
        TrafficLight.YELLOW -> "Precaución"
        TrafficLight.GREEN -> "Continuar"
    }

    println(message)
}
```

Salida:

```text
Detenerse
```

Observa que no hemos necesitado añadir una rama `else`.

Esto es posible porque `when` conoce todos los valores posibles de `TrafficLight` y hemos contemplado cada uno de ellos.

Si añadimos una nueva constante a la enumeración:

```kotlin
enum class TrafficLight {
    RED,
    YELLOW,
    GREEN,
    BLUE
}
```

El compilador nos avisará de que la expresión `when` ya no contempla todos los casos.

Tendremos que añadir una rama para `BLUE` o utilizar una rama `else`.

Esta comprobación resulta especialmente útil cuando trabajamos con estados y situaciones que tienen un conjunto cerrado de posibilidades.

### 8.1. Utilizar `else`

También podemos utilizar `else` para agrupar los casos restantes.

```kotlin
val message = when (light) {
    TrafficLight.RED -> "Detenerse"
    TrafficLight.GREEN -> "Continuar"
    else -> "Precaución"
}
```

En este ejemplo, tanto `YELLOW` como cualquier otra constante no contemplada explícitamente llegarían a `else`.

Sin embargo, cuando queremos controlar de manera explícita todos los valores de una enumeración, suele ser preferible enumerarlos individualmente.

Así, si incorporamos nuevas constantes, el compilador puede ayudarnos a detectar los lugares del programa que necesitan actualizarse.

## 9. Enumeraciones e interfaces

Una enumeración no puede heredar de otra clase, pero sí puede implementar interfaces.

Esto permite que las constantes de una enumeración formen parte de una abstracción común.

Por ejemplo:

```kotlin
interface Describable {
    fun getDescription(): String
}

enum class Priority : Describable {
    LOW {
        override fun getDescription(): String {
            return "Prioridad baja"
        }
    },

    MEDIUM {
        override fun getDescription(): String {
            return "Prioridad media"
        }
    },

    HIGH {
        override fun getDescription(): String {
            return "Prioridad alta"
        }
    }
}
```

Cada constante proporciona su propia implementación de la función definida en la interfaz.

Podemos utilizar la enumeración a través del tipo de la interfaz:

```kotlin
fun printDescription(item: Describable) {
    println(item.getDescription())
}

fun main() {
    printDescription(Priority.HIGH)
}
```

Salida:

```text
Prioridad alta
```

De esta manera, una enumeración puede participar en un diseño basado en interfaces y polimorfismo.

## 10. Enumeraciones en Java y Kotlin

Java también dispone de enumeraciones mediante la palabra reservada `enum`.

La sintaxis es bastante parecida a la de Kotlin.

### 10.1. Declaración en Java

```java
public enum Day {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY
}
```

En Kotlin:

```kotlin
enum class Day {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY
}
```

Ambos lenguajes permiten asociar propiedades y comportamientos a las constantes.

### 10.2. Propiedades y constructores

En Java:

```java
public enum Priority {
    LOW(1),
    MEDIUM(2),
    HIGH(3);

    private final int level;

    Priority(int level) {
        this.level = level;
    }

    public int getLevel() {
        return level;
    }
}
```

En Kotlin:

```kotlin
enum class Priority(
    val level: Int
) {
    LOW(1),
    MEDIUM(2),
    HIGH(3)
}
```

En Kotlin, las propiedades y los accesores se generan automáticamente a partir de la declaración del constructor.

Por tanto, no necesitamos declarar manualmente el campo, el constructor y el método de acceso.

### 10.3. Recorrer las constantes

En Java:

```java
for (Day day : Day.values()) {
    System.out.println(day);
}
```

En Kotlin:

```kotlin
for (day in Day.entries) {
    println(day)
}
```

También podemos utilizar `values()` en Kotlin, aunque `entries` es la alternativa recomendada en versiones modernas.

### 10.4. Obtener una constante por su nombre

En Java:

```java
Day day = Day.valueOf("MONDAY");
```

En Kotlin:

```kotlin
val day = Day.valueOf("MONDAY")
```

El comportamiento es equivalente: el nombre debe coincidir exactamente con una constante de la enumeración.

---

## 11. Resumen

Las enumeraciones permiten definir tipos cuyos valores posibles están limitados a un conjunto cerrado de constantes.

En Kotlin se declaran mediante `enum class`.

Sus características principales son:

- Cada enumeración define un tipo propio.
- Sus constantes son instancias únicas de la enumeración.
- No podemos crear nuevas constantes durante la ejecución.
- Pueden tener propiedades y constructores.
- Pueden incluir funciones miembro.
- Cada constante puede proporcionar implementaciones específicas de funciones abstractas.
- Pueden implementar interfaces.
- Se pueden utilizar directamente en expresiones `when`, que pueden comprobar que se han contemplado todos los casos.

Las principales propiedades y funciones que debemos conocer son:

| Miembro | Descripción |
|---|---|
| `name` | Devuelve el nombre de la constante. |
| `ordinal` | Devuelve su posición dentro de la enumeración. |
| `entries` | Proporciona todas las constantes como una colección especializada. |
| `values()` | Devuelve un array con todas las constantes. |
| `valueOf(name)` | Obtiene una constante a partir de su nombre. |

Debemos prestar especial atención a `ordinal`: su valor depende del orden de declaración y no debe utilizarse como identificador persistente.

Las enumeraciones son especialmente útiles para representar estados, categorías, opciones y cualquier otro conjunto de valores conocidos y limitados.