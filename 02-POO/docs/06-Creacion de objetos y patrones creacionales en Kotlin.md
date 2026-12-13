# Creación de objetos y patrones creacionales en Kotlin

## 1. Introducción: más allá de los constructores

Hasta ahora hemos visto que podemos crear objetos invocando directamente sus constructores:

```kotlin
class User(
    val name: String,
    val age: Int
)

fun main() {
    val user = User("Ana", 25)
}
```

Esta es la forma más directa y habitual de crear objetos. Sin embargo, no siempre es la más conveniente.

Imaginemos que necesitamos crear objetos que requieren una lógica previa, que pertenecen a distintas categorías o que tienen numerosas opciones de configuración. También puede interesarnos controlar cómo se crean para evitar que el código que los utiliza tenga que conocer los detalles de su construcción.

En estas situaciones podemos recurrir a diferentes técnicas y patrones de creación.

Los **patrones creacionales** (*creational design patterns*) son soluciones de diseño que permiten organizar y controlar la creación de objetos, separando, cuando resulta conveniente, el proceso de construcción de los objetos de su utilización.

En este documento estudiaremos cinco patrones o técnicas de creación:

1. Factory Method.
2. Simple Factory.
3. Builder.
4. Singleton.
5. Abstract Factory.

### 1.1. Kotlin frente a Java

Una característica interesante de Kotlin es que incorpora mecanismos que facilitan la implementación de muchos patrones de diseño.

En Java, algunas soluciones requieren escribir bastante código auxiliar: clases adicionales, métodos estáticos, constructores privados, atributos estáticos, métodos de acceso o una infraestructura específica para gestionar la creación de objetos.

Kotlin dispone de características que permiten expresar algunas de estas soluciones de forma más sencilla:

- Funciones de nivel superior, que pueden utilizarse para implementar métodos factoría.
- Expresiones `when`, que facilitan la selección de los objetos que se van a crear.
- Parámetros nombrados y valores por defecto, que reducen la necesidad de utilizar Builder.
- Declaraciones `object`, que permiten implementar Singleton directamente.
- Interfaces, clases abstractas y delegación, que facilitan la implementación de fábricas abstractas.

Esto no significa que los patrones de diseño dejen de ser útiles en Kotlin. Significa que podemos aprovechar las características del lenguaje para implementarlos de una forma más natural y, en ocasiones, evitar soluciones innecesariamente complejas.

A lo largo del documento compararemos las implementaciones en Java y Kotlin para entender estas diferencias.

---

# 2. Factory Method: métodos factoría

## 2.1. ¿Qué es un método factoría?

Normalmente, cuando necesitamos crear un objeto, invocamos directamente su constructor:

```kotlin
val user = User("Ana", 25)
```

Sin embargo, podemos delegar esa responsabilidad en una función que se encargue de crear y devolver el objeto.

A este tipo de función la denominamos **método factoría** (*factory method*).

Un método factoría es una función cuyo propósito principal es crear y devolver objetos.

Por ejemplo:

```kotlin
class User(
    val name: String,
    val age: Int
)

fun createUser(name: String, age: Int): User {
    return User(name, age)
}

fun main() {
    val user = createUser("Ana", 25)
}
```

En este ejemplo, `createUser()` es una función factoría que se encarga de crear una instancia de `User`.

Aunque internamente sigue utilizando el constructor, el código que necesita el objeto no tiene que invocarlo directamente.

## 2.2. ¿Por qué utilizar métodos factoría?

Podríamos preguntarnos qué ventaja tiene utilizar una función que simplemente llama a un constructor.

En principio, ninguna si la función se limita a repetir exactamente lo que ya hace el constructor.

Sin embargo, los métodos factoría permiten introducir lógica adicional y ofrecer diferentes formas de creación.

Por ejemplo, podemos utilizar nombres que expresen mejor la finalidad del objeto que queremos obtener:

```kotlin
class User(
    val name: String,
    val role: String
)

fun createAdmin(name: String): User {
    return User(name, "ADMIN")
}

fun createGuest(): User {
    return User("Invitado", "GUEST")
}

fun main() {
    val admin = createAdmin("Ana")
    val guest = createGuest()
}
```

Observamos que no necesitamos conocer todos los parámetros del constructor para crear cada tipo de usuario.

Las funciones factoría proporcionan una forma de creación más expresiva y ocultan parte de los detalles de construcción.

También pueden realizar comprobaciones, transformar los argumentos o decidir qué implementación concreta devolver.

## 2.3. Métodos factoría en Java

En Java es habitual implementar métodos factoría como métodos estáticos (`static`).

Por ejemplo:

```java
public class User {
    private final String name;
    private final String role;

    private User(String name, String role) {
        this.name = name;
        this.role = role;
    }

    public static User createAdmin(String name) {
        return new User(name, "ADMIN");
    }

    public static User createGuest() {
        return new User("Invitado", "GUEST");
    }
}
```

Utilización:

```java
User admin = User.createAdmin("Ana");
User guest = User.createGuest();
```

En Java, el constructor se ha declarado `private` para impedir que el código externo cree usuarios directamente. De esta forma, obligamos a utilizar los métodos factoría.

La solución requiere declarar los atributos, escribir el constructor, implementar los métodos estáticos y controlar la visibilidad.

En Kotlin podemos conseguir un resultado similar utilizando un `companion object`.

Aunque estudiaremos formalmente los objetos acompañantes más adelante, conviene conocer su relación con los métodos factoría.

```kotlin
class User private constructor(
    val name: String,
    val role: String
) {
    companion object {
        fun createAdmin(name: String): User {
            return User(name, "ADMIN")
        }

        fun createGuest(): User {
            return User("Invitado", "GUEST")
        }
    }
}
```

Utilización:

```kotlin
val admin = User.createAdmin("Ana")
val guest = User.createGuest()
```

El constructor es privado y solamente los métodos del `companion object` pueden invocarlo.

En este caso, la sintaxis de Kotlin permite ofrecer una interfaz de creación muy similar a la de Java, pero sin necesidad de declarar explícitamente métodos `static`.

### 2.4. Funciones de nivel superior en Kotlin

Una diferencia importante entre Java y Kotlin es que Kotlin permite declarar funciones directamente en un archivo, sin necesidad de incluirlas dentro de una clase.

Estas funciones se denominan **funciones de nivel superior** (*top-level functions*).

Por tanto, podemos implementar métodos factoría sin crear una clase específica ni utilizar un `companion object`.

```kotlin
class User(
    val name: String,
    val role: String
)

fun createAdmin(name: String): User {
    return User(name, "ADMIN")
}

fun createGuest(): User {
    return User("Invitado", "GUEST")
}
```

Esta es una solución especialmente sencilla cuando no necesitamos controlar el acceso al constructor.

En Java, las funciones siempre deben pertenecer a una clase, por lo que necesitaríamos una clase auxiliar con métodos estáticos para conseguir una organización equivalente.

### 2.5. ¿Cuándo utilizar métodos factoría?

Son especialmente interesantes cuando:

- Queremos ofrecer diferentes formas de crear un mismo tipo de objeto.
- Necesitamos ocultar detalles de construcción.
- Queremos utilizar nombres descriptivos en lugar de constructores sobrecargados.
- La creación requiere comprobaciones o transformaciones.
- Queremos decidir qué implementación concreta devolver.

Por ejemplo, una función factoría podría devolver una implementación u otra dependiendo de las condiciones:

```kotlin
interface Notification {
    fun send(message: String)
}

class EmailNotification : Notification {
    override fun send(message: String) {
        println("Enviando correo: $message")
    }
}

class SmsNotification : Notification {
    override fun send(message: String) {
        println("Enviando SMS: $message")
    }
}

fun createNotification(type: String): Notification {
    return when (type) {
        "EMAIL" -> EmailNotification()
        "SMS" -> SmsNotification()
        else -> throw IllegalArgumentException("Tipo de notificación desconocido")
    }
}

fun main() {
    val notification = createNotification("EMAIL")
    notification.send("Hola")
}
```

El código cliente trabaja con la interfaz `Notification`, sin necesidad de conocer la clase concreta que se ha creado.

Esta separación entre creación y utilización es una de las ideas fundamentales de los patrones creacionales.

---

# 3. Simple Factory: fábrica simple

## 3.1. ¿Qué es una fábrica simple?

Una fábrica simple (*Simple Factory*) es una técnica de creación que consiste en centralizar la lógica necesaria para crear diferentes tipos de objetos en una función o clase específica.

En lugar de distribuir las decisiones de creación por todo el programa, las concentramos en un único punto.

Veamos un ejemplo relacionado con un videojuego.

Imaginemos que tenemos diferentes tipos de enemigos:

```kotlin
interface Enemy {
    fun attack()
}

class Orc : Enemy {
    override fun attack() {
        println("El orco ataca con su hacha")
    }
}

class Goblin : Enemy {
    override fun attack() {
        println("El goblin ataca con su daga")
    }
}

class Dragon : Enemy {
    override fun attack() {
        println("El dragón lanza una llamarada")
    }
}
```

Si queremos crear enemigos, podríamos escribir directamente:

```kotlin
val enemy = Orc()
```

O bien:

```kotlin
val enemy = Goblin()
```

Pero imaginemos que el tipo de enemigo depende de una configuración, de una selección del jugador o de algún acontecimiento del juego.

Podemos centralizar esa decisión en una fábrica.

## 3.2. Implementación en Kotlin

```kotlin
class EnemyFactory {
    fun createEnemy(type: String): Enemy {
        return when (type) {
            "ORC" -> Orc()
            "GOBLIN" -> Goblin()
            "DRAGON" -> Dragon()
            else -> throw IllegalArgumentException("Tipo de enemigo desconocido")
        }
    }
}
```

Utilización:

```kotlin
fun main() {
    val factory = EnemyFactory()

    val enemy1 = factory.createEnemy("ORC")
    val enemy2 = factory.createEnemy("DRAGON")

    enemy1.attack()
    enemy2.attack()
}
```

La clase `EnemyFactory` centraliza la creación de enemigos.

El código cliente no necesita conocer los constructores de `Orc`, `Goblin` o `Dragon`. Simplemente solicita un enemigo indicando el tipo que desea.

Además, la fábrica devuelve una referencia de tipo `Enemy`, por lo que podemos utilizar todos los enemigos de forma polimórfica.

## 3.3. Implementación en Java

La implementación en Java sigue exactamente la misma idea:

```java
public class EnemyFactory {
    public Enemy createEnemy(String type) {
        switch (type) {
            case "ORC":
                return new Orc();
            case "GOBLIN":
                return new Goblin();
            case "DRAGON":
                return new Dragon();
            default:
                throw new IllegalArgumentException("Tipo de enemigo desconocido");
        }
    }
}
```

La diferencia sintáctica no es especialmente grande en este ejemplo.

Sin embargo, Kotlin permite expresar la selección mediante una expresión `when`, que devuelve directamente el resultado de cada alternativa.

También podríamos implementar la fábrica mediante una función de nivel superior, evitando incluso la necesidad de declarar una clase específica:

```kotlin
fun createEnemy(type: String): Enemy {
    return when (type) {
        "ORC" -> Orc()
        "GOBLIN" -> Goblin()
        "DRAGON" -> Dragon()
        else -> throw IllegalArgumentException("Tipo de enemigo desconocido")
    }
}
```

## 3.4. Simple Factory y Factory Method: diferencias

Es importante no confundir ambos conceptos.

Aunque están relacionados, no son exactamente lo mismo:

| Factory Method | Simple Factory |
|---|---|
| Se basa en una función o método de creación. | Centraliza la creación en una fábrica. |
| Puede ofrecer diferentes formas de crear objetos. | Suele seleccionar una implementación según algún criterio. |
| Puede utilizarse para ocultar detalles de construcción. | Suele concentrar decisiones condicionales de creación. |

**Una precisión terminológica:** Simple Factory es una técnica de diseño habitual, pero no es uno de los 23 patrones GoF originales. Factory Method sí forma parte de esos patrones.

En la práctica, ambos conceptos pueden solaparse: una función de una fábrica simple también es una función factoría. La diferencia está en la intención y en la organización de la solución.

---

# 4. Builder: construcción de objetos por pasos

## 4.1. El problema de los constructores con muchos parámetros

Hasta ahora hemos utilizado constructores relativamente sencillos:

```kotlin
class Computer(
    val processor: String,
    val memory: Int,
    val storage: Int,
    val graphicsCard: String
)
```

Para crear un objeto necesitamos proporcionar todos los argumentos:

```kotlin
val computer = Computer(
    "AMD Ryzen 7",
    32,
    1000,
    "Radeon RX 7800 XT"
)
```

Cuando una clase tiene muchos parámetros, esta forma de construcción puede resultar incómoda.

Por ejemplo:

- Puede haber muchos parámetros opcionales.
- No siempre resulta evidente qué representa cada argumento.
- Podemos necesitar diferentes configuraciones.
- La construcción puede requerir varios pasos.
- Algunos valores pueden depender de otros.

En Java, una solución habitual es crear numerosos constructores sobrecargados o utilizar el patrón Builder.

## 4.2. ¿Qué es el patrón Builder?

El patrón **Builder** permite separar la configuración de un objeto del proceso final de construcción.

En lugar de proporcionar todos los datos directamente al constructor, utilizamos un objeto auxiliar denominado *builder*.

Este objeto permite configurar progresivamente las características del objeto que queremos crear.

Finalmente, invocamos un método, habitualmente denominado `build()`, que construye y devuelve el objeto definitivo.

## 4.3. Implementación tradicional en Java

Veamos cómo podríamos implementar el ejemplo del ordenador utilizando Builder en Java:

```java
public class Computer {
    private final String processor;
    private final int memory;
    private final int storage;
    private final String graphicsCard;

    private Computer(Builder builder) {
        this.processor = builder.processor;
        this.memory = builder.memory;
        this.storage = builder.storage;
        this.graphicsCard = builder.graphicsCard;
    }

    public static class Builder {
        private String processor = "Intel Core i5";
        private int memory = 16;
        private int storage = 512;
        private String graphicsCard = "Integrada";

        public Builder processor(String processor) {
            this.processor = processor;
            return this;
        }

        public Builder memory(int memory) {
            this.memory = memory;
            return this;
        }

        public Builder storage(int storage) {
            this.storage = storage;
            return this;
        }

        public Builder graphicsCard(String graphicsCard) {
            this.graphicsCard = graphicsCard;
            return this;
        }

        public Computer build() {
            return new Computer(this);
        }
    }
}
```

Utilización:

```java
Computer computer = new Computer.Builder()
        .processor("AMD Ryzen 7")
        .memory(32)
        .storage(1000)
        .build();
```

Observamos que necesitamos:

- Una clase principal que representa el objeto.
- Una clase auxiliar `Builder`.
- Un constructor privado que recibe el Builder.
- Atributos para almacenar temporalmente la configuración.
- Métodos para modificar cada característica.
- Un método `build()` que construye el objeto definitivo.

Esta implementación ofrece flexibilidad, pero requiere bastante código adicional.

## 4.4. Implementación de Builder en Kotlin

Podemos implementar el mismo patrón en Kotlin:

```kotlin
class Computer(
    val processor: String,
    val memory: Int,
    val storage: Int,
    val graphicsCard: String
)

class ComputerBuilder {
    var processor: String = "Intel Core i5"
    var memory: Int = 16
    var storage: Int = 512
    var graphicsCard: String = "Integrada"

    fun build(): Computer {
        return Computer(
            processor,
            memory,
            storage,
            graphicsCard
        )
    }
}
```

Utilización:

```kotlin
fun main() {
    val builder = ComputerBuilder()

    builder.processor = "AMD Ryzen 7"
    builder.memory = 32
    builder.storage = 1000

    val computer = builder.build()
}
```

La idea es la misma que en Java, pero Kotlin permite escribir una implementación más compacta gracias a sus propiedades y a la asignación directa.

El objeto `ComputerBuilder` almacena temporalmente la configuración y `build()` crea el objeto definitivo.

## 4.5. Una sintaxis más idiomática en Kotlin: apply

Kotlin dispone de funciones de ámbito (*scope functions*) que permiten escribir código de configuración de objetos de forma más concisa.

Una de ellas es `apply`.

Podemos utilizarla para configurar el Builder:

```kotlin
val computer = ComputerBuilder().apply {
    processor = "AMD Ryzen 7"
    memory = 32
    storage = 1000
}.build()
```

La función `apply` ejecuta el bloque de configuración utilizando el objeto receptor y devuelve ese mismo objeto.

Por tanto, después de configurar el Builder, podemos invocar directamente `build()`.

Esta forma de escritura es habitual en Kotlin, especialmente cuando necesitamos configurar objetos con varias propiedades.

Las funciones de ámbito y las lambdas se estudiarán con más profundidad en el tema dedicado a programación funcional.

## 4.6. Kotlin puede evitar la necesidad de Builder

Una de las características más interesantes de Kotlin es que, en muchos casos, no necesitamos implementar el patrón Builder.

El lenguaje dispone de dos características especialmente útiles:

- Parámetros nombrados.
- Valores por defecto.

Podemos modificar nuestra clase `Computer`:

```kotlin
class Computer(
    val processor: String = "Intel Core i5",
    val memory: Int = 16,
    val storage: Int = 512,
    val graphicsCard: String = "Integrada"
)
```

Ahora podemos crear objetos indicando únicamente los valores que queremos modificar:

```kotlin
val computer = Computer(
    processor = "AMD Ryzen 7",
    memory = 32,
    storage = 1000
)
```

No necesitamos proporcionar `graphicsCard`, porque dispone de un valor por defecto.

Además, los argumentos nombrados permiten indicar expresamente a qué parámetro corresponde cada valor.

En Java, para conseguir una flexibilidad equivalente, normalmente tendríamos que recurrir a constructores sobrecargados o a una implementación Builder.

En Kotlin, muchas de esas necesidades quedan resueltas directamente por el lenguaje.

### 4.7. ¿Significa esto que Builder no es necesario en Kotlin?

No.

Aunque los parámetros nombrados y los valores por defecto reducen considerablemente la necesidad de utilizar Builder, este patrón sigue siendo útil en determinadas situaciones:

- La construcción requiere varios pasos.
- Es necesario validar la configuración antes de crear el objeto definitivo.
- Queremos controlar qué propiedades pueden modificarse durante la configuración.
- Existen dependencias entre los valores configurados.
- Queremos ofrecer una API de construcción específica y expresiva.
- Necesitamos representar configuraciones complejas.

Por tanto, no debemos aplicar Builder automáticamente porque lo hayamos visto en Java.

En Kotlin conviene comprobar primero si las características del lenguaje permiten resolver el problema de una forma más sencilla.

---

# 5. Singleton: una única instancia

## 5.1. ¿Qué es Singleton?

En ocasiones necesitamos que una clase tenga una única instancia durante la ejecución de la aplicación.

Por ejemplo, podríamos tener:

- Un objeto que almacena la configuración general del juego.
- Un gestor de sonidos.
- Un componente que centraliza el acceso a determinados recursos.
- Un objeto que mantiene información compartida por diferentes partes de la aplicación.

El patrón **Singleton** garantiza que exista una única instancia de una clase y proporciona un punto de acceso a ella.

La idea es evitar que diferentes partes del programa creen instancias independientes cuando necesitamos compartir el mismo objeto.

## 5.2. Implementación tradicional en Java

En Java, una implementación habitual utiliza:

- Un constructor privado para impedir la creación externa de objetos.
- Un atributo estático que almacena la instancia.
- Un método estático que proporciona acceso a esa instancia.

Por ejemplo:

```java
public class GameConfiguration {
    private static final GameConfiguration INSTANCE =
            new GameConfiguration();

    private boolean soundEnabled = true;
    private String difficulty = "NORMAL";

    private GameConfiguration() {
    }

    public static GameConfiguration getInstance() {
        return INSTANCE;
    }

    public boolean isSoundEnabled() {
        return soundEnabled;
    }

    public void setSoundEnabled(boolean soundEnabled) {
        this.soundEnabled = soundEnabled;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
}
```

Utilización:

```java
GameConfiguration configuration =
        GameConfiguration.getInstance();

configuration.setSoundEnabled(false);
```

La instancia se crea una sola vez cuando se inicializa la clase.

El constructor privado impide que otras clases puedan crear nuevas instancias mediante `new`.

Por tanto, todas las partes del programa acceden al mismo objeto mediante `getInstance()`.

Esta implementación utiliza atributos y métodos estáticos, además de un constructor privado y métodos de acceso.

## 5.3. Implementación de Singleton en Kotlin

Kotlin dispone de una característica específica que permite implementar este patrón directamente: las declaraciones `object`.

Veamos el mismo ejemplo:

```kotlin
object GameConfiguration {
    var soundEnabled = true
    var difficulty = "NORMAL"
}
```

Utilización:

```kotlin
fun main() {
    GameConfiguration.soundEnabled = false

    println(GameConfiguration.difficulty)
}
```

No necesitamos:

- Declarar un constructor privado.
- Crear manualmente un atributo que almacene la instancia.
- Implementar un método `getInstance()`.
- Controlar manualmente que no se creen otras instancias.

Kotlin se encarga de gestionar la instancia única.

Además, podemos acceder directamente a sus propiedades y funciones utilizando el nombre de la declaración `object`.

Esta es una de las diferencias más destacables entre Java y Kotlin al implementar patrones creacionales.

## 5.4. ¿Cuándo utilizar Singleton?

Puede resultar útil cuando necesitamos centralizar un estado o un servicio compartido.

Por ejemplo:

```kotlin
object GameScore {
    var score = 0

    fun addPoints(points: Int) {
        score += points
    }

    fun reset() {
        score = 0
    }
}
```

Desde cualquier parte del programa podemos utilizar el mismo objeto:

```kotlin
fun main() {
    GameScore.addPoints(100)
    GameScore.addPoints(50)

    println("Puntuación: ${GameScore.score}")
}
```

La declaración `object` garantiza que todas las referencias a `GameScore` accedan a la misma instancia.

### 5.5. Algunas consideraciones

Singleton debe utilizarse con criterio.

Que una instancia sea única no significa que debamos convertir cualquier clase en Singleton.

Un uso excesivo puede introducir dependencias globales y dificultar las pruebas y el mantenimiento del programa.

Además, una instancia única no implica necesariamente que todo su estado sea inmutable o que su acceso concurrente esté automáticamente libre de problemas.

Kotlin simplifica la implementación del patrón, pero no elimina la necesidad de decidir cuándo tiene sentido utilizarlo.

---

# 6. Abstract Factory: fábrica abstracta

## 6.1. ¿Qué es Abstract Factory?

Hasta ahora hemos visto fábricas que crean objetos individuales.

Pero imaginemos que necesitamos crear varios objetos que pertenecen a una misma familia y que deben ser compatibles entre sí.

Por ejemplo, una aplicación gráfica podría ofrecer diferentes temas visuales:

- Un tema claro.
- Un tema oscuro.

Cada tema necesita proporcionar varios componentes:

- Botones.
- Cuadros de diálogo.

Podríamos crear directamente cada componente, pero tendríamos que asegurarnos de que todos pertenecen al mismo tema.

El patrón **Abstract Factory** permite crear familias de objetos relacionados sin especificar directamente sus clases concretas.

La idea consiste en definir una fábrica abstracta que establece qué tipos de objetos puede crear. Después, cada fábrica concreta proporciona una familia determinada.

## 6.2. Definición de los productos

Primero definimos las interfaces de los componentes que queremos crear:

```kotlin
interface Button {
    fun render()
}

interface Dialog {
    fun render()
}
```

Estas interfaces representan los tipos de objetos que pueden formar parte de una familia visual.

Ahora creamos las implementaciones concretas del tema claro:

```kotlin
class LightButton : Button {
    override fun render() {
        println("Mostrando botón claro")
    }
}

class LightDialog : Dialog {
    override fun render() {
        println("Mostrando cuadro de diálogo claro")
    }
}
```

Y las implementaciones del tema oscuro:

```kotlin
class DarkButton : Button {
    override fun render() {
        println("Mostrando botón oscuro")
    }
}

class DarkDialog : Dialog {
    override fun render() {
        println("Mostrando cuadro de diálogo oscuro")
    }
}
```

Tenemos dos familias de componentes:

- Familia clara: `LightButton` y `LightDialog`.
- Familia oscura: `DarkButton` y `DarkDialog`.

## 6.3. Definición de la fábrica abstracta

Ahora definimos una interfaz que establece qué objetos debe proporcionar cualquier fábrica:

```kotlin
interface ThemeFactory {
    fun createButton(): Button
    fun createDialog(): Dialog
}
```

Esta interfaz no especifica qué clases concretas se crearán.

Simplemente establece que cualquier fábrica de temas debe proporcionar un botón y un cuadro de diálogo.

## 6.4. Implementación de las fábricas concretas

Creamos una fábrica para cada familia:

```kotlin
class LightThemeFactory : ThemeFactory {
    override fun createButton(): Button {
        return LightButton()
    }

    override fun createDialog(): Dialog {
        return LightDialog()
    }
}
```

```kotlin
class DarkThemeFactory : ThemeFactory {
    override fun createButton(): Button {
        return DarkButton()
    }

    override fun createDialog(): Dialog {
        return DarkDialog()
    }
}
```

Cada fábrica crea exclusivamente componentes de su propia familia.

La fábrica clara devuelve componentes claros y la fábrica oscura devuelve componentes oscuros.

## 6.5. Utilización de Abstract Factory

El código cliente puede trabajar con la interfaz `ThemeFactory`, sin conocer las clases concretas:

```kotlin
fun createInterface(factory: ThemeFactory) {
    val button = factory.createButton()
    val dialog = factory.createDialog()

    button.render()
    dialog.render()
}
```

Podemos seleccionar la fábrica que queremos utilizar:

```kotlin
fun main() {
    val factory: ThemeFactory = DarkThemeFactory()

    createInterface(factory)
}
```

Si queremos cambiar al tema claro, basta con sustituir la fábrica:

```kotlin
val factory: ThemeFactory = LightThemeFactory()
```

El resto del código no necesita modificarse.

La aplicación sigue trabajando con las interfaces `Button`, `Dialog` y `ThemeFactory`.

No necesita conocer los nombres de las clases concretas que implementan cada componente.

## 6.6. Implementación en Java

La estructura del patrón en Java es prácticamente la misma.

Necesitamos declarar las interfaces de los productos, sus implementaciones concretas, la interfaz de la fábrica y las fábricas específicas.

Por ejemplo, la interfaz de la fábrica sería:

```java
public interface ThemeFactory {
    Button createButton();
    Dialog createDialog();
}
```

Y una de sus implementaciones:

```java
public class DarkThemeFactory implements ThemeFactory {

    @Override
    public Button createButton() {
        return new DarkButton();
    }

    @Override
    public Dialog createDialog() {
        return new DarkDialog();
    }
}
```

Kotlin no elimina la estructura necesaria para implementar Abstract Factory, porque esta estructura forma parte de la solución al problema de diseño.

Sin embargo, permite expresar sus componentes con una sintaxis más concisa y ofrece otras características, como las declaraciones `object`, que pueden resultar útiles para implementar fábricas sin necesidad de crear múltiples instancias.

Por ejemplo, si no necesitamos mantener estado en la fábrica, podemos utilizar una declaración `object`:

```kotlin
object DarkThemeFactory : ThemeFactory {
    override fun createButton(): Button {
        return DarkButton()
    }

    override fun createDialog(): Dialog {
        return DarkDialog()
    }
}
```

En este caso, la fábrica oscura tiene una única instancia.

## 6.7. ¿Cuándo utilizar Abstract Factory?

Este patrón resulta especialmente útil cuando:

- Necesitamos crear familias de objetos relacionados.
- Los objetos de una familia deben ser compatibles entre sí.
- Queremos cambiar una familia completa sin modificar el código cliente.
- Necesitamos desacoplar la creación de las clases concretas.
- El programa debe admitir diferentes configuraciones o variantes de productos.

Es un patrón más complejo que los anteriores, pero permite construir sistemas flexibles y fácilmente ampliables.

---

# 7. Comparación de los patrones creacionales

Hemos estudiado cinco formas diferentes de organizar la creación de objetos.

Aunque todos están relacionados con la construcción de instancias, cada uno responde a una necesidad diferente.

| Patrón | Problema que resuelve | Idea principal |
|---|---|---|
| Factory Method | Queremos ofrecer una forma controlada y expresiva de crear objetos. | Delegar la creación en una función o método. |
| Simple Factory | Queremos centralizar la decisión sobre qué objeto crear. | Utilizar una fábrica que selecciona la implementación. |
| Builder | La construcción de un objeto requiere configurar muchas características. | Separar la configuración de la construcción definitiva. |
| Singleton | Necesitamos una única instancia compartida. | Garantizar una instancia única y proporcionar acceso a ella. |
| Abstract Factory | Necesitamos crear familias de objetos relacionados. | Utilizar fábricas que proporcionan familias completas de productos. |

## 7.1. ¿Qué patrón debemos utilizar?

No existe un patrón que sea mejor que los demás en cualquier situación.

La elección depende del problema que necesitemos resolver.

Podemos utilizar las siguientes orientaciones:

- **Factory Method:** cuando queremos ofrecer diferentes operaciones de creación con nombres descriptivos o controlar cómo se obtiene un objeto.
- **Simple Factory:** cuando queremos centralizar la selección de una clase concreta.
- **Builder:** cuando la construcción requiere una configuración compleja o varios pasos.
- **Singleton:** cuando realmente necesitamos una única instancia compartida.
- **Abstract Factory:** cuando necesitamos crear familias de objetos relacionados y mantener su compatibilidad.

También debemos recordar que no siempre necesitamos utilizar un patrón.

Si un constructor sencillo resuelve el problema, no tiene sentido introducir clases y funciones adicionales sin una necesidad real.

---

# 8. Kotlin y los patrones de creación: conclusiones

Una de las ideas más importantes de este tema es que las características de un lenguaje de programación pueden influir en la forma de implementar los patrones de diseño.

Java y Kotlin permiten resolver problemas similares, pero no siempre necesitan la misma cantidad de código ni las mismas estructuras auxiliares.

Podemos resumir las principales diferencias:

| Patrón | Solución habitual en Java | Característica destacada de Kotlin |
|---|---|---|
| Factory Method | Métodos estáticos y clases auxiliares. | Funciones de nivel superior y `companion object`. |
| Simple Factory | Clase fábrica con lógica condicional. | Funciones y expresiones `when`. |
| Builder | Clase auxiliar, métodos de configuración y `build()`. | Parámetros nombrados y valores por defecto. |
| Singleton | Constructor privado, atributo estático y método de acceso. | Declaración `object`. |
| Abstract Factory | Interfaces y fábricas concretas. | Interfaces, objetos y delegación. |

Kotlin no hace que todos los patrones sean innecesarios. Algunos siguen siendo soluciones útiles para problemas de diseño que no dependen de la sintaxis del lenguaje.

Sin embargo, sí permite implementar determinadas soluciones de forma más directa y concisa.

Por eso, cuando trabajemos con patrones de diseño en Kotlin, debemos tener presente una idea fundamental:

**No debemos trasladar automáticamente a Kotlin las soluciones que utilizábamos en Java. Primero debemos conocer las características del lenguaje y comprobar si existe una forma más sencilla y natural de resolver el mismo problema.**