# Explicación de clases e interfaces — Cafetería POO

Todas las clases viven en el paquete `org.saidcodes.poo`.

---

## Diagrama de relaciones

```
«interface»          «abstract»
  Vendible  ◄──────   Bebida  ◄──── Cafe
                │              └──── Te
                └──── Postre (implementa directamente)

«abstract»
  Cliente  ◄──── ClienteRegular
           └──── ClientePremium

  ItemPedido  ──► Vendible
  Pedido      ──► Cliente, ItemPedido
  ServicioPedidos ──► «interface» RepositorioPedidos
                              ▲
              ┌───────────────┴──────────────┐
  RepositorioPedidosMemoria   RepositorioPedidosArchivo
```

---

## 1. `Vendible` — interfaz

**Qué es:** contrato mínimo que debe cumplir cualquier producto que se pueda vender en la cafetería.

**Métodos que exige:**
| Método | Qué devuelve |
|---|---|
| `nombre()` | El nombre del producto |
| `precioBase()` | El precio como `BigDecimal` |

Cualquier clase que implemente esta interfaz puede ser agregada a un `ItemPedido` sin importar si es una bebida o un postre. Eso es **polimorfismo**.

---

## 2. `Bebida` — clase abstracta

**Qué es:** base común para todas las bebidas. Implementa `Vendible` y guarda nombre y precio.

**Cómo funciona:**
- El constructor valida que el nombre no esté vacío y que el precio sea mayor que cero. Si algo falla lanza `IllegalArgumentException`.
- `nombre()` y `precioBase()` están marcados `final`, así las subclases **no pueden sobreescribirlos**.
- `toString()` devuelve `"Cafe Americano ($2.50)"` para mostrarse en consola.

**Por qué es abstracta:** no tiene sentido crear una `Bebida` genérica; siempre se crea un `Cafe` o un `Te` concreto.

---

## 3. `Cafe` — clase concreta

**Qué es:** una bebida específica con nombre y precio fijos.

```java
super("Cafe Americano", new BigDecimal("2.50"));
```

No agrega lógica propia; solo llama al constructor de `Bebida` con los valores del producto. Si en el futuro se necesita un café con leche, se crea otra subclase.

---

## 4. `Te` — clase concreta

Igual que `Cafe` pero con los valores del té chai:

```java
super("Te Chai", new BigDecimal("3.10"));
```

---

## 5. `Postre` — clase concreta

**Qué es:** un producto que implementa `Vendible` directamente (no hereda de `Bebida`).

**Por qué no hereda de `Bebida`:** un postre no es una bebida. Implementar la misma interfaz `Vendible` permite que conviva con las bebidas dentro de un pedido sin forzar una herencia incorrecta.

**Cómo funciona:** el constructor recibe nombre y precio dinámicamente (a diferencia de `Cafe` y `Te` que los tienen fijos), con las mismas validaciones.

---

## 6. `Cliente` — clase abstracta

**Qué es:** base común para todos los tipos de cliente.

**Qué valida en el constructor:**
- Nombre no nulo ni en blanco.
- Correo con formato básico usando la expresión regular `^[^\s@]+@[^\s@]+\.[^\s@]+$`.

**Métodos `final`:** `getNombre()` y `getCorreo()` no se pueden sobreescribir; los datos del cliente son inmutables.

**Métodos abstractos que cada subclase debe implementar:**
| Método | Propósito |
|---|---|
| `aplicarDescuento(BigDecimal subtotal)` | Calcula el total según el tipo de cliente |
| `tipoCliente()` | Devuelve una etiqueta de texto |

---

## 7. `ClienteRegular` — clase concreta

**Qué hace:** no aplica ningún descuento; devuelve el subtotal tal cual.

```java
public BigDecimal aplicarDescuento(BigDecimal subtotal) {
    validarSubtotal(subtotal);
    return subtotal; // sin cambios
}
```

`tipoCliente()` devuelve `"Regular"`.

---

## 8. `ClientePremium` — clase concreta

**Qué hace:** aplica un 10 % de descuento multiplicando por `0.90`.

```java
private static final BigDecimal FACTOR_DESCUENTO = new BigDecimal("0.90");

return subtotal.multiply(FACTOR_DESCUENTO).setScale(2, RoundingMode.HALF_UP);
```

`setScale(2, HALF_UP)` garantiza que el resultado siempre tenga exactamente dos decimales y se redondee correctamente (ej. `8.19`).

`tipoCliente()` devuelve `"Premium"`.

---

## 9. `ItemPedido` — clase concreta

**Qué es:** una línea dentro de un pedido: un producto + una cantidad.

**Cómo calcula su subtotal:**

```java
public BigDecimal subtotal() {
    return producto.precioBase().multiply(BigDecimal.valueOf(cantidad));
}
```

Multiplica el precio del `Vendible` por la cantidad. No sabe si el producto es un café o un postre; solo usa la interfaz.

**Validaciones:** producto no nulo, cantidad mayor que cero.

---

## 10. `Pedido` — clase concreta

**Qué es:** agrupa un código, un cliente, una fecha y una lista de `ItemPedido`.

**Métodos clave:**

| Método | Qué hace |
|---|---|
| `agregarItem(ItemPedido)` | Añade una línea al pedido |
| `calcularSubtotal()` | Suma los subtotales de todos los ítems con un `stream` |
| `calcularTotal()` | Llama a `cliente.aplicarDescuento(subtotal)` — aquí entra el polimorfismo de cliente |
| `getItems()` | Devuelve la lista como **no modificable** para proteger el estado interno |

**Cómo funciona `calcularSubtotal`:**
```java
items.stream()
     .map(ItemPedido::subtotal)   // convierte cada ítem a su subtotal
     .reduce(BigDecimal.ZERO, BigDecimal::add); // los suma todos
```

---

## 11. `RepositorioPedidos` — interfaz

**Qué es:** contrato de persistencia. Solo exige un método:

```java
void guardar(Pedido pedido);
```

`ServicioPedidos` depende de esta interfaz, no de una implementación concreta. Eso es **inyección de dependencias** e **inversión de dependencias** (principio SOLID).

---

## 12. `RepositorioPedidosMemoria` — clase concreta

**Qué hace:** guarda los pedidos en un `ArrayList` en RAM. Útil para pruebas o demos rápidas.

- `guardar()` agrega el pedido a la lista.
- `getData()` devuelve la lista como no modificable.

Los datos se pierden cuando el programa termina.

---

## 13. `RepositorioPedidosArchivo` — clase concreta

**Qué hace:** persiste cada pedido como una línea JSON en un archivo `.jsonl` (JSON Lines).

**Flujo de `guardar()`:**
1. Crea el directorio padre si no existe (`Files.createDirectories`).
2. Serializa el pedido a JSON manualmente con `serializar()`.
3. Escribe la línea al final del archivo con `StandardOpenOption.APPEND`.

**Formato de cada línea:**
```json
{"codigo":"PED-002","cliente":"Luis","tipoCliente":"Premium","fecha":"2026-04-22","subtotal":"9.10","total":"8.19","items":[{"producto":"Cafe Americano","cantidad":2},{"producto":"Te Chai","cantidad":1},{"producto":"Galleta","cantidad":3}]}
```

`leerLineas()` permite verificar cuántas líneas tiene el archivo.

---

## 14. `ServicioPedidos` — clase concreta

**Qué es:** la capa de servicio. Recibe un `RepositorioPedidos` por constructor (**inyección de dependencias**) y expone el método `registrar`.

```java
public void registrar(Pedido pedido) {
    repositorio.guardar(pedido);
}
```

No sabe si el repositorio guarda en memoria o en archivo. Eso lo decide quien construye el servicio. Cambiar de almacenamiento no requiere tocar esta clase.

---

## 15. `POO` — clase principal (`main`)

**Qué hace:** demuestra el sistema completo:

1. Crea un cliente regular y uno premium.
2. Crea dos pedidos con los mismos ítems (2 cafés, 1 té, 3 galletas).
3. Guarda el pedido regular en memoria y el premium en archivo.
4. Imprime subtotales, totales y conteos para verificar que todo funciona.

---

## 16. `PruebasConsolidadas` — clase de pruebas

**Qué hace:** ejecuta 7 pruebas sin ninguna librería externa (sin JUnit).

| Prueba | Qué verifica |
|---|---|
| `pruebaClienteRegularSinDescuento` | Total = subtotal (sin descuento) |
| `pruebaClientePremiumConDescuento` | Total = subtotal × 0.90 |
| `pruebaPedidoInvalidoSinCliente` | Lanza excepción si cliente es null |
| `pruebaItemPedidoInvalidoCantidadNegativa` | Lanza excepción si cantidad < 0 |
| `pruebaClienteInvalidoCorreo` | Lanza excepción si correo no tiene formato |
| `pruebaServicioPedidosConInyeccionMemoria` | El repositorio en memoria almacena 1 pedido |
| `pruebaServicioPedidosConInyeccionArchivo` | El archivo `.jsonl` tiene exactamente 1 línea |

Los helpers `assertBigDecimal` y `assertThrows` reemplazan las aserciones de JUnit de forma manual.

---

## Resumen de conceptos POO aplicados

| Concepto | Dónde se ve |
|---|---|
| **Abstracción** | `Vendible`, `Cliente`, `Bebida`, `RepositorioPedidos` |
| **Encapsulamiento** | Campos `private final` en todas las clases, listas no modificables |
| **Herencia** | `Cafe` y `Te` extienden `Bebida`; `ClienteRegular` y `ClientePremium` extienden `Cliente` |
| **Polimorfismo** | `ItemPedido` trabaja con cualquier `Vendible`; `Pedido.calcularTotal()` llama al descuento correcto según el tipo de cliente |
| **Inyección de dependencias** | `ServicioPedidos` recibe `RepositorioPedidos` por constructor |
| **Inmutabilidad** | Todos los campos son `final`; listas expuestas como `unmodifiableList` |
