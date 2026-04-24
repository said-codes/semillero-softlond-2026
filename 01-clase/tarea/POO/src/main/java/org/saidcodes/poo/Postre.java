
package org.saidcodes.poo;


import java.math.BigDecimal;

public class Postre implements Vendible {
    private final String nombre;
    private final BigDecimal precioBase;

    public Postre(String nombre, BigDecimal precioBase) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del postre es obligatorio");
        }
        if (precioBase == null || precioBase.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio del postre debe ser mayor que cero");
        }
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
