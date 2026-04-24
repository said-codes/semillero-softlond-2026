
package org.saidcodes.poo;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

public class PruebasConsolidadas {
    private static int aprobadas = 0;

    public static void main(String[] args) throws Exception {
        pruebaClienteRegularSinDescuento();
        pruebaClientePremiumConDescuento();
        pruebaPedidoInvalidoSinCliente();
        pruebaItemPedidoInvalidoCantidadNegativa();
        pruebaClienteInvalidoCorreo();
        pruebaServicioPedidosConInyeccionMemoria();
        pruebaServicioPedidosConInyeccionArchivo();

        System.out.println("Pruebas aprobadas: " + aprobadas);
    }

    private static void pruebaClienteRegularSinDescuento() {
        Pedido pedido = crearPedido(new ClienteRegular("Maria", "maria@correo.com"));
        assertBigDecimal("9.10", pedido.calcularTotal(), "Cliente regular no debe tener descuento");
    }

    private static void pruebaClientePremiumConDescuento() {
        Pedido pedido = crearPedido(new ClientePremium("Carlos", "carlos@correo.com"));
        assertBigDecimal("8.19", pedido.calcularTotal(), "Cliente premium debe tener 10 por ciento de descuento");
    }

    private static void pruebaPedidoInvalidoSinCliente() {
        assertThrows(() -> new Pedido("PED-X", null, LocalDate.now()), "Pedido sin cliente debe fallar");
    }

    private static void pruebaItemPedidoInvalidoCantidadNegativa() {
        assertThrows(() -> new ItemPedido(new Cafe(), -1), "Cantidad negativa debe fallar");
    }

    private static void pruebaClienteInvalidoCorreo() {
        assertThrows(() -> new ClienteRegular("Juan", "correo-sin-formato"), "Correo invalido debe fallar");
    }

    private static void pruebaServicioPedidosConInyeccionMemoria() {
        RepositorioPedidosMemoria repositorio = new RepositorioPedidosMemoria();
        ServicioPedidos servicio = new ServicioPedidos(repositorio);
        servicio.registrar(crearPedido(new ClienteRegular("Luisa", "luisa@correo.com")));

        if (repositorio.getData().size() != 1) {
            throw new AssertionError("El repositorio en memoria debia almacenar un pedido");
        }
        aprobadas++;
    }

    private static void pruebaServicioPedidosConInyeccionArchivo() throws Exception {
        Path temporal = Files.createTempFile("pedido-", ".jsonl");

        RepositorioPedidosArchivo repositorio = new RepositorioPedidosArchivo(temporal);
        ServicioPedidos servicio = new ServicioPedidos(repositorio);
        servicio.registrar(crearPedido(new ClientePremium("Sofia", "sofia@correo.com")));

        long lineas = Files.lines(temporal).count();
        if (lineas != 1) {
            throw new AssertionError("El repositorio en archivo debia escribir una linea");
        }
        aprobadas++;
    }

    private static Pedido crearPedido(Cliente cliente) {
        Pedido pedido = new Pedido("PED-TEST", cliente, LocalDate.of(2026, 4, 22));
        pedido.agregarItem(new ItemPedido(new Cafe(), 2));
        pedido.agregarItem(new ItemPedido(new Postre("Brownie", new BigDecimal("4.10")), 1));
        return pedido;
    }

    private static void assertBigDecimal(String esperado, BigDecimal actual, String mensaje) {
        BigDecimal esperadoBigDecimal = new BigDecimal(esperado);
        if (esperadoBigDecimal.compareTo(actual) != 0) {
            throw new AssertionError(mensaje + ". Esperado: " + esperadoBigDecimal + ", actual: " + actual);
        }
        aprobadas++;
    }

    private static void assertThrows(Runnable accion, String mensaje) {
        try {
            accion.run();
        } catch (IllegalArgumentException e) {
            aprobadas++;
            return;
        }
        throw new AssertionError(mensaje);
    }
}
