# Clases, objetos y referencias en Kotlin

## 1. Introducción

En programación orientada a objetos, las clases permiten definir nuevos tipos de datos cuyos valores son objetos.

Una clase describe las características y el comportamiento que tendrán sus objetos. Cada objeto es una instancia independiente creada a partir de esa definición.

En este apartado estudiaremos cómo declarar clases, crear objetos y trabajar con las referencias que permiten acceder a ellos.

También compararemos la sintaxis de Kotlin con la de Java, ya que ambos lenguajes comparten muchos de los conceptos fundamentales de la programación orientada a objetos.

## 2. Definición de clases

En Kotlin, una clase se declara mediante la palabra reservada `class`, seguida del nombre de la clase.

La sintaxis básica es:

```kotlin
class ClassName {
    // Cuerpo de la clase
}
```

Por ejemplo:

```kotlin
class Person {
}
```

Esta declaración define una clase denominada `Person`.

Por convención, los nombres de las clases utilizan **UpperCamelCase**: cada palabra comienza con mayúscula y no se utilizan guiones bajos para separar palabras.

```kotlin
class BankAccount {
}

class StudentRecord {
}

class GameCharacter {
}
```

La declaración de una clase define un nuevo tipo que podemos utilizar en nuestro programa, pero no crea por sí misma ningún objeto.

Es decir, después de declarar `Person`, conocemos un nuevo tipo de dato, pero todavía no hemos creado ninguna persona.

## 3. Clases en Java y Kotlin: una primera comparación

Si ya conocemos la programación orientada a objetos en Java, podemos observar que Kotlin permite definir clases y crear objetos utilizando una sintaxis mucho más concisa.

Vamos a comparar la implementación de una misma clase en ambos lenguajes.

### 3.1. Implementación en Java

En Java, una clase sencilla que represente a una persona podría definirse de la siguiente manera:

```java
public class Person {

    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void introduce() {
        System.out.println("Hola, me llamo " + name
                + " y tengo " + age + " años.");
    }
}
```

Esta clase contiene:

- Dos atributos privados: `name` y `age`.
- Un constructor que inicializa ambos atributos.
- Métodos getters para consultar sus valores.
- Métodos setters para modificarlos.
- Un método `introduce()` que muestra información de la persona.

Para crear un objeto utilizaríamos:

```java
Person person = new Person("Ana", 25);

person.introduce();
```

### 3.2. Implementación en Kotlin

La misma clase puede definirse en Kotlin de una forma mucho más compacta:

```kotlin
class Person(
    var name: String,
    var age: Int
) {
    fun introduce() {
        println("Hola, me llamo $name y tengo $age años.")
    }
}
```

Podemos crear un objeto de esta clase de la siguiente manera:

```kotlin
val person = Person("Ana", 25)

person.introduce()
```

Observamos varias diferencias importantes.

**1. Constructor integrado en la declaración de la clase**

En Kotlin podemos declarar un constructor primario directamente después del nombre de la clase:

```kotlin
class Person(
    var name: String,
    var age: Int
)
```

No necesitamos escribir un constructor como método independiente dentro del cuerpo de la clase.

**2. Propiedades en lugar de atributos y métodos de acceso explícitos**

En Java hemos tenido que declarar los atributos y escribir manualmente los métodos getters y setters.

En Kotlin podemos declarar propiedades directamente en el constructor:

```kotlin
var name: String
var age: Int
```

Al utilizar `var`, Kotlin proporciona automáticamente un getter y un setter para cada propiedad.

Si utilizamos `val`, la propiedad solamente dispondrá de un getter y no podrá reasignarse después de su inicialización.

**3. Menos código para expresar la misma funcionalidad**

Kotlin incorpora características del lenguaje que permiten reducir considerablemente el código necesario para definir clases y crear objetos.

Esto no significa que desaparezcan los conceptos de constructor, propiedad o encapsulación. Simplemente, Kotlin proporciona una sintaxis que permite expresarlos de forma más directa.

### 3.3. Creación de objetos en ambos lenguajes

También podemos observar una diferencia en la sintaxis utilizada para crear objetos.

En Java:

```java
Person person = new Person("Ana", 25);
```

En Kotlin:

```kotlin
val person = Person("Ana", 25)
```

En Kotlin no se utiliza la palabra reservada `new` para crear objetos.

Además, podemos utilizar `val` junto con la inferencia de tipos para declarar la referencia sin necesidad de escribir explícitamente el tipo `Person`.

### 3.4. Resumen de las diferencias

| Concepto | Java | Kotlin |
|---|---|---|
| Declaración de clase | `class Person` | `class Person` |
| Constructor | Se declara dentro de la clase. | Puede declararse en la cabecera de la clase. |
| Atributos / propiedades | Normalmente se declaran como campos. | Se declaran como propiedades. |
| Getter y setter | Habitualmente se escriben explícitamente. | Se generan automáticamente para las propiedades. |
| Creación de objetos | `new Person()` | `Person()` |
| Referencia | Puede declararse con el tipo explícito. | Puede utilizar inferencia de tipos con `val` o `var`. |

La principal diferencia que debemos entender es que Kotlin no elimina los conceptos fundamentales de la programación orientada a objetos que ya conocemos de Java. Ofrece una sintaxis más concisa y mecanismos propios del lenguaje para trabajar con clases, propiedades y objetos.

## 4. Creación de objetos

Una vez definida una clase, podemos crear objetos a partir de ella.

En Kotlin, la creación de un objeto se realiza mediante una llamada al constructor de la clase.

La sintaxis básica es:

```kotlin
val referenceName = ClassName()
```

Por ejemplo:

```kotlin
class Person {
}

fun main() {
    val person = Person()
}
```

La expresión `Person()` crea un objeto de la clase `Person`.

La variable `person` permite acceder a ese objeto mediante una referencia.

Podemos crear tantos objetos como necesitemos a partir de una misma clase:

```kotlin
class Person {
}

fun main() {
    val firstPerson = Person()
    val secondPerson = Person()
    val thirdPerson = Person()
}
```

En este ejemplo se crean tres objetos diferentes de la clase `Person`.

Aunque todos pertenecen al mismo tipo, cada uno es una instancia independiente.

### 4.1. El constructor por defecto

Cuando declaramos una clase sin especificar ningún constructor, Kotlin proporciona un constructor primario sin parámetros.

Por eso podemos crear objetos utilizando una llamada como esta:

```kotlin
val person = Person()
```

Más adelante estudiaremos los constructores y veremos cómo definirlos para que los objetos puedan recibir información durante su creación.

## 5. Referencias a objetos

Cuando creamos un objeto, necesitamos alguna forma de acceder a él para poder utilizarlo.

En Kotlin, las variables que almacenan objetos contienen **referencias a esos objetos**, no una copia completa del objeto.

Por ejemplo:

```kotlin
class Person {
}

fun main() {
    val person = Person()
}
```

Podemos interpretar lo que sucede de la siguiente manera:

1. Se crea un objeto de la clase `Person`.
2. Se obtiene una referencia a ese objeto.
3. La variable `person` almacena esa referencia.

Es importante distinguir entre el objeto y la variable que permite acceder a él.

- El **objeto** es la instancia creada en memoria.
- La **referencia** permite identificar y acceder a esa instancia.
- La **variable** es el elemento que almacena esa referencia.

Podemos representar esta relación de forma simplificada:

```text
person ──────────► objeto Person
```

La variable no contiene directamente el objeto, sino una referencia a él.

### 5.1. Referencias y variables

Las referencias a objetos pueden almacenarse en variables declaradas mediante `val` o `var`.

```kotlin
class Person {
}

fun main() {
    val firstPerson = Person()
    var secondPerson = Person()
}
```

La diferencia entre `val` y `var` sigue siendo la misma que hemos estudiado anteriormente:

- `val` impide reasignar la variable.
- `var` permite reasignar la variable.

Sin embargo, cuando una variable contiene una referencia a un objeto, debemos distinguir entre modificar la referencia y modificar el propio objeto.

Por ejemplo, una variable declarada con `val` no puede apuntar a otro objeto, pero eso no significa necesariamente que el objeto al que apunta sea inmutable.

```kotlin
class Person {
    var age = 0
}

fun main() {
    val person = Person()

    person.age = 25
}
```

En este ejemplo, `person` está declarada con `val`, por lo que no podemos asignarle otra referencia.

Sin embargo, podemos modificar el estado del objeto al que apunta, porque su propiedad `age` es mutable.

Por tanto:

- `val` protege la referencia frente a una reasignación.
- No convierte automáticamente el objeto referenciado en inmutable.

## 6. Varias referencias al mismo objeto

Podemos asignar a una variable la referencia almacenada en otra variable.

Cuando hacemos esto, no se crea un nuevo objeto. Ambas variables pasan a referenciar la misma instancia.

Por ejemplo:

```kotlin
class Person {
    var age = 0
}

fun main() {
    val firstPerson = Person()

    firstPerson.age = 25

    val secondPerson = firstPerson

    secondPerson.age = 30

    println(firstPerson.age)
    println(secondPerson.age)
}
```

La salida será:

```text
30
30
```

¿Por qué sucede esto?

Porque `firstPerson` y `secondPerson` contienen referencias al mismo objeto.

Podemos representar esta situación de la siguiente manera:

```text
firstPerson ─────┐
                 ├────► objeto Person
secondPerson ────┘
```

Cuando modificamos el objeto a través de `secondPerson`, también observamos el cambio al acceder mediante `firstPerson`.

Esto ocurre porque no existen dos objetos diferentes, sino uno solo al que podemos acceder mediante dos referencias.

### 6.1. Alias de referencias

Cuando varias variables hacen referencia al mismo objeto, podemos decir que existen alias para ese objeto.

Un alias es simplemente otro nombre o referencia que permite acceder a la misma instancia.

Esta situación es importante porque una modificación realizada a través de cualquiera de esas referencias afecta al mismo objeto.

## 7. Comparación de referencias e identidad

En Kotlin disponemos de dos operadores de igualdad que debemos distinguir cuando trabajamos con objetos:

- `==`: comprueba la igualdad estructural.
- `===`: comprueba la igualdad referencial.

### 7.1. Igualdad referencial (`===`)

El operador `===` comprueba si dos referencias apuntan exactamente al mismo objeto.

Por ejemplo:

```kotlin
class Person {
}

fun main() {
    val firstPerson = Person()
    val secondPerson = firstPerson
    val thirdPerson = Person()

    println(firstPerson === secondPerson)
    println(firstPerson === thirdPerson)
}
```

La salida será:

```text
true
false
```

En el primer caso, ambas variables hacen referencia al mismo objeto.

En el segundo caso, se han creado dos objetos diferentes.

Por tanto, el operador `===` permite comprobar la identidad de los objetos.

### 7.2. Igualdad estructural (`==`)

El operador `==` comprueba si dos valores son iguales según la implementación de igualdad del tipo correspondiente.

En Kotlin, esta operación utiliza la igualdad definida mediante `equals()`.

Si una clase no redefine ese comportamiento, la implementación heredada de `Any` compara las referencias. Por tanto, en una clase normal sin sobrescritura de `equals()`, `==` y `===` pueden producir el mismo resultado.

Por ejemplo:

```kotlin
class Person {
}

fun main() {
    val firstPerson = Person()
    val secondPerson = Person()

    println(firstPerson == secondPerson)
    println(firstPerson === secondPerson)
}
```

En este caso, ambos resultados serán `false`, porque se trata de dos instancias diferentes y la clase no ha definido otro criterio de igualdad.

Más adelante veremos que algunas clases, como las `data class`, proporcionan automáticamente una implementación de igualdad basada en sus datos.

Por ahora, debemos recordar esta distinción:

| Operador | Qué comprueba |
|---|---|
| `==` | Igualdad estructural, según la implementación de igualdad del tipo. |
| `===` | Si ambas referencias apuntan al mismo objeto. |

## 8. Referencias nulas

En Kotlin, los tipos son no anulables por defecto.

Esto significa que una variable declarada para almacenar una referencia a un objeto no puede contener `null`, salvo que indiquemos expresamente que su tipo es nullable.

Por ejemplo:

```kotlin
class Person {
}

fun main() {
    val person: Person = Person()
}
```

La variable `person` tiene el tipo `Person` y debe contener una referencia válida a un objeto de esa clase.

Si intentamos asignarle `null`, el compilador mostrará un error:

```kotlin
val person: Person = null
```

Para permitir que una referencia pueda contener `null`, debemos utilizar el operador `?` en la declaración del tipo:

```kotlin
val person: Person? = null
```

Ahora la variable puede contener una referencia a un objeto `Person` o el valor `null`.

### 8.1. Diferencia entre una referencia válida y `null`

Una referencia puede encontrarse en dos situaciones:

- Contener una referencia a un objeto existente.
- Contener `null`, indicando que no referencia ningún objeto.

Por ejemplo:

```kotlin
class Person {
}

fun main() {
    val firstPerson: Person? = Person()
    val secondPerson: Person? = null
}
```

En este ejemplo:

- `firstPerson` referencia un objeto de la clase `Person`.
- `secondPerson` no referencia ningún objeto.

Esta distinción es importante porque no podemos utilizar una referencia nullable como si siempre contuviera un objeto.

Debemos comprobar previamente que no sea `null` o utilizar los mecanismos de seguridad frente a nulos que ya hemos estudiado.

Por ejemplo:

```kotlin
class Person {
    fun introduce() {
        println("Hola, soy una persona.")
    }
}

fun main() {
    val person: Person? = Person()

    if (person != null) {
        person.introduce()
    }
}
```

El compilador permite acceder al objeto dentro del bloque porque sabe que `person` no es `null` después de la comprobación.

También podemos utilizar el operador de llamada segura:

```kotlin
person?.introduce()
```

Si `person` contiene una referencia válida, se ejecutará la función. Si contiene `null`, no se realizará ninguna llamada.

## 9. Objetos independientes

Es importante comprender que crear varios objetos a partir de una misma clase no significa que compartan automáticamente sus datos.

Cada instancia tiene su propio estado.

Por ejemplo:

```kotlin
class Person {
    var age = 0
}

fun main() {
    val firstPerson = Person()
    val secondPerson = Person()

    firstPerson.age = 25
    secondPerson.age = 40

    println(firstPerson.age)
    println(secondPerson.age)
}
```

La salida será:

```text
25
40
```

Cada objeto mantiene su propio valor para la propiedad `age`.

Podemos representar esta situación de la siguiente manera:

```text
firstPerson ─────► objeto Person
                    age = 25

secondPerson ────► objeto Person
                    age = 40
```

Aunque los dos objetos proceden de la misma clase, son instancias independientes.

Esto es precisamente lo que permite crear múltiples entidades a partir de una única definición.

---

## 10. Resumen

| Concepto | Descripción |
|---|---|
| Clase | Define un nuevo tipo de objeto. |
| Objeto | Es una instancia concreta de una clase. |
| Instanciación | Proceso de creación de un objeto. |
| Referencia | Permite acceder a un objeto. |
| `val` | Impide reasignar una referencia, pero no garantiza la inmutabilidad del objeto. |
| `var` | Permite reasignar una referencia. |
| Alias | Referencia adicional al mismo objeto. |
| `===` | Comprueba si dos referencias apuntan al mismo objeto. |
| `==` | Comprueba la igualdad según el tipo. |
| `null` | Indica que una referencia no apunta a ningún objeto. |
| Tipo nullable (`?`) | Permite que una variable pueda contener `null`. |

## 11. Ideas fundamentales

- Una clase define un tipo; no crea automáticamente objetos.
- Un objeto es una instancia concreta de una clase.
- Las variables que almacenan objetos contienen referencias a ellos.
- Dos variables pueden referenciar el mismo objeto.
- Modificar un objeto mediante una referencia afecta a todas las referencias que apuntan a él.
- Dos objetos pueden tener el mismo estado y seguir siendo instancias diferentes.
- `===` comprueba la identidad de los objetos, mientras que `==` comprueba su igualdad.
- En Kotlin, las referencias no admiten `null` salvo que se declaren con un tipo nullable.