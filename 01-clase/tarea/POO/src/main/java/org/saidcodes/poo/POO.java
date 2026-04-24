

package org.saidcodes.poo;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.time.LocalDate;

public class POO {
    public static void main(String[] args) {
        Cliente clienteRegular = new ClienteRegular("Ana", "ana@correo.com");
        Cliente clientePremium = new ClientePremium("Luis", "luis@correo.com");

        Pedido pedidoRegular = crearPedido("PED-001", clienteRegular);
        Pedido pedidoPremium = crearPedido("PED-002", clientePremium);

        RepositorioPedidosMemoria repositorioMemoria = new RepositorioPedidosMemoria();
        ServicioPedidos servicioMemoria = new ServicioPedidos(repositorioMemoria);
        servicioMemoria.registrar(pedidoRegular);

        RepositorioPedidosArchivo repositorioArchivo =
            new RepositorioPedidosArchivo(Path.of("salida", "pedidos.jsonl"));
        ServicioPedidos servicioArchivo = new ServicioPedidos(repositorioArchivo);
        servicioArchivo.registrar(pedidoPremium);

        System.out.println("Pedido regular subtotal: " + pedidoRegular.calcularSubtotal());
        System.out.println("Pedido regular total: " + pedidoRegular.calcularTotal());
        System.out.println("Pedido premium subtotal: " + pedidoPremium.calcularSubtotal());
        System.out.println("Pedido premium total con descuento: " + pedidoPremium.calcularTotal());
        System.out.println("Pedidos guardados en memoria: " + repositorioMemoria.getData().size());
        System.out.println("Lineas guardadas en archivo: " + repositorioArchivo.leerLineas().size());
    }

    private static Pedido crearPedido(String codigo, Cliente cliente) {
        Pedido pedido = new Pedido(codigo, cliente, LocalDate.now());
        pedido.agregarItem(new ItemPedido(new Cafe(), 2));
        pedido.agregarItem(new ItemPedido(new Te(), 1));
        pedido.agregarItem(new ItemPedido(new Postre("Galleta", new BigDecimal("1.80")), 3));
        return pedido;
    }
}
