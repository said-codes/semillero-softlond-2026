
package org.saidcodes.poo;
import java.math.BigDecimal;

public class ClienteRegular extends Cliente {
    public ClienteRegular(String nombre, String correo) {
        super(nombre, correo);
    }

    @Override
    public BigDecimal aplicarDescuento(BigDecimal subtotal) {
        validarSubtotal(subtotal);
        return subtotal;
    }

    @Override
    public String tipoCliente() {
        return "Regular";
    }

    private void validarSubtotal(BigDecimal subtotal) {
        if (subtotal == null || subtotal.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Subtotal invalido");
        }
    }
}
