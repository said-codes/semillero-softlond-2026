/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package org.saidcodes.poo;

import java.math.BigDecimal;
import java.util.Objects;


public abstract class Bebida implements Vendible {
    private final String nombre;
    private final BigDecimal precioBase;

    protected Bebida(String nombre, BigDecimal precioBase) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la bebida es obligatorio");
        }
        if (precioBase == null || precioBase.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio base debe ser mayor que cero");
        }
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    @Override
    public final String nombre() {
        return nombre;
    }

    @Override
    public final BigDecimal precioBase() {
        return precioBase;
    }

    @Override
    public String toString() {
        return nombre + " ($" + precioBase + ")";
    }
}
