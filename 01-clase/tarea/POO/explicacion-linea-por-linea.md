# Explicacion del archivo `POO.html`

## 1. Estructura HTML

### Lineas 1 a 9

- `<!DOCTYPE html>`: le dice al navegador que el documento usa HTML5.
- `<html lang="es">`: inicia el documento y declara que el idioma principal es espanol.
- `<head>`: contiene configuracion y metadatos, no contenido visual principal.
- `<meta charset="UTF-8">`: define la codificacion. En tu archivo aparecen tildes raras como `ProgramaciÃ³n`; eso indica un problema de guardado o lectura del archivo.
- `<meta name="viewport"...>`: hace que el contenido se adapte mejor en celular.
- `<title>POO en Java</title>`: texto que aparece en la pestana del navegador.
- Los `link` de Google Fonts cargan las fuentes `Sora` y `IBM Plex Mono`.

### Lineas 10 a 376

Todo ese bloque es CSS.

- `:root` define variables reutilizables como colores, fuentes, radios y sombras.
- `* { box-sizing: border-box; }` hace que padding y border no rompan el tamano de los elementos.
- `body` define fuente general, colores y el fondo degradado.
- `.wrapper` limita el ancho del contenido.
- `.hero` estiliza la cabecera principal.
- `.hero::before` crea un adorno circular.
- `h1`, `.hero p`, `.meta`, `.pill` ajustan titulos y etiquetas.
- `.section` estiliza cada bloque de contenido.
- `.concept-grid`, `.pillar-definitions`, `.exercise-list` usan `grid` o listas personalizadas para organizar el contenido.
- `pre` y `code` dan formato a los fragmentos de codigo.
- `@keyframes rise` define una animacion de aparicion.
- `@media (max-width: 760px)` ajusta el diseno en pantallas pequenas.

### Lineas 378 a 629

Es el contenido visible del documento.

- `<main class="wrapper">`: contenedor principal.
- `<header class="hero">`: portada del tema.
- `<section id="pilares">`: explica encapsulacion, abstraccion, herencia y polimorfismo.
- `<section id="constructores">`: explica por que el constructor protege el estado inicial.
- `<section id="inyeccion">`: explica inyeccion de dependencias y desacoplamiento.
- `<section id="tareas">`: deja los ejercicios de consolidacion.
- `<footer>`: cierra con la idea principal del tema.

## 2. Explicacion del codigo Java del material

### Bloque `Pedido` - lineas HTML 442 a 457

```java
public class Pedido {
    private final List<ItemPedido> items = new ArrayList<>();

    public void agregarItem(ItemPedido item) {
        if (item == null) {
            throw new IllegalArgumentException("El item no puede ser null");
        }
        items.add(item);
    }

    public BigDecimal calcularTotal() {
        return items.stream()
            .map(ItemPedido::subtotal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
```

- `public class Pedido`: define una clase llamada `Pedido`.
- `private`: solo la clase puede acceder directamente al atributo.
- `final`: la referencia no puede apuntar a otra lista despues. Ojo: la lista si puede cambiar por dentro con `add`.
- `List<ItemPedido>`: coleccion de objetos `ItemPedido`.
- `new ArrayList<>()`: crea la lista vacia.
- `agregarItem(...)`: metodo para insertar items de forma controlada.
- `if (item == null)`: valida que no llegue `null`.
- `throw new IllegalArgumentException(...)`: lanza un error cuando el dato recibido es invalido.
- `items.add(item)`: agrega el item a la lista.
- `BigDecimal calcularTotal()`: devuelve el total monetario.
- `items.stream()`: convierte la lista en flujo de datos.
- `.map(ItemPedido::subtotal)`: toma cada item y obtiene su subtotal.
- `.reduce(BigDecimal.ZERO, BigDecimal::add)`: suma todos los subtotales empezando desde cero.

Concepto principal: encapsulacion. El objeto protege su lista y no deja que cualquiera la altere sin validacion.

### Bloque `Vendible` - lineas HTML 463 a 466

```java
public interface Vendible {
    String nombre();
    BigDecimal precioBase();
}
```

- `interface`: define un contrato.
- `Vendible`: cualquier clase que lo implemente promete tener `nombre()` y `precioBase()`.
- `String nombre()`: metodo que devuelve el nombre del producto.
- `BigDecimal precioBase()`: metodo que devuelve su precio.

Concepto principal: abstraccion. No importa si el producto es cafe, te o pastel; importa que se pueda vender.

### Bloque `Bebida` y `Cafe` - lineas HTML 472 a 496

```java
public abstract class Bebida implements Vendible {
    private final String nombre;
    private final BigDecimal precioBase;

    protected Bebida(String nombre, BigDecimal precioBase) {
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    @Override
    public String nombre() {
        return nombre;
    }

    @Override
    public BigDecimal precioBase() {
        return precioBase;
    }
}

public class Cafe extends Bebida {
    public Cafe() {
        super("Cafe Americano", new BigDecimal("2.50"));
    }
}
```

- `abstract class`: clase base que no se instancia directamente.
- `implements Vendible`: `Bebida` cumple el contrato `Vendible`.
- `protected Bebida(...)`: constructor accesible desde la propia clase y sus hijas.
- `this.nombre = nombre`: guarda el parametro recibido en el atributo del objeto.
- `@Override`: indica que el metodo sobrescribe uno heredado o definido por interfaz.
- `extends Bebida`: `Cafe` hereda de `Bebida`.
- `super(...)`: llama al constructor de la clase padre.

Concepto principal: herencia. `Cafe` es una `Bebida`, por eso la relacion tiene sentido.

### Bloque `ItemPedido` - lineas HTML 502 a 517

```java
public class ItemPedido {
    private final Vendible producto;
    private final int cantidad;

    public ItemPedido(Vendible producto, int cantidad) {
        if (producto == null || cantidad <= 0) {
            throw new IllegalArgumentException("Datos invalidos en ItemPedido");
        }
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public BigDecimal subtotal() {
        return producto.precioBase().multiply(BigDecimal.valueOf(cantidad));
    }
}
```

- `private final Vendible producto`: el item no depende de una clase concreta como `Cafe`; depende del contrato `Vendible`.
- `int cantidad`: unidades pedidas.
- `cantidad <= 0`: evita cantidades invalidas.
- `this.producto = producto` y `this.cantidad = cantidad`: guardan los datos ya validados.
- `subtotal()`: calcula precio por cantidad.
- `multiply(...)`: multiplica valores `BigDecimal`.
- `BigDecimal.valueOf(cantidad)`: convierte el entero a `BigDecimal`.

Concepto principal: polimorfismo. `ItemPedido` funciona con cualquier objeto que sea `Vendible`.

### Bloque `Cliente` - lineas HTML 534 a 548

```java
public class Cliente {
    private final String nombre;
    private final String correo;

    public Cliente(String nombre, String correo) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre obligatorio");
        }
        if (correo == null || !correo.contains("@")) {
            throw new IllegalArgumentException("Correo invalido");
        }
        this.nombre = nombre;
        this.correo = correo;
    }
}
```

- `isBlank()`: verifica si el texto esta vacio o tiene solo espacios.
- `correo.contains("@")`: validacion minima de correo.
- El constructor garantiza que el objeto nazca bien creado.

Concepto principal: invariantes. Una invariante es una regla que siempre debe cumplirse dentro del objeto.

### Bloque `RepositorioPedidos`, `ServicioPedidos` y `RepositorioPedidosMemoria` - lineas HTML 564 a 593

```java
public interface RepositorioPedidos {
    void guardar(Pedido pedido);
}

public class ServicioPedidos {
    private final RepositorioPedidos repositorio;

    public ServicioPedidos(RepositorioPedidos repositorio) {
        if (repositorio == null) {
            throw new IllegalArgumentException("Repositorio obligatorio");
        }
        this.repositorio = repositorio;
    }

    public void registrar(Pedido pedido) {
        if (pedido == null) {
            throw new IllegalArgumentException("Pedido obligatorio");
        }
        repositorio.guardar(pedido);
    }
}

public class RepositorioPedidosMemoria implements RepositorioPedidos {
    private final List<Pedido> data = new ArrayList<>();

    @Override
    public void guardar(Pedido pedido) {
        data.add(pedido);
    }
}
```

- `RepositorioPedidos`: contrato para guardar pedidos.
- `ServicioPedidos`: capa que usa un repositorio sin conocer detalles tecnicos.
- `private final RepositorioPedidos repositorio`: depende de una abstraccion.
- `registrar(Pedido pedido)`: delega el guardado.
- `RepositorioPedidosMemoria`: implementacion concreta en memoria.

Concepto principal: inyeccion de dependencias.

- En vez de que `ServicioPedidos` cree su propio repositorio, lo recibe desde afuera.
- Eso facilita pruebas, mantenimiento y cambio de tecnologia.

## 3. Para que sirve `final`

`final` en Java puede usarse en tres lugares muy importantes:

### En variables

```java
final int edad = 20;
```

Significa que no puedes reasignar otra vez:

```java
edad = 21; // error
```

### En atributos de objeto

```java
private final String nombre;
```

Significa que el atributo debe quedar asignado una sola vez, normalmente en el constructor.

### En referencias de objetos

```java
private final List<ItemPedido> items = new ArrayList<>();
```

Esto no vuelve inmutable a la lista. Solo evita hacer esto:

```java
items = new ArrayList<>(); // error
```

Pero si permite:

```java
items.add(nuevoItem); // valido
```

### En metodos

Si un metodo es `final`, una subclase no puede sobrescribirlo.

### En clases

Si una clase es `final`, nadie puede heredar de ella.

## 4. Conceptos clave del tema

- Clase: plantilla para crear objetos.
- Objeto: instancia concreta de una clase.
- Atributo: dato que guarda el objeto.
- Metodo: accion que puede hacer el objeto.
- Constructor: metodo especial que se usa al crear el objeto.
- Encapsulacion: proteger el estado interno.
- Abstraccion: mostrar solo lo importante.
- Herencia: reutilizar desde una clase base cuando la relacion es natural.
- Polimorfismo: usar distintos objetos a traves de un mismo tipo comun.
- Inyeccion de dependencias: entregar colaboraciones desde afuera en vez de crearlas adentro.

## 5. Como se completan las tareas

La solucion propuesta en `src/cafeteria` hace esto:

- Tarea 1: crea `ClienteRegular` y `ClientePremium` con descuentos distintos.
- Tarea 2: refuerza validaciones en `Pedido`, `ItemPedido` y `Cliente`.
- Tarea 3: agrega `RepositorioPedidosArchivo` y demuestra que `ServicioPedidos` sigue funcionando sin cambios.
