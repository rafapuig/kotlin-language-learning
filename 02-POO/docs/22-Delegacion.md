# Delegación en Kotlin y patrones de diseño

## 1. Introducción a la delegación

En programación orientada a objetos, la delegación es un mecanismo mediante el cual un objeto transfiere a otro objeto la responsabilidad de realizar determinadas operaciones.

En lugar de implementar directamente un comportamiento, una clase puede utilizar otro objeto que ya proporciona ese comportamiento.

La delegación está estrechamente relacionada con la composición, ya que un objeto contiene una referencia a otro y utiliza sus capacidades.

Por ejemplo, imaginemos una clase `Printer` que necesita imprimir documentos.

Podríamos implementar directamente toda la funcionalidad de impresión:

```kotlin
class Printer {
    fun printDocument(document: String) {
        println("Imprimiendo documento: $document")
    }
}
```

Pero también podríamos delegar esa responsabilidad en otro objeto:

```kotlin
class PrintEngine {
    fun printDocument(document: String) {
        println("Imprimiendo documento: $document")
    }
}

class Printer(
    private val engine: PrintEngine
) {
    fun printDocument(document: String) {
        engine.printDocument(document)
    }
}
```

En este segundo caso, `Printer` no implementa directamente la impresión. Delega esa operación en el objeto `PrintEngine`.

La delegación permite:

- Reutilizar comportamientos existentes.
- Separar responsabilidades.
- Reducir el acoplamiento entre clases.
- Sustituir fácilmente las implementaciones utilizadas.
- Añadir comportamientos sin modificar las clases originales.

Kotlin incorpora mecanismos específicos para facilitar la delegación, especialmente mediante la palabra reservada `by`.

## 2. Delegación de interfaces mediante `by`

Una de las características más interesantes de Kotlin es que permite delegar automáticamente la implementación de una interfaz en otro objeto.

Para comprender su utilidad, primero vamos a ver cómo implementaríamos esta solución manualmente.

### 2.1. Implementación manual de una interfaz

Imaginemos que tenemos una interfaz `Printer`:

```kotlin
interface Printer {
    fun printDocument(document: String)

    fun printStatus()
}
```

Una clase que implemente esta interfaz debe proporcionar una implementación de sus funciones:

```kotlin
class BasicPrinter : Printer {
    override fun printDocument(document: String) {
        println("Imprimiendo documento: $document")
    }

    override fun printStatus() {
        println("Impresora preparada")
    }
}
```

Ahora imaginemos que queremos crear otra clase que implemente `Printer`, pero que delegue el trabajo en un objeto `BasicPrinter`.

Podríamos hacerlo así:

```kotlin
class OfficePrinter(
    private val printer: Printer
) : Printer {

    override fun printDocument(document: String) {
        printer.printDocument(document)
    }

    override fun printStatus() {
        printer.printStatus()
    }
}
```

La clase `OfficePrinter` implementa todos los métodos de la interfaz, pero realmente no hace nada con ellos: simplemente los reenvía al objeto recibido.

Esto puede resultar bastante repetitivo cuando una interfaz contiene muchos métodos.

### 2.2. Delegación automática con `by`

Kotlin permite simplificar esta implementación utilizando `by`.

```kotlin
class OfficePrinter(
    printer: Printer
) : Printer by printer
```

Esta declaración indica que `OfficePrinter` implementa `Printer`, pero delega automáticamente sus implementaciones en el objeto `printer`.

Ya no necesitamos escribir manualmente todos los métodos que simplemente reenvían las llamadas.

Podemos utilizarlo así:

```kotlin
fun main() {
    val basicPrinter = BasicPrinter()

    val officePrinter = OfficePrinter(basicPrinter)

    officePrinter.printDocument("Informe anual")
    officePrinter.printStatus()
}
```

Salida:

```text
Imprimiendo documento: Informe anual
Impresora preparada
```

La clase `OfficePrinter` ofrece la misma interfaz que `BasicPrinter`, pero utiliza internamente el objeto recibido para ejecutar las operaciones.

### 2.3. Personalizar algunos métodos

La delegación automática no impide que la clase delegante proporcione sus propias implementaciones.

Podemos sobrescribir aquellos métodos cuyo comportamiento queramos modificar.

Por ejemplo:

```kotlin
class OfficePrinter(
    private val printer: Printer
) : Printer by printer {

    override fun printDocument(document: String) {
        println("Preparando documento...")
        printer.printDocument(document)
        println("Documento enviado")
    }
}
```

En este caso:

- `printDocument()` tiene una implementación propia.
- `printStatus()` sigue delegándose automáticamente.

Podemos comprobarlo:

```kotlin
fun main() {
    val printer = BasicPrinter()
    val officePrinter = OfficePrinter(printer)

    officePrinter.printDocument("Informe anual")
    officePrinter.printStatus()
}
```

Salida:

```text
Preparando documento...
Imprimiendo documento: Informe anual
Documento enviado
Impresora preparada
```

Es importante entender que la implementación delegada no se ejecuta cuando existe una sobrescritura en la clase delegante.

### 2.4. Delegación mediante una dependencia

El objeto utilizado como delegado puede recibirse mediante el constructor.

Por ejemplo:

```kotlin
class OfficePrinter(
    printer: Printer
) : Printer by printer
```

De esta forma, podemos utilizar diferentes implementaciones de `Printer`:

```kotlin
class LaserPrinter : Printer {
    override fun printDocument(document: String) {
        println("Impresión láser: $document")
    }

    override fun printStatus() {
        println("Impresora láser preparada")
    }
}

class InkjetPrinter : Printer {
    override fun printDocument(document: String) {
        println("Impresión de inyección de tinta: $document")
    }

    override fun printStatus() {
        println("Impresora de tinta preparada")
    }
}
```

Podemos crear diferentes impresoras de oficina:

```kotlin
fun main() {
    val laserPrinter = OfficePrinter(LaserPrinter())
    val inkjetPrinter = OfficePrinter(InkjetPrinter())

    laserPrinter.printDocument("Contrato")
    inkjetPrinter.printDocument("Fotografía")
}
```

Salida:

```text
Impresión láser: Contrato
Impresión de inyección de tinta: Fotografía
```

La clase `OfficePrinter` no necesita conocer los detalles de las implementaciones concretas.

Solo necesita que el objeto recibido implemente la interfaz `Printer`.

### 2.5. Qué hace realmente Kotlin

La delegación mediante `by` es una facilidad del compilador.

Kotlin genera automáticamente las implementaciones necesarias para reenviar las llamadas al objeto delegado.

Conceptualmente, esta declaración:

```kotlin
class OfficePrinter(
    private val printer: Printer
) : Printer by printer
```

equivale a escribir manualmente algo parecido a:

```kotlin
class OfficePrinter(
    private val printer: Printer
) : Printer {

    override fun printDocument(document: String) {
        printer.printDocument(document)
    }

    override fun printStatus() {
        printer.printStatus()
    }
}
```

No se trata de herencia de implementación entre clases, sino de delegación de las operaciones de una interfaz a un objeto.

Además, la delegación no implica que las llamadas a los métodos sobrescritos de `OfficePrinter` se redirijan automáticamente al delegado. El comportamiento de cada llamada depende de la implementación efectiva del método.

## 3. Patrones de diseño relacionados con la delegación

La delegación permite implementar de forma natural diferentes patrones de diseño.

Algunos de ellos se basan en envolver objetos, controlar el acceso a otros objetos o sustituir comportamientos mediante composición.

Vamos a estudiar tres patrones especialmente relacionados con este mecanismo.

## 4. Patrón Decorator (Decorador)

### 4.1. Introducción

El patrón Decorator permite añadir responsabilidades o comportamientos a un objeto sin modificar su clase original.

Para ello, creamos otro objeto que implementa la misma interfaz y contiene una referencia al objeto que queremos decorar.

El decorador recibe las llamadas y puede:

- Ejecutar operaciones adicionales antes de delegar.
- Delegar la operación en el objeto original.
- Ejecutar operaciones adicionales después de delegar.
- Modificar el resultado de la operación, cuando corresponda.

La idea fundamental es envolver un objeto para ampliar su comportamiento.

### 4.2. Ejemplo: sistema de notificaciones

Imaginemos que tenemos una aplicación que envía notificaciones.

Definimos una interfaz:

```kotlin
interface Notifier {
    fun send(message: String)
}
```

Creamos una implementación básica:

```kotlin
class EmailNotifier : Notifier {
    override fun send(message: String) {
        println("Enviando correo: $message")
    }
}
```

Ahora queremos añadir funcionalidades sin modificar `EmailNotifier`.

Por ejemplo:

- Registrar las notificaciones enviadas.
- Mostrar información de depuración.
- Medir el tiempo empleado.
- Añadir información adicional al mensaje.

Podemos implementar un decorador:

```kotlin
class LoggingNotifier(
    private val notifier: Notifier
) : Notifier {

    override fun send(message: String) {
        println("Registrando envío...")
        notifier.send(message)
        println("Envío registrado")
    }
}
```

Observamos que `LoggingNotifier`:

1. Implementa la misma interfaz que el objeto original.
2. Contiene una referencia a otro objeto `Notifier`.
3. Añade comportamiento propio.
4. Delega la operación principal en el objeto recibido.

Podemos utilizarlo así:

```kotlin
fun main() {
    val emailNotifier = EmailNotifier()

    val loggingNotifier = LoggingNotifier(emailNotifier)

    loggingNotifier.send("Bienvenido a la aplicación")
}
```

Salida:

```text
Registrando envío...
Enviando correo: Bienvenido a la aplicación
Envío registrado
```

El objeto original no ha cambiado, pero ahora disponemos de una versión decorada con funcionalidades adicionales.

### 4.3. Encadenar varios decoradores

Una característica interesante del patrón Decorator es que podemos combinar varios decoradores.

Por ejemplo, vamos a crear otro decorador que añada una marca temporal al mensaje:

```kotlin
class TimestampNotifier(
    private val notifier: Notifier
) : Notifier {

    override fun send(message: String) {
        val timestamp = System.currentTimeMillis()

        notifier.send("[$timestamp] $message")
    }
}
```

Podemos combinar ambos decoradores:

```kotlin
fun main() {
    val emailNotifier = EmailNotifier()

    val loggingNotifier = LoggingNotifier(emailNotifier)

    val timestampNotifier = TimestampNotifier(loggingNotifier)

    timestampNotifier.send("Bienvenido a la aplicación")
}
```

Salida aproximada:

```text
Registrando envío...
Enviando correo: [1797180000000] Bienvenido a la aplicación
Envío registrado
```

La estructura de objetos es:

```text
TimestampNotifier
        |
        v
LoggingNotifier
        |
        v
EmailNotifier
```

Cada decorador añade una responsabilidad y delega el trabajo en el siguiente objeto.

Podemos cambiar el orden de los decoradores para modificar el comportamiento resultante.

### 4.4. Utilizar `by` en un decorador

Kotlin permite simplificar los decoradores cuando queremos modificar solamente algunos métodos de una interfaz.

Por ejemplo:

```kotlin
class LoggingNotifier(
    private val notifier: Notifier
) : Notifier by notifier {

    override fun send(message: String) {
        println("Registrando envío...")
        notifier.send(message)
        println("Envío registrado")
    }
}
```

La implementación de `send()` es propia, mientras que cualquier otro método de la interfaz se delegaría automáticamente.

En nuestro ejemplo, la interfaz solo tiene un método, pero imaginemos que tuviera muchos más.

El uso de `by` evitaría tener que escribir manualmente todos aquellos métodos cuyo comportamiento queremos conservar.

**Importante:** `by` no implementa por sí solo el patrón Decorator. El patrón aparece por la combinación de una interfaz común, un objeto envuelto y un comportamiento adicional. La delegación de Kotlin simplemente facilita su implementación.

### 4.5. Cuándo utilizar Decorator

El patrón Decorator resulta útil cuando:

- Queremos añadir funcionalidades sin modificar una clase existente.
- Necesitamos combinar comportamientos de manera flexible.
- Queremos evitar crear numerosas subclases para cada combinación posible.
- Queremos que las funcionalidades adicionales puedan añadirse o quitarse dinámicamente mediante la composición de objetos.

Por ejemplo, en un sistema de notificaciones podríamos combinar registro, marcas temporales, cifrado y compresión sin tener que crear una clase diferente para cada combinación.

## 5. Patrón Proxy (Representante)

### 5.1. Introducción

El patrón Proxy proporciona un objeto intermediario que representa a otro objeto y controla el acceso a él.

A diferencia de Decorator, cuyo objetivo principal es añadir responsabilidades, Proxy se centra en controlar cómo y cuándo se accede al objeto real.

Entre sus aplicaciones habituales encontramos:

- Control de acceso.
- Carga diferida.
- Registro de operaciones.
- Control de recursos.
- Comunicación con objetos remotos.

Al igual que Decorator, Proxy suele implementar la misma interfaz que el objeto real.

### 5.2. Ejemplo: carga diferida de imágenes

Imaginemos una aplicación que necesita mostrar imágenes.

Cargar una imagen puede ser una operación costosa, especialmente si el archivo es grande.

Podemos definir una interfaz:

```kotlin
interface Image {
    fun display()
}
```

Creamos la implementación real:

```kotlin
class RealImage(
    private val filename: String
) : Image {

    init {
        println("Cargando imagen: $filename")
    }

    override fun display() {
        println("Mostrando imagen: $filename")
    }
}
```

Observamos que la imagen se carga durante la construcción del objeto.

Si creamos muchos objetos `RealImage`, estaremos cargando todas las imágenes aunque finalmente no lleguemos a mostrarlas.

Podemos utilizar un Proxy para retrasar esa carga:

```kotlin
class ImageProxy(
    private val filename: String
) : Image {

    private var image: RealImage? = null

    override fun display() {
        if (image == null) {
            image = RealImage(filename)
        }

        image!!.display()
    }
}
```

El proxy implementa la misma interfaz que la imagen real, pero no crea el objeto real hasta que alguien necesita utilizarlo.

Podemos comprobarlo:

```kotlin
fun main() {
    val image: Image = ImageProxy("landscape.jpg")

    println("Objeto creado")

    image.display()

    println("Segunda visualización")

    image.display()
}
```

Salida:

```text
Objeto creado
Cargando imagen: landscape.jpg
Mostrando imagen: landscape.jpg
Segunda visualización
Mostrando imagen: landscape.jpg
```

La imagen solamente se carga cuando se llama por primera vez a `display()`.

En las siguientes llamadas se reutiliza el objeto ya creado.

### 5.3. Control de acceso mediante Proxy

Otro uso habitual consiste en comprobar si un usuario tiene permiso para realizar una operación.

Por ejemplo:

```kotlin
interface Document {
    fun read()
}
```

La implementación real:

```kotlin
class RealDocument : Document {
    override fun read() {
        println("Mostrando contenido del documento")
    }
}
```

Creamos un proxy que comprueba los permisos:

```kotlin
class ProtectedDocument(
    private val document: Document,
    private val hasPermission: Boolean
) : Document {

    override fun read() {
        if (hasPermission) {
            document.read()
        } else {
            println("Acceso denegado")
        }
    }
}
```

Podemos utilizarlo:

```kotlin
fun main() {
    val realDocument = RealDocument()

    val authorizedDocument = ProtectedDocument(
        realDocument,
        true
    )

    val unauthorizedDocument = ProtectedDocument(
        realDocument,
        false
    )

    authorizedDocument.read()
    unauthorizedDocument.read()
}
```

Salida:

```text
Mostrando contenido del documento
Acceso denegado
```

El cliente utiliza siempre la interfaz `Document`, sin necesidad de conocer si está trabajando directamente con el documento real o con un proxy.

### 5.4. Diferencias entre Decorator y Proxy

Ambos patrones utilizan una estructura parecida, pero sus objetivos son diferentes.

| Característica | Decorator | Proxy |
|---|---|---|
| Objetivo principal | Añadir responsabilidades. | Controlar el acceso al objeto real. |
| Objeto envuelto | Normalmente ya existe. | Puede crearse cuando sea necesario. |
| Comportamiento | Amplía o modifica el comportamiento. | Intermedia y controla las operaciones. |
| Ejemplos | Registro, compresión, cifrado. | Carga diferida, permisos, acceso remoto. |

La estructura puede ser muy similar, pero la intención del diseño es diferente.

## 6. Patrón Strategy (Estrategia) y delegación

### 6.1. Introducción

El patrón Strategy permite encapsular diferentes algoritmos o comportamientos detrás de una misma interfaz.

De esta forma, un objeto puede delegar una operación en una estrategia concreta sin depender directamente de su implementación.

Ya hemos estudiado este patrón al tratar el polimorfismo. Ahora vamos a relacionarlo con la delegación de interfaces de Kotlin.

### 6.2. Ejemplo: cálculo de descuentos

Definimos una interfaz para representar las estrategias de descuento:

```kotlin
interface DiscountStrategy {
    fun calculateDiscount(amount: Double): Double
}
```

Creamos diferentes implementaciones:

```kotlin
class RegularDiscount : DiscountStrategy {
    override fun calculateDiscount(amount: Double): Double {
        return amount * 0.05
    }
}
```

```kotlin
class PremiumDiscount : DiscountStrategy {
    override fun calculateDiscount(amount: Double): Double {
        return amount * 0.15
    }
}
```

```kotlin
class VipDiscount : DiscountStrategy {
    override fun calculateDiscount(amount: Double): Double {
        return amount * 0.25
    }
}
```

Ahora creamos una clase que utiliza una estrategia:

```kotlin
class ShoppingCart(
    private val discountStrategy: DiscountStrategy
) {
    fun calculateFinalPrice(amount: Double): Double {
        val discount = discountStrategy.calculateDiscount(amount)

        return amount - discount
    }
}
```

`ShoppingCart` delega el cálculo del descuento en el objeto `discountStrategy`.

Podemos cambiar la estrategia utilizada sin modificar la clase:

```kotlin
fun main() {
    val regularCart = ShoppingCart(RegularDiscount())
    val premiumCart = ShoppingCart(PremiumDiscount())
    val vipCart = ShoppingCart(VipDiscount())

    println("Cliente normal: ${regularCart.calculateFinalPrice(100.0)}")
    println("Cliente premium: ${premiumCart.calculateFinalPrice(100.0)}")
    println("Cliente VIP: ${vipCart.calculateFinalPrice(100.0)}")
}
```

Salida:

```text
Cliente normal: 95.0
Cliente premium: 85.0
Cliente VIP: 75.0
```

### 6.3. Relación con `by`

También podemos utilizar la delegación automática de Kotlin si queremos que una clase implemente una interfaz delegando su comportamiento en una estrategia.

Por ejemplo:

```kotlin
class DiscountCalculator(
    strategy: DiscountStrategy
) : DiscountStrategy by strategy
```

Ahora `DiscountCalculator` implementa `DiscountStrategy`, pero delega automáticamente sus operaciones en la estrategia recibida.

Podemos utilizarlo así:

```kotlin
fun main() {
    val calculator = DiscountCalculator(PremiumDiscount())

    val discount = calculator.calculateDiscount(100.0)

    println("Descuento aplicado: $discount")
}
```

Salida:

```text
Descuento aplicado: 15.0
```

En este caso, la delegación permite que `DiscountCalculator` actúe como una representación de la estrategia seleccionada.

Sin embargo, no debemos confundir ambos conceptos:

- Strategy es un patrón de diseño que permite intercambiar algoritmos.
- `by` es una característica del lenguaje que automatiza la delegación de interfaces.

Podemos implementar Strategy sin utilizar `by`, como hicimos en el primer ejemplo.

## 7. Comparación de los patrones

Los tres patrones estudiados utilizan composición y delegación, pero resuelven problemas diferentes.

| Patrón | Problema que resuelve | Ejemplo |
|---|---|---|
| Decorator | Añadir responsabilidades a un objeto. | Añadir registro a un sistema de notificaciones. |
| Proxy | Controlar el acceso a un objeto. | Cargar una imagen solamente cuando se necesita. |
| Strategy | Sustituir un algoritmo por otro. | Aplicar diferentes descuentos. |

Los tres patrones permiten reducir la dependencia de las implementaciones concretas y favorecen la composición frente a la herencia.

No obstante, debemos elegir cada uno según el problema que queramos resolver.

## 8. Delegación de propiedades

Hasta ahora hemos estudiado la delegación de interfaces, pero Kotlin también permite delegar el acceso a propiedades.

Una propiedad delegada es aquella cuyo comportamiento de lectura o escritura se proporciona mediante otro objeto.

La sintaxis general es:

```kotlin
val propertyName by delegate
```

O, cuando la propiedad es modificable:

```kotlin
var propertyName by delegate
```

El objeto delegado se encarga de proporcionar el valor de la propiedad o de gestionar sus modificaciones.

Para ello, Kotlin utiliza dos operadores:

- `getValue()`: proporciona el valor cuando se lee la propiedad.
- `setValue()`: recibe el nuevo valor cuando se modifica una propiedad `var`.

No necesitamos invocarlos directamente. El compilador genera las llamadas correspondientes.

### 8.1. Funcionamiento conceptual

Imaginemos esta declaración:

```kotlin
class Example {
    val message by delegate
}
```

Cuando accedemos a `message`, Kotlin utiliza el objeto `delegate` para obtener su valor.

Conceptualmente, la lectura se comporta como una llamada a:

```kotlin
delegate.getValue(this, property)
```

Si la propiedad es modificable:

```kotlin
class Example {
    var message by delegate
}
```

Cuando asignamos un nuevo valor, Kotlin utiliza:

```kotlin
delegate.setValue(this, property, newValue)
```

El delegado recibe información sobre:

- El objeto propietario de la propiedad.
- La información de la propiedad.
- El valor nuevo, cuando se trata de una escritura.

La firma exacta de estos operadores depende del tipo de delegado utilizado.

## 9. Delegados estándar de Kotlin

La biblioteca estándar de Kotlin proporciona varios delegados que podemos utilizar directamente.

Los más habituales son:

- `lazy`
- `observable`
- `vetoable`
- `notNull`

### 9.1. Delegado `lazy`

El delegado `lazy` permite inicializar una propiedad únicamente cuando se accede a ella por primera vez.

Es especialmente útil cuando el cálculo o la creación del valor requiere recursos o tiempo.

Por ejemplo:

```kotlin
class Report {
    val content: String by lazy {
        println("Generando informe...")
        "Contenido del informe"
    }
}
```

La propiedad `content` no se inicializa al crear el objeto `Report`.

Su inicialización se realiza cuando se accede por primera vez a ella.

```kotlin
fun main() {
    val report = Report()

    println("Informe creado")

    println(report.content)

    println(report.content)
}
```

Salida:

```text
Informe creado
Generando informe...
Contenido del informe
Contenido del informe
```

Observamos que:

1. Crear el objeto `Report` no inicializa `content`.
2. El primer acceso ejecuta el bloque de inicialización.
3. El resultado se almacena.
4. Los accesos posteriores reutilizan el valor almacenado.

Por defecto, `lazy` utiliza sincronización para garantizar que la inicialización se realice una sola vez incluso cuando varios hilos intentan acceder simultáneamente a la propiedad.

También podemos modificar este comportamiento mediante los modos de inicialización:

- `LazyThreadSafetyMode.SYNCHRONIZED`: garantiza la inicialización segura entre hilos.
- `LazyThreadSafetyMode.PUBLICATION`: permite que varios hilos ejecuten el inicializador, pero solamente se conserva uno de los resultados.
- `LazyThreadSafetyMode.NONE`: no proporciona sincronización.

Por ejemplo:

```kotlin
val content: String by lazy(LazyThreadSafetyMode.NONE) {
    "Contenido del informe"
}
```

Debemos utilizar `NONE` únicamente cuando podamos garantizar que el acceso concurrente no supone un problema.

**Importante:** `lazy` está pensado para propiedades `val`. El valor se calcula una vez y permanece almacenado durante la vida del delegado.

### 9.2. Delegado `observable`

El delegado `observable` permite ejecutar una acción cada vez que cambia el valor de una propiedad.

Recibe una función que se ejecuta después de cada modificación.

Por ejemplo:

```kotlin
import kotlin.properties.Delegates

class User {
    var name: String by Delegates.observable("Desconocido") {
        property, oldValue, newValue ->

        println("${property.name}: $oldValue -> $newValue")
    }
}
```

Podemos comprobar su funcionamiento:

```kotlin
fun main() {
    val user = User()

    user.name = "Ana"
    user.name = "Laura"
}
```

Salida:

```text
name: Desconocido -> Ana
name: Ana -> Laura
```

El delegado recibe tres argumentos:

- `property`: información sobre la propiedad modificada.
- `oldValue`: valor anterior.
- `newValue`: nuevo valor.

La acción se ejecuta después de que el valor haya cambiado.

Por tanto, `observable` resulta útil para:

- Registrar modificaciones.
- Actualizar información relacionada.
- Notificar cambios.
- Mantener trazabilidad de los valores.

### 9.3. Delegado `vetoable`

El delegado `vetoable` es parecido a `observable`, pero permite decidir si aceptamos o rechazamos una modificación.

La función recibe el valor anterior y el nuevo valor y debe devolver un `Boolean`.

- `true`: acepta el cambio.
- `false`: rechaza el cambio.

Por ejemplo, podemos crear una propiedad que nunca permita almacenar una cantidad negativa:

```kotlin
import kotlin.properties.Delegates

class Product {
    var price: Double by Delegates.vetoable(0.0) {
        property, oldValue, newValue ->

        newValue >= 0.0
    }
}
```

Podemos comprobarlo:

```kotlin
fun main() {
    val product = Product()

    product.price = 25.0
    println("Precio: ${product.price}")

    product.price = -10.0
    println("Precio: ${product.price}")
}
```

Salida:

```text
Precio: 25.0
Precio: 25.0
```

La segunda asignación se rechaza porque el nuevo precio es negativo.

A diferencia de `observable`, la función de `vetoable` se ejecuta antes de confirmar el cambio.

Por tanto, podemos validar el nuevo valor antes de almacenarlo.

### 9.4. Delegado `notNull`

El delegado `notNull` permite declarar una propiedad no nula que se inicializará posteriormente.

Puede resultar útil cuando no podemos proporcionar el valor inicial durante la construcción del objeto.

Por ejemplo:

```kotlin
import kotlin.properties.Delegates

class User {
    var name: String by Delegates.notNull()
}
```

Podemos inicializarla posteriormente:

```kotlin
fun main() {
    val user = User()

    user.name = "Ana"

    println(user.name)
}
```

Salida:

```text
Ana
```

Si intentamos leer la propiedad antes de inicializarla, se producirá una excepción.

Por tanto, debemos garantizar que se asigne un valor antes de utilizarla.

A diferencia de `lateinit`, `notNull()` funciona mediante un delegado y permite utilizarse con propiedades de tipos que no sean necesariamente tipos de referencia.

No obstante, ambos mecanismos resuelven problemas parecidos y debemos elegir el que mejor se adapte al caso.

## 10. Creación de delegados personalizados

Además de los delegados proporcionados por Kotlin, podemos implementar nuestros propios delegados.

Para ello, podemos utilizar:

- `ReadOnlyProperty`
- `ReadWriteProperty`

Ambas interfaces pertenecen al paquete `kotlin.properties`.

### 10.1. Delegados de solo lectura

La interfaz `ReadOnlyProperty` permite implementar delegados para propiedades `val`.

Su función principal es proporcionar el valor cuando se accede a la propiedad.

Por ejemplo:

```kotlin
import kotlin.properties.ReadOnlyProperty
import kotlin.reflect.KProperty

class MessageDelegate(
    private val message: String
) : ReadOnlyProperty<Any?, String> {

    override fun getValue(
        thisRef: Any?,
        property: KProperty<*>
    ): String {
        println("Accediendo a ${property.name}")

        return message
    }
}
```

Hemos creado un delegado que devuelve un mensaje y muestra por pantalla el nombre de la propiedad a la que está asociado.

Podemos utilizarlo:

```kotlin
class User {
    val welcomeMessage: String by MessageDelegate("Bienvenido")
}
```

```kotlin
fun main() {
    val user = User()

    println(user.welcomeMessage)
}
```

Salida:

```text
Accediendo a welcomeMessage
Bienvenido
```

La clase `User` no almacena directamente el valor de `welcomeMessage`.

El delegado es quien proporciona el valor cuando se accede a la propiedad.

### 10.2. Delegados de lectura y escritura

Si queremos que una propiedad pueda modificarse, podemos implementar `ReadWriteProperty`.

Por ejemplo, vamos a crear un delegado que registre las lecturas y escrituras de una propiedad:

```kotlin
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

class LoggingDelegate<T>(
    initialValue: T
) : ReadWriteProperty<Any?, T> {

    private var value = initialValue

    override fun getValue(
        thisRef: Any?,
        property: KProperty<*>
    ): T {
        println("Leyendo ${property.name}")

        return value
    }

    override fun setValue(
        thisRef: Any?,
        property: KProperty<*>,
        value: T
    ) {
        println("Modificando ${property.name}")

        this.value = value
    }
}
```

Observamos que:

- `getValue()` se ejecuta al leer la propiedad.
- `setValue()` se ejecuta al modificarla.
- El delegado almacena internamente el valor.

Podemos utilizarlo:

```kotlin
class User {
    var name: String by LoggingDelegate("Desconocido")
}
```

```kotlin
fun main() {
    val user = User()

    println(user.name)

    user.name = "Ana"

    println(user.name)
}
```

Salida:

```text
Leyendo name
Desconocido
Modificando name
Leyendo name
Ana
```

Este mecanismo permite separar el almacenamiento y la gestión de una propiedad de la clase que la declara.

### 10.3. Parámetros de los métodos del delegado

Los métodos `getValue()` y `setValue()` reciben información que permite identificar la propiedad que utiliza el delegado.

Sus parámetros principales son:

| Parámetro | Significado |
|---|---|
| `thisRef` | Objeto propietario de la propiedad. |
| `property` | Información sobre la propiedad delegada. |
| `value` | Nuevo valor que se quiere asignar, en `setValue()`. |

El tipo genérico `T` representa el tipo de dato almacenado o devuelto por el delegado.

El tipo `KProperty<*>` permite acceder a información de la propiedad, como su nombre.

Por ejemplo:

```kotlin
property.name
```

Devuelve el nombre de la propiedad que está utilizando el delegado.

## 11. Comparación con Java

Java no dispone de un mecanismo equivalente a la delegación automática de interfaces mediante `by`.

Cuando queremos delegar una interfaz en otro objeto, debemos implementar manualmente sus métodos.

Por ejemplo, en Kotlin podemos escribir:

```kotlin
class OfficePrinter(
    printer: Printer
) : Printer by printer
```

En Java necesitamos algo parecido a:

```java
public class OfficePrinter implements Printer {

    private final Printer printer;

    public OfficePrinter(Printer printer) {
        this.printer = printer;
    }

    @Override
    public void printDocument(String document) {
        printer.printDocument(document);
    }

    @Override
    public void printStatus() {
        printer.printStatus();
    }
}
```

La diferencia es especialmente importante cuando una interfaz contiene muchos métodos.

Kotlin genera automáticamente las implementaciones que reenvían las llamadas al objeto delegado.

Java también permite implementar patrones como Decorator, Proxy y Strategy, pero requiere escribir manualmente el código de delegación.

En cuanto a las propiedades delegadas, Java tampoco dispone de una característica equivalente integrada en el lenguaje.

Podemos conseguir comportamientos similares mediante:

- Métodos getter y setter.
- Objetos auxiliares.
- Clases que encapsulan el almacenamiento.
- Métodos de acceso que ejecutan operaciones adicionales.

Sin embargo, Kotlin ofrece una sintaxis específica que permite expresar estos comportamientos de forma más concisa.

## 12. Resumen

La delegación permite que un objeto transfiera determinadas responsabilidades a otro objeto.

En Kotlin encontramos dos mecanismos especialmente importantes.

### Delegación de interfaces

Mediante `by` podemos implementar una interfaz delegando automáticamente sus métodos en otro objeto.

Sus ventajas principales son:

- Evitar implementaciones repetitivas.
- Reutilizar comportamientos.
- Combinar diferentes objetos mediante composición.
- Personalizar los métodos que necesitemos.

### Patrones de diseño relacionados

Hemos estudiado tres patrones que utilizan composición y delegación:

- **Decorator:** añade responsabilidades a un objeto envolviéndolo en otro.
- **Proxy:** controla el acceso a un objeto real mediante un intermediario.
- **Strategy:** permite sustituir un comportamiento delegando su ejecución en una estrategia concreta.

### Delegación de propiedades

Mediante `by` también podemos delegar la lectura y escritura de propiedades.

Kotlin proporciona varios delegados estándar:

- `lazy`: inicialización diferida.
- `observable`: notificación después de modificar una propiedad.
- `vetoable`: posibilidad de rechazar una modificación.
- `notNull`: permite inicializar posteriormente una propiedad no nula.

También podemos crear nuestros propios delegados implementando:

- `ReadOnlyProperty`.
- `ReadWriteProperty`.

En definitiva, la delegación es un mecanismo que favorece la reutilización y la separación de responsabilidades, y que permite implementar soluciones flexibles sin recurrir continuamente a la herencia.