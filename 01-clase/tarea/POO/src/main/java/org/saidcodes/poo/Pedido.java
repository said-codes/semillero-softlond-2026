
package org.saidcodes.poo;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pedido {
    private final String codigo;
    private final Cliente cliente;
    private final LocalDate fecha;
    private final List<ItemPedido> items = new ArrayList<>();

    public Pedido(String codigo, Cliente cliente, LocalDate fecha) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El codigo del pedido es obligatorio");
        }
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente es obligatorio");
        }
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha es obligatoria");
        }
        this.codigo = codigo;
        this.cliente = cliente;
        this.fecha = fecha;
    }

    public void agregarItem(ItemPedido item) {
        if (item == null) {
            throw new IllegalArgumentException("El item no puede ser null");
        }
        items.add(item);
    }

    public String getCodigo() {
        return codigo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public List<ItemPedido> getItems() {
        return Collections.unmodifiableList(items);
    }

    public BigDecimal calcularSubtotal() {
        return items.stream()
            .map(ItemPedido::subtotal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal calcularTotal() {
        return cliente.aplicarDescuento(calcularSubtotal());
    }
}
