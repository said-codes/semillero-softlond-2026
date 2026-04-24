

package org.saidcodes.poo;

import java.math.BigDecimal;

public class ItemPedido {
    private final Vendible producto;
    private final int cantidad;

    public ItemPedido(Vendible producto, int cantidad) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto es obligatorio");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que cero");
        }
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Vendible getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public BigDecimal subtotal() {
        return producto.precioBase().multiply(BigDecimal.valueOf(cantidad));
    }
}
