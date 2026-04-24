
package org.saidcodes.poo;


import java.math.BigDecimal;
import java.math.RoundingMode;

public class ClientePremium extends Cliente {
    private static final BigDecimal FACTOR_DESCUENTO = new BigDecimal("0.90");

    public ClientePremium(String nombre, String correo) {
        super(nombre, correo);
    }

    @Override
    public BigDecimal aplicarDescuento(BigDecimal subtotal) {
        if (subtotal == null || subtotal.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Subtotal invalido");
        }
        return subtotal.multiply(FACTOR_DESCUENTO).setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public String tipoCliente() {
        return "Premium";
    }
}
