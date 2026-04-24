

package org.saidcodes.poo;

import java.math.BigDecimal;
import java.util.regex.Pattern;

public abstract class Cliente {
    private static final Pattern CORREO_BASICO =
        Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");

    private final String nombre;
    private final String correo;

    protected Cliente(String nombre, String correo) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre obligatorio");
        }
        if (correo == null || !CORREO_BASICO.matcher(correo).matches()) {
            throw new IllegalArgumentException("Correo invalido");
        }
        this.nombre = nombre;
        this.correo = correo;
    }

    public final String getNombre() {
        return nombre;
    }

    public final String getCorreo() {
        return correo;
    }

    public abstract BigDecimal aplicarDescuento(BigDecimal subtotal);

    public abstract String tipoCliente();
}
