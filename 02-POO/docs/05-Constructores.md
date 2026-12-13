# Constructores e inicialización de objetos en Kotlin

## 1. Introducción a los constructores

Los constructores son mecanismos especiales que permiten crear e inicializar objetos.

Cuando creamos un objeto, normalmente necesitamos proporcionar determinados valores iniciales para establecer su estado. Los constructores permiten definir qué información necesita un objeto para poder crearse y qué operaciones deben realizarse durante su inicialización.

En Kotlin existen dos tipos de constructores:

- **Constructor primario (*primary constructor*):** se declara en la cabecera de la clase y constituye la forma principal de inicializar sus objetos.
- **Constructores secundarios (*secondary constructors*):** se declaran dentro del cuerpo de la clase y permiten ofrecer otras formas de construir sus objetos.

Una clase puede tener un constructor primario y varios constructores secundarios, o solamente constructores secundarios.

### 1.1. Constructores en Java y Kotlin

En Java, los constructores se declaran dentro de la clase utilizando el mismo nombre que la clase.

```java
public class Person {

    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
```

Para crear un objeto:

```java
Person person = new Person("Ana", 25);
```

En Kotlin, los constructores tienen una sintaxis diferente. El constructor primario se declara directamente en la cabecera de la clase:

```kotlin
class Person(val name: String, val age: Int)
```

Para crear un objeto:

```kotlin
val person = Person("Ana", 25)
```

Observamos que Kotlin permite definir de forma mucho más concisa una clase cuyo objetivo principal es almacenar datos.

---

## 2. Constructor primario

El constructor primario (*primary constructor*) se declara en la cabecera de la clase, después del nombre de la clase.

```kotlin
class Person constructor(name: String, age: Int) {
    // Cuerpo de la clase
}
```

La palabra reservada `constructor` puede omitirse cuando no se necesitan modificadores de visibilidad ni anotaciones:

```kotlin
class Person(name: String, age: Int) {
    // Cuerpo de la clase
}
```

El constructor primario permite especificar los parámetros que deben proporcionarse al crear un objeto.

```kotlin
val person = Person("Ana", 25)
```

En este ejemplo, el constructor recibe dos parámetros:

- `name`, de tipo `String`.
- `age`, de tipo `Int`.

Es importante distinguir entre los parámetros del constructor y las propiedades de la clase: **un parámetro del constructor primario no se convierte automáticamente en una propiedad**.

### 2.1. Parámetros normales del constructor

Los parámetros del constructor primario pueden utilizarse durante la inicialización del objeto, pero no se convierten por sí mismos en propiedades.

```kotlin
class Rectangle(width: Double, height: Double) {

    val area = width * height
}
```

Los parámetros `width` y `height` se utilizan para calcular la propiedad `area`.

Sin embargo, no podemos acceder posteriormente a ellos a través de un objeto:

```kotlin
val rectangle = Rectangle(10.0, 5.0)

println(rectangle.area)

// Error: width no es una propiedad de Rectangle
// println(rectangle.width)
```

Los parámetros normales del constructor están disponibles durante la inicialización, pero no forman parte del estado accesible del objeto.

### 2.2. Parámetros declarados con `val` o `var`

Si queremos que un parámetro del constructor primario se convierta también en una propiedad de la clase, debemos declararlo utilizando `val` o `var`.

```kotlin
class Person(val name: String, var age: Int)
```

En este caso:

- `name` se convierte en una propiedad de solo lectura.
- `age` se convierte en una propiedad modificable.

Podemos acceder a ellas mediante los objetos:

```kotlin
val person = Person("Ana", 25)

println(person.name)
println(person.age)

person.age = 26
```

La utilización de `val` o `var` en los parámetros del constructor primario permite declarar propiedades de forma concisa.

### 2.3. Combinación de parámetros y propiedades

Podemos combinar parámetros normales y propiedades en un mismo constructor primario.

```kotlin
class Rectangle(
    width: Double,
    height: Double,
    val color: String
) {
    val area = width * height
}
```

En este ejemplo:

- `width` y `height` son parámetros normales.
- `color` se convierte en una propiedad.
- `area` es una propiedad calculada durante la inicialización.

Podemos consultar `color` y `area` después de crear el objeto, pero no acceder directamente a `width` y `height`.

```kotlin
val rectangle = Rectangle(10.0, 5.0, "Rojo")

println(rectangle.color)
println(rectangle.area)
```

### 2.4. Constructor primario vacío

Una clase puede declarar un constructor primario sin parámetros.

```kotlin
class Person()
```

También podemos omitir los paréntesis:

```kotlin
class Person
```

Ambas declaraciones permiten crear objetos sin proporcionar argumentos:

```kotlin
val person = Person()
```

En este caso, no se necesitan parámetros para construir el objeto.

---

## 3. Bloques de inicialización `init`

El constructor primario permite declarar los parámetros necesarios para crear un objeto, pero no contiene un cuerpo donde podamos escribir instrucciones.

Para realizar operaciones durante la inicialización de un objeto, Kotlin proporciona los **bloques de inicialización** (`init`).

Un bloque `init` se declara dentro del cuerpo de la clase:

```kotlin
class Person(val name: String, val age: Int) {

    init {
        println("Creando una persona.")
        println("Nombre: $name")
        println("Edad: $age")
    }
}
```

El código del bloque `init` se ejecuta cada vez que se crea un objeto mediante el constructor primario.

Los bloques `init` pueden acceder a los parámetros del constructor primario, incluso cuando estos no se han declarado como propiedades.

### 3.1. Validación de parámetros

Una de las aplicaciones más habituales de los bloques `init` es comprobar que los valores recibidos sean válidos.

```kotlin
class Person(val name: String, val age: Int) {

    init {
        require(name.isNotBlank()) {
            "El nombre no puede estar vacío."
        }

        require(age >= 0) {
            "La edad no puede ser negativa."
        }
    }
}
```

La función `require()` comprueba que una condición sea verdadera.

Si la condición no se cumple, lanza una excepción de tipo `IllegalArgumentException`.

De esta forma, evitamos que se creen objetos con valores iniciales incorrectos.

### 3.2. Varios bloques `init`

Una clase puede declarar varios bloques de inicialización.

Se ejecutan en el orden en el que aparecen en el cuerpo de la clase.

```kotlin
class Person(val name: String) {

    init {
        println("Primer bloque de inicialización.")
    }

    init {
        println("Segundo bloque de inicialización.")
    }
}
```

Al crear un objeto:

```kotlin
val person = Person("Ana")
```

Se obtiene:

```text
Primer bloque de inicialización.
Segundo bloque de inicialización.
```

### 3.3. Orden de inicialización

Kotlin inicializa las propiedades y ejecuta los bloques `init` siguiendo el orden en el que aparecen en el cuerpo de la clase.

Los parámetros del constructor primario están disponibles desde el comienzo de la inicialización.

Veamos un ejemplo:

```kotlin
class Example(val value: Int) {

    val first = initializeFirst()

    init {
        println("Primer bloque init.")
    }

    val second = initializeSecond()

    init {
        println("Segundo bloque init.")
    }

    private fun initializeFirst(): Int {
        println("Inicializando first.")
        return value * 2
    }

    private fun initializeSecond(): Int {
        println("Inicializando second.")
        return value * 3
    }
}
```

Al crear un objeto:

```kotlin
val example = Example(10)
```

La salida será:

```text
Inicializando first.
Primer bloque init.
Inicializando second.
Segundo bloque init.
```

Por tanto, el orden de inicialización depende de la posición de las propiedades y de los bloques `init` en el cuerpo de la clase.

---

## 4. Constructores secundarios

Además del constructor primario, Kotlin permite declarar constructores secundarios (*secondary constructors*).

Los constructores secundarios se declaran dentro del cuerpo de la clase utilizando la palabra reservada `constructor`.

Su finalidad es ofrecer formas alternativas de crear objetos, con diferentes parámetros o valores iniciales.

```kotlin
class Person(val name: String, val age: Int) {

    constructor(name: String) : this(name, 0)
}
```

En este ejemplo tenemos:

- Un constructor primario que recibe el nombre y la edad.
- Un constructor secundario que recibe únicamente el nombre.

Podemos crear objetos utilizando cualquiera de ellos:

```kotlin
val firstPerson = Person("Ana", 25)
val secondPerson = Person("Luis")
```

El segundo constructor proporciona el valor `0` para la edad.

### 4.1. Declaración de constructores secundarios

La sintaxis general de un constructor secundario es:

```kotlin
constructor(parameters) {
    // Instrucciones
}
```

Por ejemplo:

```kotlin
class Rectangle {

    var width: Double = 0.0
    var height: Double = 0.0

    constructor(width: Double, height: Double) {
        this.width = width
        this.height = height
    }
}
```

En este caso, la clase no declara un constructor primario explícito, sino que utiliza un constructor secundario para inicializar sus propiedades.

Podemos crear objetos de la siguiente manera:

```kotlin
val rectangle = Rectangle(10.0, 5.0)
```

### 4.2. Sobrecarga de constructores

Una clase puede declarar varios constructores secundarios, siempre que sus listas de parámetros sean diferentes.

```kotlin
class Rectangle {

    var width: Double = 0.0
    var height: Double = 0.0

    constructor(width: Double, height: Double) {
        this.width = width
        this.height = height
    }

    constructor(size: Double) {
        width = size
        height = size
    }
}
```

Podemos crear rectángulos de dos formas diferentes:

```kotlin
val rectangle = Rectangle(10.0, 5.0)
val square = Rectangle(5.0)
```

El compilador determina qué constructor debe ejecutarse atendiendo a los argumentos proporcionados.

### 4.3. Constructores secundarios y parámetros opcionales

En Kotlin, los parámetros de los constructores pueden tener valores predeterminados.

Esto permite ofrecer distintas formas de creación sin necesidad de declarar varios constructores.

```kotlin
class Person(
    val name: String,
    val age: Int = 0
)
```

Podemos crear objetos proporcionando los dos argumentos:

```kotlin
val firstPerson = Person("Ana", 25)
```

O solamente el nombre:

```kotlin
val secondPerson = Person("Luis")
```

En este caso, el constructor primario asignará automáticamente el valor predeterminado `0` a `age`.

Por tanto, antes de crear constructores secundarios, conviene valorar si los parámetros opcionales permiten resolver el problema de forma más sencilla.

---

## 5. Delegación entre constructores

Cuando una clase tiene un constructor primario, todos sus constructores secundarios deben delegar directa o indirectamente en él.

La delegación se realiza mediante la expresión `this(...)`.

### 5.1. Delegación al constructor primario

Veamos un ejemplo:

```kotlin
class Person(val name: String, val age: Int) {

    constructor(name: String) : this(name, 0)
}
```

El constructor secundario recibe un único argumento y delega en el constructor primario, proporcionando el valor que falta.

La expresión:

```kotlin
this(name, 0)
```

invoca al constructor primario de la misma clase.

Por tanto, la inicialización del objeto siempre termina pasando por el constructor primario.

### 5.2. Varios constructores secundarios

También podemos declarar varios constructores secundarios.

```kotlin
class Person(val name: String, val age: Int) {

    constructor(name: String) : this(name, 0)

    constructor() : this("Desconocido", 0)
}
```

En este ejemplo:

- El primer constructor secundario delega directamente en el primario.
- El segundo constructor secundario también delega directamente en el primario.

Podemos utilizar cualquiera de las tres posibilidades:

```kotlin
val firstPerson = Person("Ana", 25)
val secondPerson = Person("Luis")
val thirdPerson = Person()
```

### 5.3. Encadenamiento de constructores secundarios

Un constructor secundario también puede delegar en otro constructor secundario, siempre que la cadena de delegaciones termine llegando al constructor primario.

```kotlin
class Person(val name: String, val age: Int) {

    constructor(name: String) : this(name, 0)

    constructor() : this("Desconocido")
}
```

En este caso, el segundo constructor secundario delega en el primero.

El proceso es el siguiente:

```text
Person()
   |
   v
constructor(name)
   |
   v
Constructor primario
   |
   v
Inicialización del objeto
```

La delegación permite centralizar la inicialización y evitar duplicar código entre constructores.

### 5.4. Delegación obligatoria

Cuando una clase declara un constructor primario, todos los constructores secundarios deben delegar en él, directa o indirectamente.

Por tanto, esta declaración no sería válida:

```kotlin
class Person(val name: String, val age: Int) {

    constructor(name: String) {
        // Error: falta delegar en el constructor primario
    }
}
```

Debemos indicar explícitamente la delegación:

```kotlin
class Person(val name: String, val age: Int) {

    constructor(name: String) : this(name, 0)
}
```

### 5.5. Constructores secundarios sin constructor primario

Una clase también puede tener constructores secundarios sin declarar un constructor primario.

```kotlin
class Person {

    var name: String
    var age: Int

    constructor(name: String, age: Int) {
        this.name = name
        this.age = age
    }

    constructor(name: String) : this(name, 0)
}
```

En este caso no existe un constructor primario al que delegar.

Los constructores secundarios pueden inicializar directamente las propiedades de la clase.

---

## 6. Orden completo de inicialización

Es importante comprender qué ocurre cuando se crea un objeto utilizando un constructor secundario.

Cuando existe un constructor primario, el proceso de inicialización sigue este orden:

1. Se evalúan los argumentos proporcionados al constructor.
2. El constructor secundario delega en el constructor primario, directa o indirectamente.
3. Se inicializan las propiedades declaradas en el cuerpo de la clase y se ejecutan los bloques `init`, respetando su orden de declaración.
4. Se ejecuta el cuerpo del constructor secundario.

Veamos un ejemplo:

```kotlin
class Person(val name: String, val age: Int) {

    val category = initializeCategory()

    init {
        println("Ejecutando el bloque init.")
    }

    constructor(name: String) : this(name, 0) {
        println("Ejecutando el constructor secundario.")
    }

    private fun initializeCategory(): String {
        println("Inicializando category.")
        return "Persona"
    }
}
```

Al crear un objeto utilizando el constructor secundario:

```kotlin
val person = Person("Ana")
```

La salida será:

```text
Inicializando category.
Ejecutando el bloque init.
Ejecutando el constructor secundario.
```

Esto sucede porque el constructor secundario delega primero en el primario.

El proceso de inicialización asociado al constructor primario se completa antes de ejecutar el cuerpo del constructor secundario.

---

## 7. Comparación entre constructores de Java y Kotlin

Los dos lenguajes permiten definir constructores para inicializar objetos, pero presentan diferencias importantes en su sintaxis y organización.

### 7.1. Constructor principal

En Java:

```java
public class Person {

    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
```

En Kotlin:

```kotlin
class Person(
    val name: String,
    val age: Int
)
```

Kotlin permite declarar las propiedades directamente en la cabecera del constructor primario, evitando código repetitivo.

### 7.2. Constructores secundarios

En Java:

```java
public class Person {

    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Person(String name) {
        this(name, 0);
    }
}
```

En Kotlin:

```kotlin
class Person(val name: String, val age: Int) {

    constructor(name: String) : this(name, 0)
}
```

En ambos lenguajes podemos delegar en otro constructor de la misma clase mediante `this(...)`.

Sin embargo, Kotlin exige que los constructores secundarios deleguen en el constructor primario cuando existe.

### 7.3. Diferencias principales

| Característica | Java | Kotlin |
|---|---|---|
| Constructor principal | Dentro del cuerpo de la clase | En la cabecera de la clase |
| Nombre del constructor | Nombre de la clase | `constructor` |
| Propiedades en la cabecera | No | Sí, mediante `val` o `var` |
| Bloques de inicialización | Bloques de instancia | Bloques `init` |
| Constructores secundarios | Sí | Sí |
| Delegación entre constructores | `this(...)` | `this(...)` |
| Valores predeterminados en parámetros | No directamente | Sí |

Una diferencia especialmente importante es que Kotlin permite utilizar valores predeterminados en los parámetros de los constructores. Esto reduce la necesidad de declarar múltiples constructores sobrecargados.

---

## 8. Resumen

- Los constructores permiten crear e inicializar objetos.
- Kotlin dispone de constructores primarios y secundarios.
- El constructor primario se declara en la cabecera de la clase.
- Los parámetros normales del constructor primario no se convierten automáticamente en propiedades.
- Los parámetros declarados con `val` o `var` sí se convierten en propiedades.
- Los bloques `init` permiten ejecutar instrucciones durante la inicialización del objeto.
- Las propiedades y los bloques `init` se inicializan y ejecutan siguiendo su orden de declaración.
- Los constructores secundarios se declaran dentro del cuerpo de la clase mediante la palabra reservada `constructor`.
- Una clase puede declarar varios constructores secundarios.
- Cuando existe un constructor primario, todos los constructores secundarios deben delegar en él, directa o indirectamente.
- La delegación entre constructores se realiza mediante `this(...)`.
- Los constructores secundarios también pueden encadenarse entre sí.
- Los parámetros pueden tener valores predeterminados, lo que permite simplificar la creación de objetos y reducir la necesidad de constructores secundarios.

**Idea fundamental:** el constructor primario define la forma principal de crear un objeto; los bloques `init` permiten controlar su inicialización y los constructores secundarios ofrecen formas alternativas de construirlo.