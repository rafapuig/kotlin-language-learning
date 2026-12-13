# 11. Control de flujo: estructuras de decisión

## 11.1. Introducción

Hasta ahora, los programas que hemos desarrollado ejecutan sus instrucciones de forma secuencial: una instrucción detrás de otra, siguiendo el orden en el que aparecen en el código.

Sin embargo, en muchas ocasiones necesitamos que un programa tome decisiones y ejecute unas instrucciones u otras dependiendo de determinadas condiciones.

Por ejemplo:

- Comprobar si una persona es mayor de edad.
- Determinar si un número es positivo, negativo o cero.
- Validar si una contraseña cumple determinados requisitos.
- Mostrar un mensaje diferente según la opción seleccionada por el usuario.

Para controlar este comportamiento, Kotlin proporciona distintas **estructuras de decisión**.

En este tema estudiaremos dos de ellas:

- `if`: permite ejecutar instrucciones dependiendo de si una condición se cumple o no.
- `when`: permite seleccionar entre diferentes alternativas en función de un valor o de distintas condiciones.

Una característica importante de Kotlin es que ambas estructuras pueden utilizarse como **expresiones**, es decir, pueden producir un resultado que podemos asignar a una variable o utilizar en otra expresión.

---

## 11.2. Estructura condicional `if`

La estructura `if` permite ejecutar un bloque de instrucciones cuando se cumple una condición.

Su sintaxis básica es:

```kotlin
if (condition) {
    // Instrucciones que se ejecutan si la condición es verdadera
}
```

La condición debe ser una expresión de tipo `Boolean`, cuyo resultado será `true` o `false`.

Por ejemplo:

```kotlin
fun main() {
    val age = 20

    if (age >= 18) {
        println("Eres mayor de edad")
    }
}
```

En este ejemplo, el bloque de instrucciones se ejecuta únicamente cuando `age >= 18` es verdadero.

Si la condición es falsa, el programa continúa con la siguiente instrucción después del bloque `if`.

### 11.2.1. Estructura `if-else`

Podemos utilizar `else` para indicar qué instrucciones deben ejecutarse cuando la condición del `if` no se cumple.

```kotlin
if (condition) {
    // Instrucciones si la condición es verdadera
} else {
    // Instrucciones si la condición es falsa
}
```

Ejemplo:

```kotlin
fun main() {
    val age = 16

    if (age >= 18) {
        println("Eres mayor de edad")
    } else {
        println("Eres menor de edad")
    }
}
```

Salida:

```text
Eres menor de edad
```

Los dos bloques son excluyentes: se ejecutará uno u otro, pero nunca ambos.

### 11.2.2. Estructura `if-else if-else`

Cuando necesitamos comprobar varias condiciones, podemos encadenar diferentes estructuras `if` mediante `else if`.

```kotlin
if (condition1) {
    // Instrucciones si condition1 es verdadera
} else if (condition2) {
    // Instrucciones si condition2 es verdadera
} else if (condition3) {
    // Instrucciones si condition3 es verdadera
} else {
    // Instrucciones si ninguna condición es verdadera
}
```

Las condiciones se evalúan en orden, de arriba hacia abajo. Se ejecuta únicamente el primer bloque cuya condición resulte verdadera.

Ejemplo:

```kotlin
fun main() {
    val score = 75

    if (score >= 90) {
        println("Sobresaliente")
    } else if (score >= 70) {
        println("Notable")
    } else if (score >= 50) {
        println("Aprobado")
    } else {
        println("Suspenso")
    }
}
```

Salida:

```text
Notable
```

Una vez encontrada una condición verdadera, el resto de condiciones ya no se evalúan.

Es importante ordenar correctamente las condiciones. Si comprobáramos primero `score >= 50`, por ejemplo, nunca llegaríamos a comprobar las condiciones más exigentes para las puntuaciones superiores.

### 11.2.3. Condiciones compuestas

Las condiciones de un `if` pueden combinarse utilizando los operadores lógicos que hemos estudiado: `&&`, `||` y `!`.

Por ejemplo, podemos comprobar si una persona tiene una edad comprendida entre dos límites:

```kotlin
fun main() {
    val age = 25

    if (age >= 18 && age <= 65) {
        println("Edad comprendida entre 18 y 65 años")
    } else {
        println("Edad fuera del intervalo")
    }
}
```

También podemos utilizar operadores de pertenencia para simplificar algunas comprobaciones:

```kotlin
fun main() {
    val age = 25

    if (age in 18..65) {
        println("Edad comprendida entre 18 y 65 años")
    } else {
        println("Edad fuera del intervalo")
    }
}
```

---

## 11.3. `if` como expresión

Una característica importante de Kotlin es que `if` no solamente puede utilizarse como una estructura de control, sino también como una **expresión que devuelve un valor**.

Esto significa que podemos asignar directamente a una variable el resultado de una estructura `if`.

```kotlin
fun main() {
    val age = 20

    val message = if (age >= 18) {
        "Mayor de edad"
    } else {
        "Menor de edad"
    }

    println(message)
}
```

Salida:

```text
Mayor de edad
```

En este ejemplo, la expresión `if` devuelve el resultado del bloque que se ejecuta y ese resultado se asigna a `message`.

### 11.3.1. Valor de una expresión `if`

Cuando utilizamos `if` como expresión, el valor devuelto por cada rama es el resultado de su última expresión.

```kotlin
fun main() {
    val firstNumber = 10
    val secondNumber = 20

    val maximum = if (firstNumber > secondNumber) {
        firstNumber
    } else {
        secondNumber
    }

    println("El mayor es $maximum")
}
```

Salida:

```text
El mayor es 20
```

Observa que no necesitamos utilizar `return`. El valor de la última expresión de cada bloque se convierte automáticamente en el resultado de la expresión `if`.

También podemos utilizar una expresión `if` más sencilla cuando cada rama contiene una única expresión:

```kotlin
fun main() {
    val number = 15

    val result = if (number % 2 == 0) "Par" else "Impar"

    println(result)
}
```

### 11.3.2. Todas las ramas deben proporcionar un resultado

Cuando utilizamos `if` como expresión, debe existir una alternativa para todos los casos posibles.

Por eso, normalmente necesitamos incluir `else`.

El siguiente ejemplo no es válido:

```kotlin
fun main() {
    val age = 20

    // No es válido como expresión:
    // val message = if (age >= 18) "Mayor de edad"
}
```

Si la condición fuera falsa, no existiría ningún valor que asignar a `message`.

En cambio, sí podemos utilizar un `if` sin `else` cuando lo empleamos como una estructura de control:

```kotlin
fun main() {
    val age = 20

    if (age >= 18) {
        println("Mayor de edad")
    }
}
```

---

## 11.4. Estructura de decisión `when`

La estructura `when` permite seleccionar entre diferentes alternativas.

A diferencia de otras estructuras de decisión, Kotlin permite utilizar `when` de **dos formas sintácticas diferentes**:

1. **`when` con argumento:** se indica un valor entre paréntesis y se compara con las distintas alternativas.
2. **`when` sin argumento:** no se indica ningún valor entre paréntesis; cada alternativa contiene una condición booleana que se evalúa directamente.

Es importante distinguir ambas modalidades porque, aunque comparten la misma estructura general, se utilizan en situaciones diferentes.

### 11.4.1. `when` con argumento

En esta modalidad, indicamos entre paréntesis el valor que queremos evaluar.

Su sintaxis es:

```kotlin
when (value) {
    option1 -> {
        // Instrucciones
    }

    option2 -> {
        // Instrucciones
    }

    else -> {
        // Instrucciones si no coincide ninguna alternativa
    }
}
```

Kotlin evalúa el valor indicado entre paréntesis y lo compara con las diferentes alternativas. Se ejecuta el bloque correspondiente a la primera alternativa que coincide.

Por ejemplo:

```kotlin
fun main() {
    val day = 3

    when (day) {
        1 -> println("Lunes")
        2 -> println("Martes")
        3 -> println("Miércoles")
        4 -> println("Jueves")
        5 -> println("Viernes")
        6 -> println("Sábado")
        7 -> println("Domingo")
        else -> println("Día no válido")
    }
}
```

Salida:

```text
Miércoles
```

En este ejemplo, `when` compara el valor de `day` con cada una de las alternativas hasta encontrar una coincidencia.

No es necesario utilizar `break` al final de cada alternativa. Una vez ejecutado el bloque correspondiente, la estructura `when` finaliza.

**Agrupar varias alternativas**

Podemos asociar varios valores a un mismo bloque utilizando comas.

```kotlin
fun main() {
    val day = 6

    when (day) {
        1, 2, 3, 4, 5 -> println("Día laborable")
        6, 7 -> println("Fin de semana")
        else -> println("Día no válido")
    }
}
```

Salida:

```text
Fin de semana
```

De esta forma evitamos repetir instrucciones cuando varias alternativas deben producir el mismo resultado.

**Utilizar rangos**

También podemos utilizar el operador `in` para comprobar si el valor pertenece a un rango.

```kotlin
fun main() {
    val score = 85

    when (score) {
        in 90..100 -> println("Sobresaliente")
        in 70..89 -> println("Notable")
        in 50..69 -> println("Aprobado")
        in 0..49 -> println("Suspenso")
        else -> println("Puntuación no válida")
    }
}
```

Salida:

```text
Notable
```

**Comprobar tipos con `is`**

El operador `is` permite comprobar si un valor pertenece a un tipo determinado. También podemos utilizarlo en las alternativas de `when` con argumento.

```kotlin
fun main() {
    val value: Any = "Kotlin"

    when (value) {
        is String -> println("Es una cadena de texto")
        is Int -> println("Es un número entero")
        is Double -> println("Es un número decimal")
        else -> println("Tipo no reconocido")
    }
}
```

Salida:

```text
Es una cadena de texto
```

Kotlin también puede aplicar conversiones inteligentes (*smart casts*) cuando comprueba el tipo de un valor.

```kotlin
fun main() {
    val value: Any = "Kotlin"

    when (value) {
        is String -> println("Número de caracteres: ${value.length}")
        is Int -> println("Valor entero: $value")
        else -> println("Otro tipo de dato")
    }
}
```

Dentro de la primera alternativa, Kotlin sabe que `value` es de tipo `String` y permite acceder a su propiedad `length`.

### 11.4.2. `when` sin argumento

En esta segunda modalidad no indicamos ningún valor entre paréntesis.

Cada alternativa contiene una expresión booleana que se evalúa directamente.

Su sintaxis es:

```kotlin
when {
    condition1 -> {
        // Instrucciones
    }

    condition2 -> {
        // Instrucciones
    }

    else -> {
        // Instrucciones si ninguna condición es verdadera
    }
}
```

Kotlin evalúa las condiciones en orden y ejecuta el bloque correspondiente a la primera condición que resulte verdadera.

Por ejemplo:

```kotlin
fun main() {
    val number = 15

    when {
        number < 0 -> println("Número negativo")
        number == 0 -> println("Cero")
        number > 0 -> println("Número positivo")
    }
}
```

Salida:

```text
Número positivo
```

Observa que no hemos indicado ningún valor que comparar. Cada alternativa contiene una condición diferente.

Esta modalidad resulta especialmente útil cuando queremos evaluar varias condiciones que no consisten simplemente en comparar un mismo valor con distintas alternativas.

También podemos utilizar condiciones compuestas:

```kotlin
fun main() {
    val age = 25
    val hasPermission = true

    when {
        age < 18 -> println("Acceso denegado por edad")
        age >= 18 && hasPermission -> println("Acceso permitido")
        else -> println("No tienes permiso para acceder")
    }
}
```

En este caso, cada alternativa puede contener una condición lógica diferente.

### 11.4.3. Diferencias entre las dos modalidades de `when`

Podemos resumir sus diferencias de la siguiente manera:

| Característica | `when` con argumento | `when` sin argumento |
|---|---|---|
| Sintaxis inicial | `when (value)` | `when` |
| Qué se evalúa | Un valor común | Condiciones booleanas |
| Alternativas | Valores, rangos, tipos, etc. | Expresiones booleanas |
| Uso habitual | Seleccionar según el valor de una variable | Evaluar diferentes condiciones |

Por ejemplo, podemos resolver el mismo problema utilizando ambas modalidades:

**Con argumento:**

```kotlin
fun main() {
    val number = 15

    when (number) {
        in Int.MIN_VALUE..<0 -> println("Número negativo")
        0 -> println("Cero")
        in 1..Int.MAX_VALUE -> println("Número positivo")
    }
}
```

**Sin argumento:**

```kotlin
fun main() {
    val number = 15

    when {
        number < 0 -> println("Número negativo")
        number == 0 -> println("Cero")
        number > 0 -> println("Número positivo")
    }
}
```

Ambos programas producen el mismo resultado, pero utilizan modalidades diferentes de `when`.

---

## 11.5. `when` como expresión

Hasta ahora hemos utilizado `when` para ejecutar instrucciones. Sin embargo, al igual que `if`, también puede utilizarse como una **expresión que devuelve un valor**.

Esto significa que podemos asignar directamente a una variable el resultado de la alternativa seleccionada.

```kotlin
fun main() {
    val day = 6

    val dayType = when (day) {
        6, 7 -> "Fin de semana"
        in 1..5 -> "Día laborable"
        else -> "Día no válido"
    }

    println(dayType)
}
```

Salida:

```text
Fin de semana
```

El valor devuelto por cada alternativa es el resultado de su última expresión.

Por ejemplo:

```kotlin
fun main() {
    val score = 85

    val grade = when (score) {
        in 90..100 -> "Sobresaliente"
        in 70..89 -> "Notable"
        in 50..69 -> "Aprobado"
        in 0..49 -> "Suspenso"
        else -> "Puntuación no válida"
    }

    println("Calificación: $grade")
}
```

Salida:

```text
Calificación: Notable
```

### 11.5.1. Exhaustividad de `when`

Cuando utilizamos `when` como expresión, Kotlin debe poder determinar que todas las posibilidades están contempladas.

En los ejemplos anteriores hemos utilizado `else` para cubrir cualquier valor que no coincida con las alternativas anteriores.

En algunos casos, el compilador puede comprobar que ya hemos contemplado todos los valores posibles y permitir omitir `else`.

Por ejemplo, cuando trabajamos con valores booleanos:

```kotlin
fun main() {
    val isActive = true

    val message = when (isActive) {
        true -> "La cuenta está activa"
        false -> "La cuenta está desactivada"
    }

    println(message)
}
```

Como una variable `Boolean` solamente puede contener `true` o `false`, no necesitamos una alternativa adicional.

En cambio, si utilizamos un `when` como expresión sobre un `Int`, normalmente tendremos que incluir `else`, ya que existen muchos valores posibles.

---

## 11.6. Utilizar una variable local en `when`

Kotlin permite declarar una variable dentro de la propia estructura `when` con argumento.

Esta variable se inicializa una sola vez y puede utilizarse en todas las alternativas.

```kotlin
fun main() {
    val message = when (val score = 85) {
        in 90..100 -> "Sobresaliente"
        in 70..89 -> "Notable"
        in 50..69 -> "Aprobado"
        in 0..49 -> "Suspenso"
        else -> "Puntuación no válida"
    }

    println(message)
}
```

La variable `score` solamente está disponible dentro de la estructura `when`.

Esta característica resulta útil cuando necesitamos evaluar un valor y no queremos declarar una variable fuera de la estructura.

---

## 11.7. Diferencias entre `if` y `when`

Ambas estructuras permiten tomar decisiones, pero tienen características y usos diferentes.

| Característica | `if` | `when` |
|---|---|---|
| Evaluar una condición | Sí | Sí |
| Comprobar varias condiciones | Mediante `else if` | Mediante alternativas |
| Comparar un valor con distintas posibilidades | Posible | Especialmente adecuado |
| Comprobar rangos | Sí | Sí |
| Comprobar tipos | Sí, mediante `is` | Sí, mediante `is` |
| Utilizarse como expresión | Sí | Sí |
| Necesitar una alternativa final | `else` cuando se utiliza como expresión | Depende de si todas las posibilidades están contempladas |

Como orientación general:

- Utilizaremos `if` cuando necesitemos comprobar una condición o combinar varias condiciones lógicas.
- Utilizaremos `when` con argumento cuando necesitemos seleccionar entre varias alternativas que dependen de un mismo valor.
- Utilizaremos `when` sin argumento cuando necesitemos evaluar diferentes condiciones booleanas.

No obstante, ambas estructuras son flexibles y en muchos casos podemos resolver un mismo problema utilizando cualquiera de ellas.

---

## 11.8. Resumen

Las estructuras de decisión permiten modificar el flujo de ejecución de un programa dependiendo de determinadas condiciones.

| Estructura | Finalidad |
|---|---|
| `if` | Ejecutar instrucciones si se cumple una condición |
| `if-else` | Elegir entre dos alternativas |
| `if-else if-else` | Elegir entre varias condiciones |
| `when` con argumento | Comparar un valor con diferentes alternativas |
| `when` sin argumento | Evaluar directamente diferentes condiciones |
| `if` como expresión | Obtener un valor dependiendo de una condición |
| `when` como expresión | Obtener un valor dependiendo de una alternativa |

### Ideas fundamentales

- Las condiciones de `if` deben producir un valor booleano.
- `else` permite definir qué hacer cuando no se cumple una condición.
- `else if` permite encadenar varias comprobaciones.
- `when` tiene dos modalidades: con argumento y sin argumento.
- En `when` con argumento se compara un valor con diferentes alternativas.
- En `when` sin argumento cada alternativa contiene una condición booleana.
- Podemos agrupar alternativas mediante comas y utilizar rangos con `in`.
- Podemos utilizar `is` para comprobar el tipo de un valor.
- Tanto `if` como `when` pueden utilizarse como expresiones que devuelven un resultado.
- Cuando utilizamos estas estructuras como expresiones, debemos garantizar que existe un resultado para todos los casos posibles.
- A diferencia de `switch` en Java, las alternativas de `when` no necesitan `break`.