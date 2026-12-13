# Interfaces en Kotlin

## 1. Introducción a las interfaces

En programación orientada a objetos, una interfaz permite definir un conjunto de propiedades y funciones que una clase debe proporcionar.

Una interfaz establece un **contrato** que indica qué operaciones ofrece un objeto, sin determinar necesariamente cómo se realizan.

Por ejemplo, podemos tener diferentes clases que representen dispositivos capaces de encenderse y apagarse:

- Una televisión.
- Una lámpara.
- Un ordenador.

Aunque sean objetos diferentes y su funcionamiento interno sea distinto, todos pueden compartir las operaciones `turnOn()` y `turnOff()`.

Podemos definir ese comportamiento común mediante una interfaz.

Las interfaces permiten:

- Establecer contratos que deben cumplir diferentes clases.
- Conseguir que clases no relacionadas compartan una misma capacidad.
- Definir comportamientos comunes sin recurrir a la herencia entre clases.
- Favorecer el polimorfismo.
- Reducir el acoplamiento entre componentes.

Una de sus principales ventajas es que una clase puede implementar varias interfaces, aunque solamente puede heredar de una clase.

---

## 2. Declaración de interfaces en Kotlin

Para declarar una interfaz utilizamos la palabra reservada `interface`.

Por ejemplo:

```kotlin
interface Switchable {
    fun turnOn()
    fun turnOff()
}
```

Esta interfaz define dos funciones:

- `turnOn()`: encender el dispositivo.
- `turnOff()`: apagar el dispositivo.

Las funciones están declaradas sin cuerpo, por lo que las clases que implementen esta interfaz tendrán que proporcionar sus propias implementaciones.

A diferencia de las clases, las interfaces:

- No pueden instanciarse directamente.
- No tienen constructores.
- No pueden tener bloques de inicialización `init`.
- No pueden almacenar estado mediante campos de respaldo.
- Pueden declarar propiedades y funciones.
- Pueden proporcionar implementaciones concretas de funciones.

Una interfaz define qué operaciones debe ofrecer un objeto, pero no es responsable de crear ese objeto.

### 2.1. Comparación con Java

La declaración de una interfaz en Java es similar:

```java
public interface Switchable {
    void turnOn();
    void turnOff();
}
```

En Kotlin no necesitamos escribir `public`, porque la visibilidad pública es la predeterminada.

Tampoco necesitamos escribir `abstract` en las funciones de una interfaz que no tienen implementación: son abstractas por defecto.

---

## 3. Implementación de interfaces

Una clase implementa una interfaz utilizando la sintaxis de dos puntos (`:`), igual que cuando hereda de otra clase.

Veamos cómo implementar `Switchable`:

```kotlin
interface Switchable {
    fun turnOn()
    fun turnOff()
}

class Lamp : Switchable {
    override fun turnOn() {
        println("La lámpara se ha encendido")
    }

    override fun turnOff() {
        println("La lámpara se ha apagado")
    }
}
```

La clase `Lamp` implementa la interfaz `Switchable`.

Por tanto, debe proporcionar una implementación de todas sus funciones abstractas.

Para implementar los miembros de una interfaz utilizamos el modificador `override`.

Podemos crear objetos de la clase `Lamp` y utilizar sus operaciones:

```kotlin
fun main() {
    val lamp = Lamp()

    lamp.turnOn()
    lamp.turnOff()
}
```

Salida:

```text
La lámpara se ha encendido
La lámpara se ha apagado
```

### 3.1. Implementación obligatoria

Una clase concreta que implementa una interfaz debe proporcionar una implementación de todos sus miembros abstractos.

El siguiente ejemplo no compila:

```kotlin
interface Switchable {
    fun turnOn()
    fun turnOff()
}

class Lamp : Switchable {
    override fun turnOn() {
        println("La lámpara se ha encendido")
    }
}
```

La clase `Lamp` no ha implementado `turnOff()`.

Podemos solucionar el problema proporcionando su implementación:

```kotlin
class Lamp : Switchable {
    override fun turnOn() {
        println("La lámpara se ha encendido")
    }

    override fun turnOff() {
        println("La lámpara se ha apagado")
    }
}
```

Una clase abstracta que implementa una interfaz puede dejar pendientes algunos de sus miembros abstractos. Las clases concretas derivadas tendrán que implementarlos si siguen sin tener una implementación heredada.

---

## 4. Propiedades en las interfaces

Las interfaces de Kotlin también pueden declarar propiedades.

Por ejemplo:

```kotlin
interface Identifiable {
    val id: String
}
```

La interfaz establece que cualquier clase que la implemente debe proporcionar una propiedad `id` de tipo `String`.

Podemos implementar esta interfaz de diferentes maneras:

```kotlin
class User : Identifiable {
    override val id: String = "USER-001"
}

class Product : Identifiable {
    override val id: String
        get() = "PRODUCT-001"
}
```

En el primer caso, `User` proporciona una propiedad almacenada.

En el segundo caso, `Product` proporciona una propiedad calculada mediante un getter.

La interfaz no determina cómo debe implementarse la propiedad. Solamente establece que debe existir y que debe poder consultarse.

### 4.1. Propiedades `val` y `var`

Una interfaz puede declarar propiedades utilizando `val` o `var`.

```kotlin
interface Person {
    val name: String
    var age: Int
}
```

La clase que implemente esta interfaz deberá proporcionar ambas propiedades:

```kotlin
class Student : Person {
    override val name: String = "Ana"
    override var age: Int = 20
}
```

Es importante recordar que:

- Una propiedad `val` exige un getter.
- Una propiedad `var` exige un getter y un setter.

Por tanto, una propiedad `val` de una interfaz puede implementarse mediante una propiedad `var`, pero una propiedad `var` no puede implementarse mediante una propiedad `val`.

### 4.2. Propiedades calculadas en las interfaces

Una interfaz también puede proporcionar una implementación para una propiedad mediante un getter.

Por ejemplo:

```kotlin
interface Rectangle {
    val width: Double
    val height: Double

    val area: Double
        get() = width * height
}
```

La interfaz establece que las clases que la implementen deben proporcionar `width` y `height`.

Sin embargo, proporciona directamente la implementación de `area`.

Una clase puede implementar la interfaz sin tener que sobrescribir esta última propiedad:

```kotlin
class Room(
    override val width: Double,
    override val height: Double
) : Rectangle
```

Podemos utilizarla de la siguiente manera:

```kotlin
fun main() {
    val room = Room(5.0, 4.0)

    println("Ancho: ${room.width}")
    println("Alto: ${room.height}")
    println("Superficie: ${room.area}")
}
```

Salida:

```text
Ancho: 5.0
Alto: 4.0
Superficie: 20.0
```

### 4.3. Las interfaces no almacenan estado

Una interfaz puede declarar propiedades abstractas y proporcionar getters y setters, pero no puede almacenar directamente sus propios valores mediante campos de respaldo.

Por ejemplo, esto no es válido:

```kotlin
interface Counter {
    var count: Int = 0
}
```

El problema es que la interfaz estaría intentando almacenar un valor propio para `count`.

Podemos declarar la propiedad sin inicializarla:

```kotlin
interface Counter {
    var count: Int
}
```

Y dejar que la clase que implemente la interfaz proporcione el almacenamiento:

```kotlin
class ClickCounter : Counter {
    override var count: Int = 0
}
```

También podemos proporcionar una propiedad calculada mediante un getter:

```kotlin
interface Counter {
    val count: Int
        get() = 0
}
```

En este caso no existe almacenamiento: el getter devuelve directamente un valor.

La diferencia fundamental es que una interfaz puede definir el acceso a una propiedad, pero no mantener directamente el estado de esa propiedad mediante un campo de respaldo.

---

## 5. Funciones abstractas y funciones con implementación

Hasta ahora hemos visto interfaces que declaran funciones sin proporcionar su implementación.

Sin embargo, Kotlin permite que una interfaz incluya funciones con implementación.

Por ejemplo:

```kotlin
interface Switchable {
    fun turnOn()
    fun turnOff()

    fun showStatus() {
        println("Dispositivo preparado")
    }
}
```

En esta interfaz encontramos dos tipos de funciones:

- `turnOn()` y `turnOff()` son funciones abstractas.
- `showStatus()` es una función concreta porque proporciona una implementación.

Una clase que implemente esta interfaz solamente tendrá que proporcionar las funciones abstractas:

```kotlin
class Lamp : Switchable {
    override fun turnOn() {
        println("La lámpara se ha encendido")
    }

    override fun turnOff() {
        println("La lámpara se ha apagado")
    }
}
```

La función `showStatus()` se hereda de la interfaz y puede utilizarse directamente:

```kotlin
fun main() {
    val lamp = Lamp()

    lamp.showStatus()
    lamp.turnOn()
    lamp.turnOff()
}
```

Salida:

```text
Dispositivo preparado
La lámpara se ha encendido
La lámpara se ha apagado
```

### 5.1. Sobrescribir funciones con implementación

Una clase que implementa una interfaz también puede sobrescribir una función que ya tiene una implementación.

```kotlin
interface Switchable {
    fun turnOn()
    fun turnOff()

    fun showStatus() {
        println("Dispositivo preparado")
    }
}

class Lamp : Switchable {
    override fun turnOn() {
        println("La lámpara se ha encendido")
    }

    override fun turnOff() {
        println("La lámpara se ha apagado")
    }

    override fun showStatus() {
        println("La lámpara está lista para funcionar")
    }
}
```

En este caso, `Lamp` proporciona su propia implementación de `showStatus()`.

Por tanto, podemos distinguir dos situaciones:

- Si la clase no sobrescribe la función, utiliza la implementación proporcionada por la interfaz.
- Si la clase la sobrescribe, utiliza su propia implementación.

### 5.2. Comparación con Java

Desde Java 8, las interfaces también pueden declarar métodos `default` con implementación.

Por ejemplo:

```java
public interface Switchable {
    void turnOn();
    void turnOff();

    default void showStatus() {
        System.out.println("Dispositivo preparado");
    }
}
```

En Kotlin no necesitamos utilizar la palabra `default`. Simplemente escribimos el cuerpo de la función.

---

## 6. Implementación de varias interfaces

Una de las características más importantes de las interfaces es que una clase puede implementar varias simultáneamente.

Esto permite combinar diferentes capacidades sin recurrir a la herencia múltiple de clases.

Por ejemplo, podemos definir dos interfaces:

```kotlin
interface Switchable {
    fun turnOn()
    fun turnOff()
}

interface Rechargeable {
    fun charge()
}
```

La primera establece las operaciones necesarias para encender y apagar un dispositivo.

La segunda establece que el dispositivo puede recargarse.

Ahora podemos crear una clase que implemente ambas interfaces:

```kotlin
class Smartphone : Switchable, Rechargeable {
    override fun turnOn() {
        println("El móvil se ha encendido")
    }

    override fun turnOff() {
        println("El móvil se ha apagado")
    }

    override fun charge() {
        println("El móvil se está cargando")
    }
}
```

La sintaxis permite indicar varias interfaces separadas por comas.

Podemos utilizar el objeto de la siguiente manera:

```kotlin
fun main() {
    val smartphone = Smartphone()

    smartphone.turnOn()
    smartphone.charge()
    smartphone.turnOff()
}
```

Salida:

```text
El móvil se ha encendido
El móvil se está cargando
El móvil se ha apagado
```

### 6.1. Heredar de una clase e implementar varias interfaces

Una clase también puede heredar de una clase e implementar varias interfaces simultáneamente.

Por ejemplo:

```kotlin
open class Device(
    val brand: String
) {
    fun showBrand() {
        println("Marca: $brand")
    }
}

interface Switchable {
    fun turnOn()
    fun turnOff()
}

interface Rechargeable {
    fun charge()
}

class Smartphone(brand: String) :
    Device(brand), Switchable, Rechargeable {

    override fun turnOn() {
        println("El móvil se ha encendido")
    }

    override fun turnOff() {
        println("El móvil se ha apagado")
    }

    override fun charge() {
        println("El móvil se está cargando")
    }
}
```

En Kotlin, la clase base se indica primero y, a continuación, las interfaces.

En este ejemplo, `Smartphone`:

- Hereda de `Device`.
- Implementa `Switchable`.
- Implementa `Rechargeable`.

De esta manera, podemos combinar una relación de herencia con diferentes contratos.

---

## 7. Conflictos entre implementaciones de interfaces

Cuando una clase implementa varias interfaces, puede ocurrir que dos o más de ellas proporcionen una implementación para una función con la misma firma.

En ese caso, el compilador necesita que indiquemos qué implementación queremos utilizar.

Veamos un ejemplo:

```kotlin
interface Camera {
    fun start() {
        println("La cámara se ha iniciado")
    }
}

interface MusicPlayer {
    fun start() {
        println("El reproductor de música se ha iniciado")
    }
}
```

Ambas interfaces proporcionan una implementación de `start()`.

Ahora imaginemos una clase que implementa las dos:

```kotlin
class Smartphone : Camera, MusicPlayer
```

Esta declaración produce un error porque Kotlin no puede decidir qué implementación de `start()` debe utilizar.

Tenemos que sobrescribir la función:

```kotlin
class Smartphone : Camera, MusicPlayer {
    override fun start() {
        println("El dispositivo se ha iniciado")
    }
}
```

Ahora `Smartphone` proporciona su propia implementación y desaparece el conflicto.

### 7.1. Elegir una implementación concreta mediante `super`

También podemos reutilizar una de las implementaciones proporcionadas por las interfaces.

Para ello utilizamos la sintaxis:

```kotlin
super<NombreInterfaz>.nombreFuncion()
```

Por ejemplo:

```kotlin
interface Camera {
    fun start() {
        println("La cámara se ha iniciado")
    }
}

interface MusicPlayer {
    fun start() {
        println("El reproductor de música se ha iniciado")
    }
}

class Smartphone : Camera, MusicPlayer {
    override fun start() {
        super<Camera>.start()
        super<MusicPlayer>.start()

        println("El dispositivo está preparado")
    }
}
```

En este caso, la clase `Smartphone` llama explícitamente a las implementaciones de ambas interfaces.

Podemos comprobarlo:

```kotlin
fun main() {
    val smartphone = Smartphone()

    smartphone.start()
}
```

Salida:

```text
La cámara se ha iniciado
El reproductor de música se ha iniciado
El dispositivo está preparado
```

La sintaxis `super<Camera>` indica que queremos acceder a la implementación heredada de la interfaz `Camera`.

De esta manera, podemos resolver los conflictos y reutilizar las implementaciones que nos interesen.

---

## 8. Interfaces como tipos

Una interfaz también puede utilizarse como tipo de una variable, un parámetro o el tipo de retorno de una función.

Esto permite trabajar con objetos diferentes mediante un contrato común.

Por ejemplo, podemos definir una interfaz que represente dispositivos capaces de reproducir contenido:

```kotlin
interface Playable {
    fun play()
    fun pause()
}
```

Ahora creamos dos clases que implementan esa interfaz:

```kotlin
class MusicPlayer : Playable {
    override fun play() {
        println("Reproduciendo música")
    }

    override fun pause() {
        println("Música en pausa")
    }
}

class VideoPlayer : Playable {
    override fun play() {
        println("Reproduciendo vídeo")
    }

    override fun pause() {
        println("Vídeo en pausa")
    }
}
```

Aunque son clases diferentes, ambas pueden tratarse como objetos `Playable`.

```kotlin
fun main() {
    val musicPlayer: Playable = MusicPlayer()
    val videoPlayer: Playable = VideoPlayer()

    musicPlayer.play()
    videoPlayer.play()
}
```

Salida:

```text
Reproduciendo música
Reproduciendo vídeo
```

Observa que las variables están declaradas utilizando el tipo de la interfaz, pero contienen referencias a objetos de clases concretas.

Esto permite escribir código que no dependa de una implementación específica.

### 8.1. Interfaces como parámetros de funciones

Podemos aprovechar esta característica para crear funciones que trabajen con cualquier objeto que implemente una interfaz.

```kotlin
interface Playable {
    fun play()
    fun pause()
}

fun startPlayback(playable: Playable) {
    playable.play()
}
```

La función `startPlayback()` no necesita conocer la clase concreta del objeto recibido.

Podemos pasarle cualquier objeto que implemente `Playable`:

```kotlin
fun main() {
    val musicPlayer = MusicPlayer()
    val videoPlayer = VideoPlayer()

    startPlayback(musicPlayer)
    startPlayback(videoPlayer)
}
```

Esta técnica permite reducir el acoplamiento y favorece la reutilización del código.

### 8.2. Interfaces y polimorfismo

Cuando utilizamos una interfaz como tipo de referencia, podemos trabajar con objetos de diferentes clases mediante una misma abstracción.

Cada objeto ejecutará la implementación que le corresponda.

Por ejemplo:

```kotlin
interface Drawable {
    fun draw()
}

class Circle : Drawable {
    override fun draw() {
        println("Dibujando un círculo")
    }
}

class Rectangle : Drawable {
    override fun draw() {
        println("Dibujando un rectángulo")
    }
}

fun render(drawable: Drawable) {
    drawable.draw()
}
```

Podemos utilizar la misma función con objetos de diferentes clases:

```kotlin
fun main() {
    val circle = Circle()
    val rectangle = Rectangle()

    render(circle)
    render(rectangle)
}
```

Salida:

```text
Dibujando un círculo
Dibujando un rectángulo
```

Este comportamiento es un ejemplo de **polimorfismo**.

La función `render()` trabaja con el contrato `Drawable`, mientras que la implementación concreta depende del objeto recibido.

Estudiaremos el polimorfismo con mayor profundidad en el siguiente apartado del temario.

---

## 9. Interfaces frente a clases abstractas

Las clases abstractas y las interfaces tienen algunas características en común:

- No pueden instanciarse directamente.
- Pueden declarar funciones abstractas.
- Pueden proporcionar implementaciones concretas.
- Pueden declarar propiedades abstractas.
- Pueden utilizarse como tipos de referencia.
- Permiten trabajar con polimorfismo.

Sin embargo, también presentan diferencias importantes.

### 9.1. Diferencias principales

| Característica | Clase abstracta | Interfaz |
|---|---|---|
| Puede instanciarse | No | No |
| Tiene constructor | Sí | No |
| Puede tener propiedades con estado almacenado | Sí | No |
| Puede declarar propiedades abstractas | Sí | Sí |
| Puede declarar funciones abstractas | Sí | Sí |
| Puede proporcionar funciones concretas | Sí | Sí |
| Puede tener bloques `init` | Sí | No |
| Una clase puede heredar varias | No | Sí, puede implementar varias |

### 9.2. ¿Cuándo utilizar una clase abstracta?

Utilizaremos una clase abstracta cuando queramos representar una base común para una familia de clases relacionadas.

Por ejemplo, podemos definir una clase abstracta `Animal`:

```kotlin
abstract class Animal(
    val name: String
) {
    abstract fun makeSound()

    fun sleep() {
        println("$name está durmiendo")
    }
}
```

Las clases derivadas heredarán la propiedad `name` y la función `sleep()`, pero tendrán que proporcionar su propio comportamiento para `makeSound()`.

La clase abstracta puede mantener estado y proporcionar una implementación común.

### 9.3. ¿Cuándo utilizar una interfaz?

Utilizaremos una interfaz cuando queramos establecer un contrato o una capacidad que puedan compartir clases diferentes.

Por ejemplo:

```kotlin
interface Printable {
    fun print()
}
```

Podemos hacer que clases que no tienen ninguna relación de herencia implementen esa capacidad:

```kotlin
class Invoice : Printable {
    override fun print() {
        println("Imprimiendo factura")
    }
}

class Report : Printable {
    override fun print() {
        println("Imprimiendo informe")
    }
}
```

Tanto `Invoice` como `Report` pueden imprimirse, aunque no necesitan pertenecer a la misma familia de clases.

### 9.4. ¿Se pueden combinar?

Sí. Una clase puede heredar de una clase abstracta e implementar una o varias interfaces.

Por ejemplo:

```kotlin
abstract class Document(
    val title: String
) {
    abstract fun getContent(): String
}

interface Printable {
    fun print()
}

class Invoice(title: String) :
    Document(title), Printable {

    override fun getContent(): String {
        return "Contenido de la factura"
    }

    override fun print() {
        println(getContent())
    }
}
```

En este ejemplo:

- `Document` proporciona la base común y el estado del documento.
- `Printable` establece el contrato de impresión.
- `Invoice` hereda de `Document` e implementa `Printable`.

Esta combinación permite aprovechar las ventajas de ambos mecanismos.

---

## 10. Interoperabilidad con interfaces Java

Kotlin está diseñado para interoperar con Java, por lo que podemos utilizar interfaces declaradas en Java e implementar interfaces Kotlin desde código Java.

### 10.1. Implementar una interfaz Java desde Kotlin

Imaginemos que tenemos una interfaz Java:

```java
public interface Printable {
    void print();
    void cancel();
}
```

Podemos implementar esta interfaz desde Kotlin:

```kotlin
class Invoice : Printable {
    override fun print() {
        println("Imprimiendo factura")
    }

    override fun cancel() {
        println("Cancelando factura")
    }
}
```

La implementación es prácticamente idéntica a la de una interfaz declarada en Kotlin.

### 10.2. Diferencias entre las interfaces Java y Kotlin

Las interfaces de Java han evolucionado con el tiempo y actualmente permiten declarar métodos abstractos, métodos `default` y métodos `static`.

Kotlin también permite proporcionar implementaciones concretas en interfaces, aunque la sintaxis es diferente.

Por ejemplo, en Java:

```java
public interface Printable {
    void print();

    default void showStatus() {
        System.out.println("Documento preparado");
    }
}
```

En Kotlin:

```kotlin
interface Printable {
    fun print()

    fun showStatus() {
        println("Documento preparado")
    }
}
```

En Kotlin no utilizamos la palabra `default`.

### 10.3. Utilizar interfaces Kotlin desde Java

Las interfaces Kotlin también pueden ser implementadas desde clases Java.

Por ejemplo, dada esta interfaz Kotlin:

```kotlin
interface Printable {
    fun print()
}
```

Podemos implementarla desde Java:

```java
public class Invoice implements Printable {

    @Override
    public void print() {
        System.out.println("Imprimiendo factura");
    }
}
```

La interoperabilidad permite combinar código Kotlin y Java dentro de un mismo proyecto.

---

## 11. Resumen

En este tema hemos estudiado las interfaces en Kotlin y su utilización dentro de la programación orientada a objetos.

Los conceptos fundamentales son:

- **Interfaz:** establece un contrato que deben cumplir las clases que la implementan.
- **`interface`:** palabra reservada para declarar interfaces.
- **`override`:** permite proporcionar la implementación de los miembros de una interfaz.
- **Propiedades:** las interfaces pueden declarar propiedades abstractas y propiedades con getters o setters implementados, pero no pueden almacenar estado propio mediante campos de respaldo.
- **Funciones concretas:** las interfaces pueden proporcionar implementaciones que las clases pueden heredar o sobrescribir.
- **Implementación múltiple:** una clase puede implementar varias interfaces simultáneamente.
- **Conflictos:** cuando varias interfaces proporcionan implementaciones para una misma función, podemos resolver el conflicto mediante una sobrescritura y utilizar `super<NombreInterfaz>` para acceder a las implementaciones originales.
- **Interfaces como tipos:** permiten trabajar con diferentes objetos mediante un contrato común.
- **Polimorfismo:** una referencia de tipo interfaz puede apuntar a objetos de diferentes clases que implementen dicha interfaz.
- **Interoperabilidad:** Kotlin permite utilizar interfaces Java e implementar interfaces Kotlin desde Java.

Las interfaces son una herramienta fundamental para diseñar aplicaciones flexibles y con bajo acoplamiento.

Permiten separar lo que un objeto ofrece de cómo realiza internamente sus operaciones, facilitando la reutilización, la extensibilidad y el mantenimiento del código.

En el siguiente apartado estudiaremos el **polimorfismo y la conversión de tipos en Kotlin**, profundizando en cómo podemos trabajar con objetos de diferentes clases a través de un mismo tipo.