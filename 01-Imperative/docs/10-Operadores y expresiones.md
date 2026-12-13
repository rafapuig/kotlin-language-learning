# 10. Operadores y expresiones en Kotlin

## 10.1. Introducción

Los operadores permiten realizar operaciones sobre valores y variables. Dependiendo de su finalidad, podemos utilizarlos para realizar cálculos matemáticos, comparar valores, combinar condiciones o comprobar si un elemento pertenece a un rango.

Una **expresión** es una combinación de valores, variables, operadores y llamadas que produce un resultado.

Por ejemplo:

```kotlin
val result = 10 + 5
```

La expresión `10 + 5` utiliza el operador `+` para sumar dos valores y produce como resultado el valor `15`.

En Kotlin, las expresiones tienen un tipo y producen un resultado que podemos utilizar en otras expresiones, asignar a una variable o mostrar por consola.

```kotlin
fun main() {
    val price = 25.0
    val quantity = 3

    val total = price * quantity

    println("Importe total: $total euros")
}
```

En este tema estudiaremos los principales operadores del lenguaje y cómo se utilizan para construir expresiones.

---

## 10.2. Operadores aritméticos

Los operadores aritméticos permiten realizar operaciones matemáticas con valores numéricos.

| Operador | Operación | Ejemplo | Resultado |
|---|---|---|---|
| `+` | Suma | `10 + 3` | `13` |
| `-` | Resta | `10 - 3` | `7` |
| `*` | Multiplicación | `10 * 3` | `30` |
| `/` | División | `10 / 3` | `3` |
| `%` | Resto de la división | `10 % 3` | `1` |

### Suma, resta y multiplicación

Su funcionamiento es equivalente al de las operaciones matemáticas habituales.

```kotlin
fun main() {
    val firstNumber = 12
    val secondNumber = 5

    println("Suma: ${firstNumber + secondNumber}")
    println("Resta: ${firstNumber - secondNumber}")
    println("Multiplicación: ${firstNumber * secondNumber}")
}
```

Salida:

```text
Suma: 17
Resta: 7
Multiplicación: 60
```

### División

El operador `/` permite dividir dos valores numéricos.

Debemos tener en cuenta que el resultado depende del tipo de los operandos.

Cuando dividimos dos enteros, el resultado también es un entero y se descarta la parte decimal.

```kotlin
fun main() {
    val firstNumber = 10
    val secondNumber = 3

    val result = firstNumber / secondNumber

    println("Resultado: $result")
}
```

Salida:

```text
Resultado: 3
```

En cambio, si al menos uno de los operandos es de tipo `Double`, el resultado será decimal.

```kotlin
fun main() {
    val firstNumber = 10.0
    val secondNumber = 3

    val result = firstNumber / secondNumber

    println("Resultado: $result")
}
```

Salida:

```text
Resultado: 3.3333333333333335
```

Por tanto, debemos prestar atención a los tipos de datos utilizados en las operaciones.

### Operador módulo o resto

El operador `%` devuelve el resto de una división entera.

```kotlin
fun main() {
    val result = 17 % 5

    println("El resto es $result")
}
```

Salida:

```text
El resto es 2
```

Este operador resulta especialmente útil para determinar si un número es par o impar.

Un número es par cuando el resto de dividirlo entre dos es cero.

```kotlin
fun main() {
    val number = 18

    val remainder = number % 2

    println("¿Es par? ${remainder == 0}")
}
```

Salida:

```text
¿Es par? true
```

También podemos utilizarlo directamente dentro de una condición:

```kotlin
fun main() {
    val number = 17

    if (number % 2 == 0) {
        println("El número es par")
    } else {
        println("El número es impar")
    }
}
```

### División entre cero

No podemos realizar una división entera entre cero. Esta operación provoca una excepción `ArithmeticException`.

```kotlin
fun main() {
    val result = 10 / 0

    println(result)
}
```

En las divisiones con valores de tipo `Float` o `Double`, el comportamiento es diferente: una división entre cero puede producir valores especiales como `Infinity` o `NaN`.

---

## 10.3. Operadores unarios

Los operadores unarios actúan sobre un único operando.

Los principales son:

| Operador | Significado | Ejemplo |
|---|---|---|
| `+` | Signo positivo | `+number` |
| `-` | Negación aritmética | `-number` |
| `++` | Incremento | `number++` |
| `--` | Decremento | `number--` |
| `!` | Negación lógica | `!isActive` |

### Signo positivo y negativo

El operador unario `+` mantiene el signo del valor, mientras que `-` cambia su signo.

```kotlin
fun main() {
    val number = 10

    println(+number)
    println(-number)
}
```

Salida:

```text
10
-10
```

### Incremento y decremento

Los operadores `++` y `--` permiten incrementar o decrementar una variable en una unidad.

```kotlin
fun main() {
    var counter = 5

    counter++
    println("Contador: $counter")

    counter--
    println("Contador: $counter")
}
```

Salida:

```text
Contador: 6
Contador: 5
```

Estos operadores necesitan actuar sobre una variable modificable, por lo que no podemos utilizarlos para modificar una variable declarada con `val`.

#### Incremento prefijo y posfijo

Podemos colocar el operador antes o después de la variable.

- **Prefijo (`++variable`)**: incrementa primero la variable y después produce su nuevo valor.
- **Posfijo (`variable++`)**: produce primero el valor anterior y después incrementa la variable.

La diferencia se aprecia cuando utilizamos el resultado de la expresión.

```kotlin
fun main() {
    var counter = 5

    val firstResult = ++counter

    println("Resultado prefijo: $firstResult")
    println("Contador: $counter")

    counter = 5

    val secondResult = counter++

    println("Resultado posfijo: $secondResult")
    println("Contador: $counter")
}
```

Salida:

```text
Resultado prefijo: 6
Contador: 6
Resultado posfijo: 5
Contador: 6
```

Aunque el resultado de las expresiones es diferente, en ambos casos la variable termina incrementándose.

El mismo comportamiento se aplica a los operadores de decremento `--`.

---

## 10.4. Operadores de asignación

El operador de asignación `=` permite asignar un valor a una variable.

```kotlin
fun main() {
    var score = 10

    score = 20

    println("Puntuación: $score")
}
```

Salida:

```text
Puntuación: 20
```

Además, Kotlin proporciona operadores de asignación compuesta que permiten realizar una operación y asignar el resultado a la misma variable.

| Operador | Equivalencia |
|---|---|
| `+=` | `variable = variable + valor` |
| `-=` | `variable = variable - valor` |
| `*=` | `variable = variable * valor` |
| `/=` | `variable = variable / valor` |
| `%=` | `variable = variable % valor` |

Ejemplo:

```kotlin
fun main() {
    var score = 10

    score += 5
    println("Después de sumar: $score")

    score -= 3
    println("Después de restar: $score")

    score *= 2
    println("Después de multiplicar: $score")

    score /= 4
    println("Después de dividir: $score")
}
```

Salida:

```text
Después de sumar: 15
Después de restar: 12
Después de multiplicar: 24
Después de dividir: 6
```

Debemos recordar que estos operadores modifican la variable, por lo que no podemos utilizarlos con variables declaradas mediante `val`.

---

## 10.5. Operadores de comparación

Los operadores de comparación permiten comparar dos valores. El resultado de estas operaciones siempre es un valor de tipo `Boolean`: `true` o `false`.

| Operador | Significado | Ejemplo |
|---|---|---|
| `==` | Igualdad | `10 == 10` |
| `!=` | Desigualdad | `10 != 5` |
| `>` | Mayor que | `10 > 5` |
| `<` | Menor que | `5 < 10` |
| `>=` | Mayor o igual que | `10 >= 10` |
| `<=` | Menor o igual que | `5 <= 10` |

Ejemplo:

```kotlin
fun main() {
    val age = 20

    println("¿Tiene 18 años? ${age == 18}")
    println("¿Es mayor de edad? ${age >= 18}")
    println("¿Es menor de edad? ${age < 18}")
}
```

Salida:

```text
¿Tiene 18 años? false
¿Es mayor de edad? true
¿Es menor de edad? false
```

### Comparación de cadenas

También podemos utilizar `==` y `!=` para comparar cadenas.

En Kotlin, el operador `==` comprueba la igualdad estructural, es decir, si dos objetos tienen el mismo contenido según su implementación de igualdad.

```kotlin
fun main() {
    val firstName = "Laura"
    val secondName = "Laura"

    println(firstName == secondName)
    println(firstName != secondName)
}
```

Salida:

```text
true
false
```

La comparación de cadenas distingue entre mayúsculas y minúsculas.

```kotlin
fun main() {
    val firstName = "Laura"
    val secondName = "LAURA"

    println(firstName == secondName)
}
```

Salida:

```text
false
```

### Igualdad estructural y referencial

Kotlin distingue entre dos formas de comprobar la igualdad:

- `==`: comprueba si dos valores son iguales según su contenido.
- `===`: comprueba si dos referencias apuntan exactamente al mismo objeto.

Sus operadores de desigualdad correspondientes son `!=` y `!==`.

```kotlin
fun main() {
    val firstText = String(charArrayOf('K', 'o', 't', 'l', 'i', 'n'))
    val secondText = String(charArrayOf('K', 'o', 't', 'l', 'i', 'n'))

    println(firstText == secondText)
    println(firstText === secondText)
}
```

Salida:

```text
true
false
```

Las dos cadenas contienen el mismo texto, pero son objetos diferentes.

La igualdad estructural es la que utilizaremos habitualmente para comparar valores.

---

## 10.6. Operadores lógicos

Los operadores lógicos permiten combinar o invertir expresiones booleanas.

Kotlin dispone de tres operadores lógicos principales:

| Operador | Operación | Descripción |
|---|---|---|
| `&&` | AND lógico | Verdadero si ambas condiciones son verdaderas |
| `||` | OR lógico | Verdadero si al menos una condición es verdadera |
| `!` | NOT lógico | Invierte el valor booleano |

### Operador AND (`&&`)

El resultado es `true` únicamente cuando las dos condiciones son verdaderas.

| A | B | A && B |
|---|---|---|
| `true` | `true` | `true` |
| `true` | `false` | `false` |
| `false` | `true` | `false` |
| `false` | `false` | `false` |

Ejemplo:

```kotlin
fun main() {
    val age = 25
    val hasPermission = true

    val canEnter = age >= 18 && hasPermission

    println("¿Puede entrar? $canEnter")
}
```

Salida:

```text
¿Puede entrar? true
```

### Operador OR (`||`)

El resultado es `true` cuando al menos una de las condiciones es verdadera.

| A | B | A \|\| B |
|---|---|---|
| `true` | `true` | `true` |
| `true` | `false` | `true` |
| `false` | `true` | `true` |
| `false` | `false` | `false` |

Ejemplo:

```kotlin
fun main() {
    val isWeekend = false
    val isHoliday = true

    val canRest = isWeekend || isHoliday

    println("¿Es día de descanso? $canRest")
}
```

Salida:

```text
¿Es día de descanso? true
```

### Operador NOT (`!`)

Invierte el valor de una expresión booleana.

| A | !A |
|---|---|
| `true` | `false` |
| `false` | `true` |

Ejemplo:

```kotlin
fun main() {
    val isLoggedIn = false

    println("¿No ha iniciado sesión? ${!isLoggedIn}")
}
```

Salida:

```text
¿No ha iniciado sesión? true
```

### Evaluación en cortocircuito

Los operadores `&&` y `||` utilizan evaluación en cortocircuito (*short-circuit evaluation*).

Esto significa que Kotlin no evalúa necesariamente todos los operandos de una expresión lógica.

- Con `&&`, si el primer operando es `false`, el resultado ya será `false` y no es necesario evaluar el segundo.
- Con `||`, si el primer operando es `true`, el resultado ya será `true` y no es necesario evaluar el segundo.

Por ejemplo:

```kotlin
fun main() {
    val number = 0

    val result = number != 0 && 10 / number > 2

    println("Resultado: $result")
}
```

Salida:

```text
Resultado: false
```

Como `number != 0` es falso, Kotlin no evalúa la segunda condición. De esta forma se evita realizar una división entre cero.

---

## 10.7. Operadores de rango

Kotlin dispone de operadores específicos para trabajar con rangos de valores.

Un rango representa una secuencia de valores comprendidos entre un límite inferior y otro superior.

### Operador `..`

El operador `..` crea un rango que incluye tanto el límite inferior como el superior.

```kotlin
fun main() {
    val numbers = 1..5

    println(numbers)
}
```

El rango representa los valores:

```text
1, 2, 3, 4, 5
```

Podemos utilizarlo, por ejemplo, para comprobar si un número está comprendido entre dos límites.

### Operador `..<`

El operador `..<` crea un rango que incluye el límite inferior, pero excluye el superior.

```kotlin
fun main() {
    val numbers = 1..<5

    println(numbers)
}
```

El rango representa los valores:

```text
1, 2, 3, 4
```

### Operador `downTo`

Podemos crear rangos descendentes mediante `downTo`.

```kotlin
fun main() {
    val numbers = 5 downTo 1

    println(numbers)
}
```

El rango representa los valores:

```text
5, 4, 3, 2, 1
```

### Operador `step`

Podemos establecer el incremento entre los elementos de un rango mediante `step`.

```kotlin
fun main() {
    val numbers = 0..10 step 2

    println(numbers)
}
```

El rango representa los valores:

```text
0, 2, 4, 6, 8, 10
```

También podemos combinar `step` con `downTo`:

```kotlin
fun main() {
    val numbers = 10 downTo 0 step 2

    println(numbers)
}
```

El rango representa los valores:

```text
10, 8, 6, 4, 2, 0
```

---

## 10.8. Operadores de pertenencia

Los operadores de pertenencia permiten comprobar si un valor pertenece a un rango o a una colección.

Kotlin utiliza:

- `in`: comprueba si un valor pertenece a un rango o colección.
- `!in`: comprueba si un valor no pertenece a un rango o colección.

El resultado siempre es un valor booleano.

Ejemplo:

```kotlin
fun main() {
    val age = 25

    println(age in 18..65)
    println(age !in 18..65)
}
```

Salida:

```text
true
false
```

También podemos utilizarlos directamente en condiciones:

```kotlin
fun main() {
    val score = 85

    if (score in 0..100) {
        println("La puntuación es válida")
    } else {
        println("La puntuación no es válida")
    }
}
```

Salida:

```text
La puntuación es válida
```

---

## 10.9. Operadores de comprobación de tipos

Kotlin permite comprobar si un objeto pertenece a un tipo determinado mediante el operador `is`.

También podemos utilizar `!is` para comprobar que un objeto no pertenece a un tipo.

```kotlin
fun main() {
    val value: Any = "Kotlin"

    println(value is String)
    println(value is Int)
    println(value !is Int)
}
```

Salida:

```text
true
false
true
```

El operador `is` resulta especialmente útil cuando trabajamos con variables cuyo tipo puede representar diferentes clases de valores.

Como vimos en el tema de Null Safety, una comprobación de tipo puede permitir que Kotlin realice una conversión inteligente (*smart cast*).

```kotlin
fun main() {
    val value: Any = "Kotlin"

    if (value is String) {
        println("La cadena tiene ${value.length} caracteres")
    }
}
```

Dentro del bloque `if`, Kotlin sabe que `value` es de tipo `String` y permite acceder a su propiedad `length`.

---

## 10.10. Operadores de bits

Kotlin también permite realizar operaciones a nivel de bits sobre valores enteros.

A diferencia de Java, Kotlin no utiliza símbolos como `&`, `|` o `^` para estas operaciones. En su lugar, proporciona funciones infijas.

Las principales son:

| Operación | Operador |
|---|---|
| AND bit a bit | `and` |
| OR bit a bit | `or` |
| XOR bit a bit | `xor` |
| Inversión de bits | `inv()` |
| Desplazamiento a la izquierda | `shl` |
| Desplazamiento a la derecha | `shr` |
| Desplazamiento a la derecha sin signo | `ushr` |

Por ejemplo:

```kotlin
fun main() {
    val firstNumber = 12
    val secondNumber = 10

    println(firstNumber and secondNumber)
    println(firstNumber or secondNumber)
    println(firstNumber xor secondNumber)
}
```

Estas operaciones trabajan directamente con la representación binaria de los números.

Son operaciones que aparecen en contextos más específicos, como el tratamiento de datos binarios, las máscaras de bits o determinadas operaciones de bajo nivel.

---

## 10.11. Precedencia de operadores

Cuando una expresión contiene varios operadores, Kotlin debe determinar en qué orden se realizan las operaciones.

La **precedencia** establece qué operadores se evalúan antes que otros.

Por ejemplo:

```kotlin
fun main() {
    val result = 10 + 5 * 2

    println(result)
}
```

Salida:

```text
20
```

La multiplicación tiene mayor precedencia que la suma, por lo que se calcula primero `5 * 2` y después se suma `10`.

Podemos modificar el orden utilizando paréntesis:

```kotlin
fun main() {
    val result = (10 + 5) * 2

    println(result)
}
```

Salida:

```text
30
```

Los paréntesis permiten agrupar expresiones y establecer explícitamente el orden de evaluación.

### Precedencia de los principales operadores

De mayor a menor precedencia, podemos resumir algunos de los grupos más habituales:

| Prioridad | Operadores |
|---|---|
| 1 | `()` |
| 2 | `++`, `--`, `+`, `-`, `!` (unarios) |
| 3 | `*`, `/`, `%` |
| 4 | `+`, `-` |
| 5 | `..`, `..<` |
| 6 | `<`, `>`, `<=`, `>=`, `in`, `!in`, `is`, `!is` |
| 7 | `==`, `!=`, `===`, `!==` |
| 8 | `&&` |
| 9 | `||` |
| 10 | `=`, `+=`, `-=`, `*=`, `/=`, `%=` |

Esta tabla es un resumen orientativo de los operadores más habituales. Algunos operadores tienen reglas específicas de precedencia y asociatividad.

Como recomendación, cuando una expresión combine varias operaciones, es conveniente utilizar paréntesis si ayudan a dejar claro el orden de evaluación.

---

## 10.12. Expresiones y sentencias

Es importante distinguir entre una expresión y una sentencia.

Una **expresión** produce un resultado que puede utilizarse en otra operación o asignarse a una variable.

Una **sentencia** representa una instrucción que realiza una acción dentro del programa.

Por ejemplo:

```kotlin
val result = 10 + 5
```

La expresión `10 + 5` produce el resultado `15`, que se asigna a la variable `result`.

En cambio:

```kotlin
println("Hola")
```

Es una llamada que ejecuta una acción: mostrar un mensaje por consola.

### Una particularidad de Kotlin: `if` como expresión

En Kotlin, algunas estructuras que en otros lenguajes se utilizan como sentencias también pueden producir un resultado.

Es el caso de `if`.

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

La expresión `if` produce el resultado de la última expresión de la rama que se ejecuta.

En este ejemplo, `message` recibe el texto `"Mayor de edad"`.

Esto permite utilizar `if` directamente para obtener un valor, sin necesidad de declarar primero una variable y asignarle un resultado en cada rama.

### La asignación no es una expresión

En Kotlin, una asignación no devuelve el valor asignado.

Por ejemplo, no podemos utilizar una asignación como parte de otra expresión:

```kotlin
fun main() {
    var number = 10

    // No es válido en Kotlin:
    // val result = (number = 20)
}
```

El operador `=` sirve para asignar valores, pero no produce un resultado que podamos utilizar en otra expresión.

Esta es una diferencia importante respecto a lenguajes como Java o C, donde las asignaciones sí pueden formar parte de expresiones.

---

## 10.13. Resumen

Los operadores permiten construir expresiones para realizar cálculos, comparar valores, combinar condiciones y trabajar con rangos y tipos.

| Categoría | Operadores principales | Finalidad |
|---|---|---|
| Aritméticos | `+`, `-`, `*`, `/`, `%` | Realizar operaciones matemáticas |
| Unarios | `+`, `-`, `++`, `--`, `!` | Actuar sobre un único operando |
| Asignación | `=`, `+=`, `-=`, `*=`, `/=`, `%=` | Asignar o modificar valores |
| Comparación | `==`, `!=`, `<`, `>`, `<=`, `>=` | Comparar valores |
| Igualdad referencial | `===`, `!==` | Comparar referencias |
| Lógicos | `&&`, `||`, `!` | Combinar condiciones |
| Rangos | `..`, `..<`, `downTo`, `step` | Crear secuencias de valores |
| Pertenencia | `in`, `!in` | Comprobar si un valor pertenece a un rango o colección |
| Comprobación de tipos | `is`, `!is` | Comprobar el tipo de un valor |
| Bits | `and`, `or`, `xor`, `inv()`, `shl`, `shr`, `ushr` | Realizar operaciones binarias |

### Ideas fundamentales

- Una expresión combina valores, variables y operadores y produce un resultado.
- Los operadores aritméticos permiten realizar cálculos.
- La división entre enteros descarta la parte decimal.
- Los operadores `++` y `--` permiten incrementar y decrementar variables.
- Los operadores de comparación y lógicos producen valores booleanos.
- Los operadores `&&` y `||` utilizan evaluación en cortocircuito.
- Los rangos permiten representar secuencias de valores.
- Los operadores `is` e `in` permiten comprobar tipos y pertenencia.
- La precedencia determina el orden de evaluación de los operadores.
- En Kotlin, `if` puede utilizarse como expresión, mientras que una asignación no produce un resultado.