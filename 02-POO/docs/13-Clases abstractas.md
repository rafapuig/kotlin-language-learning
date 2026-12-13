# Clases abstractas en Kotlin

## 1. Introducción a las clases abstractas

En programación orientada a objetos, una clase puede representar un concepto general del que derivan otras clases más específicas.

Por ejemplo, podemos tener una clase `Animal` de la que deriven clases como `Dog`, `Cat` o `Bird`.

Sin embargo, puede que no tenga sentido crear directamente objetos de la clase `Animal`, porque representa un concepto demasiado general. Además, podemos querer establecer determinadas operaciones que todas las clases derivadas deban implementar, aunque cada una tenga un comportamiento diferente.

Para resolver este tipo de situaciones podemos utilizar **clases abstractas**.

Una clase abstracta es una clase que sirve como base para otras clases, pero que no puede instanciarse directamente.

Las clases abstractas permiten:

- Definir propiedades y funciones comunes a varias clases.
- Establecer características que deben implementar las clases derivadas.
- Proporcionar implementaciones compartidas.
- Definir una estructura común para una familia de clases relacionadas.

En Kotlin, las clases abstractas se declaran mediante el modificador `abstract`.

---

## 2. Declaración de clases abstractas

Para declarar una clase abstracta utilizamos la palabra reservada `abstract`.

```kotlin
abstract class Animal {
    val name: String = "Animal"

    fun sleep() {
        println("$name está durmiendo")
    }
}
```

La clase `Animal` es abstracta y no podemos crear objetos directamente a partir de ella.

El siguiente código no compila:

```kotlin
fun main() {
    val animal = Animal()
}
```

El compilador impide instanciar una clase abstracta.

Sin embargo, podemos utilizarla como clase base para otras clases:

```kotlin
abstract class Animal {
    val name: String = "Animal"

    fun sleep() {
        println("$name está durmiendo")
    }
}

class Dog : Animal()
```

Ahora podemos crear objetos de la clase derivada:

```kotlin
fun main() {
    val dog = Dog()

    dog.sleep()
}
```

Aunque `Dog` no declara directamente la función `sleep()`, la hereda de `Animal`.

### 2.1. Las clases abstractas son abiertas

En Kotlin, una clase abstracta puede heredarse sin necesidad de utilizar el modificador `open`.

Esto se debe a que una clase abstracta está concebida para servir como clase base.

Por tanto, no necesitamos escribir:

```kotlin
abstract open class Animal
```

La declaración correcta es simplemente:

```kotlin
abstract class Animal
```

---

## 3. Funciones abstractas

Una clase abstracta puede declarar funciones sin proporcionar una implementación.

Estas funciones se denominan **funciones abstractas**.

Una función abstracta establece que las clases derivadas deben proporcionar su implementación.

Por ejemplo:

```kotlin
abstract class Animal {
    abstract fun makeSound()
}
```

La función `makeSound()`:

- No tiene cuerpo.
- Se declara mediante el modificador `abstract`.
- Debe implementarse en las clases derivadas concretas.

Podemos definir diferentes tipos de animales:

```kotlin
abstract class Animal {
    abstract fun makeSound()
}

class Dog : Animal() {
    override fun makeSound() {
        println("Guau")
    }
}

class Cat : Animal() {
    override fun makeSound() {
        println("Miau")
    }
}
```

Cada clase derivada proporciona su propia implementación.

```kotlin
fun main() {
    val dog = Dog()
    val cat = Cat()

    dog.makeSound()
    cat.makeSound()
}
```

Salida:

```text
Guau
Miau
```

### 3.1. Implementación obligatoria

Una clase derivada concreta debe implementar todos los miembros abstractos heredados que todavía no hayan sido implementados.

Por ejemplo, el siguiente código no compila:

```kotlin
abstract class Animal {
    abstract fun makeSound()
}

class Dog : Animal()
```

La clase `Dog` no implementa la función abstracta `makeSound()`.

Podemos solucionar el problema proporcionando su implementación:

```kotlin
class Dog : Animal() {
    override fun makeSound() {
        println("Guau")
    }
}
```

### 3.2. Clases derivadas también abstractas

Una clase abstracta puede heredar de otra clase abstracta sin implementar todos sus miembros abstractos.

La obligación de implementarlos se transmite a las siguientes clases derivadas.

```kotlin
abstract class Animal {
    abstract fun makeSound()
}

abstract class Mammal : Animal()

class Dog : Mammal() {
    override fun makeSound() {
        println("Guau")
    }
}
```

`Mammal` sigue siendo abstracta, por lo que puede dejar pendiente la implementación de `makeSound()`.

La clase concreta `Dog` proporciona finalmente la implementación.

---

## 4. Propiedades abstractas

Las clases abstractas también pueden declarar propiedades abstractas.

Una propiedad abstracta establece que las clases derivadas deben proporcionar una implementación de esa propiedad.

Por ejemplo:

```kotlin
abstract class Animal {
    abstract val species: String
}
```

La propiedad `species` no tiene un valor ni una implementación de getter en la clase abstracta.

Las clases derivadas deben sobrescribirla:

```kotlin
abstract class Animal {
    abstract val species: String
}

class Dog : Animal() {
    override val species: String = "Perro"
}

class Cat : Animal() {
    override val species: String = "Gato"
}
```

Podemos acceder a la propiedad desde los objetos:

```kotlin
fun main() {
    val dog = Dog()
    val cat = Cat()

    println(dog.species)
    println(cat.species)
}
```

Salida:

```text
Perro
Gato
```

### 4.1. Propiedades abstractas `val` y `var`

Una propiedad abstracta puede declararse como `val` o `var`.

```kotlin
abstract class User {
    abstract val name: String
    abstract var age: Int
}
```

Las clases derivadas deben proporcionar implementaciones compatibles:

```kotlin
class Student : User() {
    override val name: String = "Ana"
    override var age: Int = 20
}
```

Una propiedad `val` abstracta puede sobrescribirse mediante una propiedad `var`, porque esta última proporciona también un getter.

Sin embargo, una propiedad `var` abstracta no puede sobrescribirse mediante una propiedad `val`, ya que se perdería el setter exigido por la clase base.

---

## 5. Miembros abstractos y miembros concretos

Una de las características más importantes de las clases abstractas es que pueden combinar miembros abstractos y miembros que sí tienen implementación.

Esto permite establecer una estructura común y, al mismo tiempo, dejar determinados comportamientos a cargo de las clases derivadas.

Por ejemplo:

```kotlin
abstract class Animal(
    val name: String
) {
    abstract fun makeSound()

    fun sleep() {
        println("$name está durmiendo")
    }

    fun showName() {
        println("Nombre: $name")
    }
}
```

La clase `Animal` contiene:

- Una propiedad concreta: `name`.
- Una función abstracta: `makeSound()`.
- Una función concreta: `sleep()`.
- Otra función concreta: `showName()`.

Las clases derivadas deben implementar `makeSound()`, pero heredan las implementaciones de las demás funciones.

```kotlin
class Dog(name: String) : Animal(name) {
    override fun makeSound() {
        println("$name dice: Guau")
    }
}

class Cat(name: String) : Animal(name) {
    override fun makeSound() {
        println("$name dice: Miau")
    }
}
```

Podemos utilizar ambas clases:

```kotlin
fun main() {
    val dog = Dog("Bobby")
    val cat = Cat("Mimi")

    dog.showName()
    dog.makeSound()
    dog.sleep()

    println()

    cat.showName()
    cat.makeSound()
    cat.sleep()
}
```

Salida:

```text
Nombre: Bobby
Bobby dice: Guau
Bobby está durmiendo

Nombre: Mimi
Mimi dice: Miau
Mimi está durmiendo
```

La clase abstracta permite compartir el código común sin obligar a que todas las clases derivadas tengan exactamente el mismo comportamiento.

---

## 6. Constructores e inicialización de clases abstractas

Aunque una clase abstracta no puede instanciarse directamente, puede tener constructores.

Estos constructores se utilizan cuando se crean objetos de las clases derivadas.

Por ejemplo:

```kotlin
abstract class Person(
    val name: String,
    val age: Int
) {
    init {
        println("Inicializando persona: $name")
    }
}

class Student(
    name: String,
    age: Int,
    val course: String
) : Person(name, age)
```

Podemos crear un objeto `Student`:

```kotlin
fun main() {
    val student = Student("Ana", 20, "DAM")

    println(student.name)
    println(student.age)
    println(student.course)
}
```

Salida:

```text
Inicializando persona: Ana
Ana
20
DAM
```

El constructor de `Person` se ejecuta durante la creación del objeto `Student`.

Por tanto, las clases abstractas pueden:

- Declarar constructores primarios.
- Declarar constructores secundarios.
- Tener propiedades inicializadas.
- Contener bloques `init`.
- Participar en el proceso de inicialización de las clases derivadas.

La diferencia es que sus constructores no se utilizan para crear directamente objetos de la propia clase abstracta, sino como parte de la inicialización de las clases derivadas.

---

## 7. Utilizar `super` en clases abstractas

Las clases derivadas pueden utilizar `super` para acceder a las implementaciones concretas de su clase abstracta.

Por ejemplo:

```kotlin
abstract class Animal(
    val name: String
) {
    fun showName() {
        println("Nombre: $name")
    }

    abstract fun makeSound()
}

class Dog(name: String) : Animal(name) {
    override fun makeSound() {
        super.showName()
        println("Sonido: Guau")
    }
}
```

En este ejemplo, `Dog` utiliza `super.showName()` para ejecutar la implementación heredada de `Animal`.

También podemos utilizar `super` cuando sobrescribimos una función concreta.

```kotlin
abstract class Animal {
    open fun move() {
        println("El animal se está moviendo")
    }
}

class Bird : Animal() {
    override fun move() {
        super.move()
        println("El pájaro mueve sus alas")
    }
}
```

La llamada a `super.move()` ejecuta primero la implementación de la clase abstracta y después se ejecuta el código adicional de `Bird`.

Una función abstracta, por el contrario, no tiene implementación a la que podamos llamar mediante `super`.

---

## 8. Clases abstractas frente a clases abiertas

Es importante distinguir entre una clase abstracta y una clase abierta.

Ambas permiten la herencia, pero tienen finalidades diferentes.

### 8.1. Clase abierta (`open`)

Una clase abierta puede instanciarse directamente y también puede utilizarse como clase base.

```kotlin
open class Vehicle {
    fun start() {
        println("El vehículo ha arrancado")
    }
}
```

Podemos crear objetos directamente:

```kotlin
val vehicle = Vehicle()
```

La clase `Vehicle` proporciona una implementación completa y puede utilizarse sin necesidad de crear una subclase.

### 8.2. Clase abstracta (`abstract`)

Una clase abstracta no puede instanciarse directamente.

Se utiliza como base para otras clases y puede contener miembros que todavía no tienen implementación.

```kotlin
abstract class Vehicle {
    abstract fun start()
}
```

Una clase derivada concreta debe implementar la función abstracta:

```kotlin
class Car : Vehicle() {
    override fun start() {
        println("El coche ha arrancado")
    }
}
```

No podemos crear directamente un objeto `Vehicle`, pero sí un objeto `Car`.

### 8.3. Comparación

| Característica | Clase `open` | Clase `abstract` |
|---|---|---|
| Puede instanciarse | Sí | No |
| Permite herencia | Sí | Sí |
| Puede tener propiedades concretas | Sí | Sí |
| Puede tener funciones concretas | Sí | Sí |
| Puede declarar funciones abstractas | No | Sí |
| Puede declarar propiedades abstractas | No | Sí |

Una clase abierta representa una clase completa que permite especialización.

Una clase abstracta representa una base incompleta o general que debe especializarse antes de poder crear objetos.

**Importante:** una clase abstracta puede tener todos sus miembros implementados. Sigue siendo abstracta porque no permite instanciarse directamente.

---

## 9. Clases abstractas frente a interfaces

Las clases abstractas y las interfaces permiten definir contratos y establecer comportamientos comunes para otras clases.

Sin embargo, existen diferencias importantes entre ambas.

Las clases abstractas representan normalmente una base común de la que derivan clases relacionadas.

Las interfaces permiten definir capacidades o contratos que pueden implementar clases que no necesariamente pertenecen a la misma familia de herencia.

En Kotlin podemos resumir algunas diferencias:

| Característica | Clase abstracta | Interfaz |
|---|---|---|
| Puede instanciarse directamente | No | No |
| Puede tener constructor | Sí | No |
| Puede tener propiedades con estado almacenado | Sí | No |
| Puede declarar propiedades abstractas | Sí | Sí |
| Puede declarar funciones abstractas | Sí | Sí |
| Puede proporcionar implementaciones concretas | Sí | Sí |
| Una clase puede heredar varias | No | Sí, puede implementar varias |
| Puede tener bloques `init` | Sí | No |

En una clase abstracta podemos almacenar estado mediante propiedades respaldadas por campos:

```kotlin
abstract class Animal(
    val name: String
) {
    var energy: Int = 100
}
```

En una interfaz podemos declarar propiedades, pero no almacenar directamente su estado mediante campos de respaldo.

Por ejemplo:

```kotlin
interface Identifiable {
    val id: String
}
```

Las clases que implementen esta interfaz tendrán que proporcionar la propiedad `id`, salvo que exista una implementación mediante un getter.

También podemos proporcionar implementaciones concretas en una interfaz:

```kotlin
interface Identifiable {
    val id: String

    fun showId() {
        println("Identificador: $id")
    }
}
```

En el siguiente apartado estudiaremos las interfaces en Kotlin con mayor profundidad.

---

## 10. Resumen

En este tema hemos estudiado las clases abstractas en Kotlin.

Los conceptos fundamentales son:

- **Clase abstracta:** clase que no puede instanciarse directamente y que sirve como base para otras clases.
- **`abstract`:** modificador que permite declarar clases y miembros abstractos.
- **Función abstracta:** función declarada sin implementación que debe implementarse en una clase derivada concreta.
- **Propiedad abstracta:** propiedad que establece un requisito que deben satisfacer las clases derivadas.
- **Miembros concretos:** propiedades y funciones que sí proporcionan una implementación y que pueden heredarse.
- **Constructores:** las clases abstractas pueden tener constructores que participan en la inicialización de las clases derivadas.
- **`super`:** permite acceder a las implementaciones concretas heredadas.
- **Diferencia entre `open` y `abstract`:** ambas permiten la herencia, pero una clase abierta puede instanciarse y una abstracta no.

Las clases abstractas permiten definir una estructura común para una familia de clases, compartir implementaciones y establecer comportamientos que las clases derivadas deben proporcionar.

En el siguiente apartado estudiaremos las **interfaces en Kotlin**, otro mecanismo fundamental para definir contratos y organizar la colaboración entre clases.