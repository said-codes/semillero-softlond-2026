
package org.saidcodes.poo;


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
